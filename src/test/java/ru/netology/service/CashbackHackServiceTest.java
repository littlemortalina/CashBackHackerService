package ru.netology.service;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CashbackHackServiceTest {
    CashbackHackService service = new CashbackHackService();

    @Test
    public void ShouldReturn100From900() {
        int expected = 100;
        int actual = service.remain(900);

        assertEquals(expected, actual);

    }

    @Test
    public void ShouldReturn1From999() {
        int expected = 1;
        int actual = service.remain(999);

        assertEquals(expected, actual);

    }

    @Test
    public void ShouldReturn999From1001() {
        int expected = 999;
        int actual = service.remain(1001);

        assertEquals(expected, actual);

    }

    @Test
    public void ShouldReturn0From1000() {
        int expected = 0;
        int actual = service.remain(1000);

        assertEquals(expected, actual);

    }
}
