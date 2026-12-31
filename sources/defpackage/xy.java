package defpackage;

import android.os.HandlerThread;
public final class xy implements nib {
    public final byte a;
    public final int b;

    public xy(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                return new HandlerThread(zy.o(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(zy.o(i, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
