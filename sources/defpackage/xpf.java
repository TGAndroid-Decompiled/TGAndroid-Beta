package defpackage;

import android.view.animation.OvershootInterpolator;
public final class xpf implements Runnable {
    public final byte a;
    public final upf b;

    public xpf(upf upfVar, byte b) {
        this.a = b;
        this.b = upfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        upf upfVar = this.b;
        switch (b) {
            case 0:
                upfVar.animate().rotation(0.0f).setDuration(120L).start();
                return;
            default:
                upfVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                return;
        }
    }
}
