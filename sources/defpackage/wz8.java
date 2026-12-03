package defpackage;

import android.view.Choreographer;
public abstract class wz8 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new au4(runnable, (byte) 2));
    }
}
