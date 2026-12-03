package defpackage;

import android.view.animation.OvershootInterpolator;
public final class vyc implements Runnable {
    public final byte a;
    public final syc b;

    public vyc(syc sycVar, byte b) {
        this.a = b;
        this.b = sycVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        syc sycVar = this.b;
        switch (b) {
            case 0:
                sycVar.animate().rotation(0.0f).setDuration(120L).start();
                return;
            default:
                sycVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                return;
        }
    }
}
