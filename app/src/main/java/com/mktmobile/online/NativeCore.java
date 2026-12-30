package com.mktmobile.online;

public class NativeCore {
    static {
        System.loadLibrary("retro");
        System.loadLibrary("mktbridge");
    }

    public static native String getCoreInfo();
}
