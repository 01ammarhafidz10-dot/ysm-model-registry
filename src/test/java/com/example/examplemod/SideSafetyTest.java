package com.example.examplemod;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

@AnalyzeClasses(packages = "com.example.examplemod", importOptions = ImportOption.DoNotIncludeTests.class)
public class SideSafetyTest {
    @ArchTest
    public static final ArchRule noClientImportsOutsideOfClientPackage = noClasses()
        .that().resideOutsideOfPackage("..client..")
        .should().dependOnClassesThat().resideInAPackage("net.minecraft.client..");
}
