package com.cts.selenium.util;

public class common_util {

    public static void sureWait(int seconds){

        try{
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
