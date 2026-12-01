package defpackage;

import android.view.animation.OvershootInterpolator;
public final class zxc implements Runnable {
    public final byte a;
    public final wxc b;

    public zxc(wxc wxcVar, byte b) {
        this.a = b;
        this.b = wxcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wxc wxcVar = this.b;
        switch (b) {
            case 0:
                wxcVar.animate().rotation(0.0f).setDuration(120L).start();
                return;
            default:
                wxcVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                return;
        }
    }
}
