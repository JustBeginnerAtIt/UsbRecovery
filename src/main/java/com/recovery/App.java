package com.recovery;

public class App 
{
    public static void main( String[] args ) throws Exception
    {
        AutoStart.register();

        TrayManager.init();

        UsbMonitor.start();
    }
}
