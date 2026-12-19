package com.candor.shop.core;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import io.cucumber.testng.Pickle;
import io.cucumber.testng.PickleWrapper;
import org.testng.IAnnotationTransformer;
import org.testng.IRetryAnalyzer;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.ITestAnnotation;

/**
 * Unstable test tracker. A failed scenario is run once more. If it then passes, it is "flaky"
 * (unstable) and is written to target/flaky-tests.txt. A real bug fails twice and stays failed.
 */
public class RetryOnce implements IRetryAnalyzer, IAnnotationTransformer, ITestListener {
    public static final Path LOG = Path.of("target", "flaky-tests.txt");
    private static final Set<String> RETRIED = ConcurrentHashMap.newKeySet();

    @Override
    public boolean retry(ITestResult result) {
        return RETRIED.add(scenarioOf(result));
    }

    @Override
    @SuppressWarnings("rawtypes")
    public void transform(ITestAnnotation annotation, Class testClass, Constructor constructor, Method method) {
        annotation.setRetryAnalyzer(RetryOnce.class);
    }

    @Override
    public synchronized void onTestSuccess(ITestResult result) {
        String scenario = scenarioOf(result);
        if (!RETRIED.contains(scenario)) {
            return;
        }
        try {
            Files.createDirectories(LOG.getParent());
            Files.writeString(LOG, scenario + System.lineSeparator(), StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.out.println("Could not write flaky log: " + e.getMessage());
        }
    }

    private static String scenarioOf(ITestResult result) {
        Object[] parameters = result.getParameters();
        if (parameters.length > 0 && parameters[0] instanceof PickleWrapper wrapper) {
            Pickle pickle = wrapper.getPickle();
            String file = pickle.getUri().toString();
            return pickle.getName() + " (" + file.substring(file.lastIndexOf('/') + 1) + " line "
                    + pickle.getLine() + ")";
        }
        return result.getMethod().getQualifiedName();
    }
}
