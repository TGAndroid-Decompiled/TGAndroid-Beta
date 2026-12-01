package defpackage;

import android.view.animation.OvershootInterpolator;
public final class vxc implements Runnable {
    public final byte a;
    public final sxc b;

    public vxc(sxc sxcVar, byte b) {
        this.a = b;
        this.b = sxcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sxc sxcVar = this.b;
        switch (b) {
            case 0:
                sxcVar.animate().rotation(0.0f).setDuration(120L).start();
                return;
            default:
                sxcVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                return;
        }
    }
}
