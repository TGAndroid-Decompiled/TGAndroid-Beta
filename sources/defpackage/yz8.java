package defpackage;

import android.view.Choreographer;
public abstract class yz8 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new cu4(runnable, (byte) 2));
    }
}
