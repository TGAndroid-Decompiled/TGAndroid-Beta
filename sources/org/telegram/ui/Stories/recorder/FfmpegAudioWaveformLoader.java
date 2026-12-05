package org.telegram.ui.Stories.recorder;

import org.telegram.messenger.Utilities;
public class FfmpegAudioWaveformLoader {
    private yjc onChunkReceived;
    private volatile boolean running = true;

    public FfmpegAudioWaveformLoader(String str, int i, yjc yjcVar) {
        this.onChunkReceived = yjcVar;
        Utilities.h.b(new qj7(this, str, i, (byte) 25));
    }

    public static void b(FfmpegAudioWaveformLoader ffmpegAudioWaveformLoader, String str, int i) {
        ffmpegAudioWaveformLoader.lambda$new$0(str, i);
    }

    public static void c(FfmpegAudioWaveformLoader ffmpegAudioWaveformLoader, short[] sArr, int i) {
        ffmpegAudioWaveformLoader.lambda$receiveChunk$1(sArr, i);
    }

    public native void lambda$new$0(String str, int i);

    public void lambda$destroy$2() {
        this.running = false;
    }

    public void lambda$receiveChunk$1(short[] sArr, int i) {
        this.onChunkReceived.a(sArr, Integer.valueOf(i));
    }

    private void receiveChunk(short[] sArr, int i) {
        pl.e3(new qj7(this, sArr, i, (byte) 26));
    }

    public void destroy() {
        Utilities.h.b(new zx3(this, (byte) 19));
    }
}
