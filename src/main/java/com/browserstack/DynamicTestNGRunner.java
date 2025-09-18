package com.browserstack;

import org.testng.TestNG;
import org.testng.xml.XmlClass;
import org.testng.xml.XmlSuite;
import org.testng.xml.XmlTest;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DynamicTestNGRunner {
    
    public static void main(String[] args) {
        System.out.println("=== Dynamic TestNG Runner ===");
        System.out.println("Generating TestNG XML configuration dynamically...");
        
        // Create and run the test suite
        XmlSuite suite = createTestSuite();
        runTests(suite);
        
        System.out.println("=== Test execution completed ===");
    }
    
    /**
     * Creates a TestNG suite dynamically with all test classes
     * @return XmlSuite configured with test classes
     */
    private static XmlSuite createTestSuite() {
        // 1. Create the main test suite
        XmlSuite suite = new XmlSuite();
        suite.setName("Cross-Platform-Dynamic");
        suite.setParallel(XmlSuite.ParallelMode.NONE);
        suite.setVerbose(2);
        
        // 2. Create a test within the suite
        XmlTest test = new XmlTest(suite);
        test.setName("BrowserStack Tests");
        
        // 3. Add test classes dynamically
        List<XmlClass> classes = new ArrayList<>();
        
        // Add all available test classes
        classes.add(new XmlClass("com.browserstack.BStackDemoTest"));
        // classes.add(new XmlClass("com.browserstack.BStackLocalTest"));
        
        test.setXmlClasses(classes);
        
        // 4. Print the generated XML for verification
        System.out.println("Generated TestNG XML configuration:");
        System.out.println("=====================================");
        System.out.println(suite.toXml());
        System.out.println("=====================================");
        
        // 5. Optionally save the XML to a file
        saveXmlToFile(suite, "target/generated-testng.xml");
        
        return suite;
    }
    
    /**
     * Runs the TestNG tests programmatically
     * @param suite The XmlSuite to execute
     */
    private static void runTests(XmlSuite suite) {
        System.out.println("Starting test execution programmatically...");
        
        // Create TestNG instance
        TestNG testng = new TestNG();
        
        // Configure TestNG
        testng.setXmlSuites(Collections.singletonList(suite));
        testng.setVerbose(2);
        testng.setUseDefaultListeners(true);
        
        // Set output directory
        testng.setOutputDirectory("test-output");
        
        // Run the tests
        testng.run();
        
        // Print execution summary
        System.out.println("\nTest Execution Summary:");
        System.out.println("======================");
        if (testng.hasFailure()) {
            System.out.println("❌ Some tests failed!");
        } else {
            System.out.println("✅ All tests passed!");
        }

        System.exit(0);
    }
    
    /**
     * Saves the generated XML suite to a file
     * @param suite The XmlSuite to save
     * @param filePath Path where to save the XML file
     */
    private static void saveXmlToFile(XmlSuite suite, String filePath) {
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write(suite.toXml());
            System.out.println("Generated XML saved to: " + filePath);
        } catch (IOException e) {
            System.err.println("Failed to save XML file: " + e.getMessage());
        }
    }
}