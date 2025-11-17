package com.kevin.serverest.tests;

import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class SanityTest {
    @Test
    public void devePassar() {
        assertThat(true).isTrue();
    }
}