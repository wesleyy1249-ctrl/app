#include <jni.h>
#include <string.h>
#include <stdbool.h>

// Global state to simulate the miner
static bool g_is_mining = false;

// JNI function implementation for NativeMiner.start()
JNIEXPORT void JNICALL
Java_com_example_monerominer_NativeMiner_start(
        JNIEnv *env,
        jclass clazz,
        jstring wallet,
        jstring poolUrl) {
    // In a real miner, you would use the wallet and poolUrl here to start
    // a background thread that does the actual mining work.
    // For this simulation, we just set the state.
    g_is_mining = true;
}

// JNI function implementation for NativeMiner.stop()
JNIEXPORT void JNICALL
Java_com_example_monerominer_NativeMiner_stop(
        JNIEnv *env,
        jclass clazz) {
    g_is_mining = false;
}

// JNI function implementation for NativeMiner.isRunning()
JNIEXPORT jboolean JNICALL
Java_com_example_monerominer_NativeMiner_isRunning(
        JNIEnv *env,
        jclass clazz) {
    return g_is_mining;
}

// JNI function implementation for NativeMiner.getHashRate()
JNIEXPORT jstring JNICALL
Java_com_example_monerominer_NativeMiner_getHashRate(
        JNIEnv *env,
        jclass clazz) {
    if (g_is_mining) {
        // In a real miner, you'd get the actual hashrate from the mining thread.
        return (*env)->NewStringUTF(env, "~52.3 H/s (Simulated)");
    } else {
        return (*env)->NewStringUTF(env, "0 H/s");
    }
}
