import javax.tools.ToolProvider;

/**
 * Prints which JVM is running this program and whether a compiler is available,
 * which tells you if you have a full JDK or only a runtime.
 * Tutorial: https://tech-learn.dev/java/introduction/jdk-jre-jvm
 */
public class WhatAmIRunning {

    public static void main(String[] args) {
        // The JVM: the engine executing this bytecode
        System.out.println("JVM name     : " + System.getProperty("java.vm.name"));
        System.out.println("JVM vendor   : " + System.getProperty("java.vm.vendor"));
        System.out.println("Java version : " + Runtime.version());

        // The runtime: JVM + standard libraries, installed here
        System.out.println("Installed at : " + System.getProperty("java.home"));

        // The JDK: runtime + development tools such as javac
        boolean hasCompiler = ToolProvider.getSystemJavaCompiler() != null;
        System.out.println(hasCompiler
                ? "javac found  : this is a full JDK, you can compile code"
                : "javac missing: this is only a runtime (JRE or jlink image), you cannot compile");
    }
}
