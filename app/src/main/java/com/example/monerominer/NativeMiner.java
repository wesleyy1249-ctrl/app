package com.example.monerominer;

public class NativeMiner {

    // Load the 'native-lib' library on class loading.
    // This is the name we will give to our C/C++ module in the build scripts.
    static {
        System.loadLibrary("native-lib");
    }

    /**
     * Starts the mining process in the native layer.
     * This should spawn a new thread and start mining.
     *
     * @param wallet   The Monero wallet address to mine to.
     * @param poolUrl  The URL of the mining pool (e.g., "pool.supportxmr.com:3333").
     */
    public static native void start(String wallet, String poolUrl);

    /**
     * Stops the mining process in the native layer.
     */
    public static native void stop();

    /**
     * Gets the current hash rate from the native layer.
     *
     * @return A string representing the current hash rate (e.g., "50.5 H/s").
     */
    public static native String getHashRate();

    /**
     * Checks if the miner is currently running in the native layer.
     *
     * @return true if mining, false otherwise.
     */
    public static native boolean isRunning();
}
