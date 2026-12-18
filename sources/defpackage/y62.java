package defpackage;

import android.location.Location;
import android.view.View;
public final class y62 implements Runnable {
    public final byte a;
    public final k72 b;

    public y62(k72 k72Var, byte b) {
        this.a = b;
        this.b = k72Var;
    }

    @Override
    public final void run() {
        Location location;
        byte b = this.a;
        k72 k72Var = this.b;
        switch (b) {
            case 0:
            case 3:
                k72Var.d0();
                return;
            case 1:
                k72Var.q0();
                return;
            case 2:
                double[] dArr = k72Var.d.C4;
                k72Var.v0(dArr[0], dArr[1]);
                return;
            case 4:
                k72Var.getClass();
                cm.f3(new y62(k72Var, (byte) 7));
                return;
            case 5:
                wo6 wo6Var = k72Var.i0;
                k72Var.r0();
                if (k72Var.F0) {
                    k72Var.F0 = false;
                    return;
                }
                jb5 jb5Var = k72Var.b0;
                if (jb5Var != null && (location = k72Var.D0) != null) {
                    location.setLatitude(((ev5) jb5Var.d().b).a);
                    k72Var.D0.setLongitude(((ev5) k72Var.b0.d().b).b);
                }
                wo6Var.L(k72Var.D0);
                wo6Var.H();
                return;
            case 6:
                View view = k72Var.g0;
                if (view.getTag() == null) {
                    view.animate().alpha(0.0f).setDuration(180L).start();
                    return;
                }
                return;
            case 7:
                View view2 = k72Var.g0;
                view2.setTag(1);
                view2.animate().alpha(0.0f).setDuration(180L).start();
                k72Var.r0();
                return;
            case 8:
                k72Var.v0(0.0d, 0.0d);
                return;
            default:
                k72Var.o();
                k72Var.invalidate();
                return;
        }
    }
}
