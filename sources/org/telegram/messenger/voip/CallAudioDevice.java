package org.telegram.messenger.voip;

import android.content.SharedPreferences;
import android.media.AudioAttributes;
import android.text.TextUtils;
import org.webrtc.ContextUtils;
import org.webrtc.JniCommon;
import org.webrtc.audio.JavaAudioDeviceModule;
public final class CallAudioDevice {
    public static final String DEBUG_OVERRIDE_KEY = "dbg_call_audio_device";
    public static final int MODE_JAVA = 1;
    public static final int MODE_OPENSLES = 2;
    public static final String NAME_AUTO = "auto";
    public static final String NAME_JAVA = "java";
    public static final String NAME_OPENSLES = "opensles";
    private static volatile JavaAudioDeviceModule javaModule = null;
    private static volatile int playoutUsage = 2;
    private static volatile SamplesCallback samplesCallback;
    private static volatile boolean speakerMuted;

    public interface SamplesCallback {
        void onSamples(byte[] bArr, int i, int i2);
    }

    private CallAudioDevice() {
    }

    public static long createJavaModule(long j) {
        boolean z;
        if (j == 0) {
            return 0L;
        }
        try {
            boolean z2 = fna.T;
            JavaAudioDeviceModule.Builder builder = JavaAudioDeviceModule.builder(org.telegram.messenger.a.b);
            boolean z3 = false;
            if (!z2 && JavaAudioDeviceModule.isBuiltInAcousticEchoCancelerSupported()) {
                z = true;
            } else {
                z = false;
            }
            JavaAudioDeviceModule.Builder useHardwareAcousticEchoCanceler = builder.setUseHardwareAcousticEchoCanceler(z);
            if (!z2 && JavaAudioDeviceModule.isBuiltInNoiseSuppressorSupported()) {
                z3 = true;
            }
            JavaAudioDeviceModule createAudioDeviceModule = useHardwareAcousticEchoCanceler.setUseHardwareNoiseSuppressor(z3).setAudioAttributes(new AudioAttributes.Builder().setUsage(playoutUsage).setContentType(1).build()).setSamplesReadyCallback(new pn0((byte) 18)).setAudioRecordErrorCallback(new JavaAudioDeviceModule.AudioRecordErrorCallback() {
                @Override
                public void onWebRtcAudioRecordError(String str) {
                    tg4.d("CallAudioDevice record: " + str);
                }

                @Override
                public void onWebRtcAudioRecordInitError(String str) {
                    tg4.d("CallAudioDevice record init: " + str);
                }

                @Override
                public void onWebRtcAudioRecordStartError(JavaAudioDeviceModule.AudioRecordStartErrorCode audioRecordStartErrorCode, String str) {
                    tg4.d("CallAudioDevice record start: " + audioRecordStartErrorCode + " " + str);
                }
            }).setAudioTrackErrorCallback(new JavaAudioDeviceModule.AudioTrackErrorCallback() {
                @Override
                public void onWebRtcAudioTrackError(String str) {
                    tg4.d("CallAudioDevice track: " + str);
                }

                @Override
                public void onWebRtcAudioTrackInitError(String str) {
                    tg4.d("CallAudioDevice track init: " + str);
                }

                @Override
                public void onWebRtcAudioTrackStartError(JavaAudioDeviceModule.AudioTrackStartErrorCode audioTrackStartErrorCode, String str) {
                    tg4.d("CallAudioDevice track start: " + audioTrackStartErrorCode + " " + str);
                }
            }).createAudioDeviceModule();
            createAudioDeviceModule.setSpeakerMute(speakerMuted);
            long j2 = createAudioDeviceModule.getNative(j);
            if (j2 == 0) {
                createAudioDeviceModule.release();
                return 0L;
            }
            JniCommon.nativeAddRef(j2);
            createAudioDeviceModule.release();
            javaModule = createAudioDeviceModule;
            return j2;
        } catch (Throwable th) {
            tg4.g(th, true);
            return 0L;
        }
    }

    public static String getDebugOverride() {
        return gj7.g1().getString("dbg_call_audio_device", "");
    }

    public static int getMediaMode() {
        return prepare(1);
    }

    public static int getMode(int i) {
        String modeName = getModeName(i);
        int i2 = 2;
        if (!"opensles".equals(modeName) && (!"auto".equals(modeName) || !hasLowLatencyAudio())) {
            i2 = 1;
        }
        if (y21.a) {
            StringBuilder p = vs8.p("CallAudioDevice: ", modeName, " -> ");
            p.append(modeToString(i2));
            tg4.b(p.toString());
        }
        return prepare(i2);
    }

    public static String getModeName(int i) {
        String debugOverride = getDebugOverride();
        if (!TextUtils.isEmpty(debugOverride)) {
            return debugOverride;
        }
        String str = (String) gj7.w1(i).r4.N.g;
        if (TextUtils.isEmpty(str)) {
            return "java";
        }
        return str;
    }

    private static boolean hasLowLatencyAudio() {
        return org.telegram.messenger.a.b.getPackageManager().hasSystemFeature("android.hardware.audio.low_latency");
    }

    public static boolean isSpeakerMuted() {
        return speakerMuted;
    }

    public static void lambda$createJavaModule$0(JavaAudioDeviceModule.AudioSamples audioSamples) {
        SamplesCallback samplesCallback2 = samplesCallback;
        if (samplesCallback2 != null) {
            samplesCallback2.onSamples(audioSamples.getData(), audioSamples.getSampleRate(), audioSamples.getChannelCount());
        }
    }

    public static String modeToString(int i) {
        if (i != 2) {
            return "java";
        }
        return "opensles";
    }

    private static int prepare(int i) {
        ContextUtils.initialize(org.telegram.messenger.a.b);
        return i;
    }

    public static void setDebugOverride(String str) {
        SharedPreferences.Editor edit = gj7.g1().edit();
        if (TextUtils.isEmpty(str)) {
            edit.remove("dbg_call_audio_device");
        } else {
            edit.putString("dbg_call_audio_device", str);
        }
        edit.apply();
    }

    public static void setOnRecordedSamples(SamplesCallback samplesCallback2) {
        samplesCallback = samplesCallback2;
    }

    public static void setPlayoutUsage(int i) {
        playoutUsage = i;
    }

    public static void setSpeakerMute(boolean z) {
        speakerMuted = z;
        JavaAudioDeviceModule javaAudioDeviceModule = javaModule;
        if (javaAudioDeviceModule != null) {
            javaAudioDeviceModule.setSpeakerMute(z);
        }
    }
}
