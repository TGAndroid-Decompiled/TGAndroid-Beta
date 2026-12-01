package defpackage;

import android.view.animation.OvershootInterpolator;
public final class yxc implements Runnable {
    public final byte a;
    public final vxc b;

    public yxc(vxc vxcVar, byte b) {
        this.a = b;
        this.b = vxcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vxc vxcVar = this.b;
        switch (b) {
            case 0:
                vxcVar.animate().rotation(0.0f).setDuration(120L).start();
                return;
            default:
                vxcVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                return;
        }
    }
}
