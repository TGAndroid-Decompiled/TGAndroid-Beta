package org.webrtc;
class WebRtcClassLoader {
    public static Object getClassLoader() {
        ClassLoader classLoader = WebRtcClassLoader.class.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ql4.i("Failed to get WebRTC class loader.");
        return null;
    }
}
