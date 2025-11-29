package ru.netology.javaqa;


import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertEquals;

public class CashbackHackServiceTest {

    @Test
    public void testBelowBoundary () {
        CashbackHackService service = new CashbackHackService();
        int amount = 900;

        int action = service.remain(amount);
        int expected = 100;

        assertEquals(expected, action);
    }

    @Test
    public void testToBoundary() {
        CashbackHackService service = new CashbackHackService();
        int amount = 1000;

        int action = service.remain(amount);
        int expected = 0;

        assertEquals(expected, action);
    }

    @Test
    public void testHigherBoundary() {
        CashbackHackService service = new CashbackHackService();
        int amount = 1100;

        int action = service.remain(amount);
        int expected = 900;

        assertEquals(expected, action);
    }

    @Test
    public void testNoAmount() {
        CashbackHackService service = new CashbackHackService();
        int amount = 0;

        int action = service.remain(amount);
        int expected = 1000;

        assertEquals(expected, action);
    }

    @Test
    public void testMinAmount() {
        CashbackHackService service = new CashbackHackService();
        int amount = 100;

        int action = service.remain(amount);
        int expected = 900;

        assertEquals(expected, action);
    }

    @Test
    public void testHalfAmount () {
        CashbackHackService service = new CashbackHackService();
        int amount = 500;

        int action = service.remain(amount);
        int expected = 500;

        assertEquals(expected, action);
    }
}