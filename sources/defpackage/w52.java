package defpackage;

import android.location.Location;
import android.view.View;
public final class w52 implements Runnable {
    public final byte a;
    public final i62 b;

    public w52(i62 i62Var, byte b) {
        this.a = b;
        this.b = i62Var;
    }

    @Override
    public final void run() {
        Location location;
        byte b = this.a;
        i62 i62Var = this.b;
        switch (b) {
            case 0:
            case 3:
                i62Var.d0();
                return;
            case 1:
                i62Var.q0();
                return;
            case 2:
                double[] dArr = i62Var.d.z4;
                i62Var.v0(dArr[0], dArr[1]);
                return;
            case 4:
                i62Var.getClass();
                am.f3(new w52(i62Var, (byte) 7));
                return;
            case 5:
                qi6 qi6Var = i62Var.f0;
                i62Var.r0();
                if (i62Var.C0) {
                    i62Var.C0 = false;
                    return;
                }
                a65 a65Var = i62Var.V;
                if (a65Var != null && (location = i62Var.A0) != null) {
                    location.setLatitude(((mp5) a65Var.d().b).a);
                    i62Var.A0.setLongitude(((mp5) i62Var.V.d().b).b);
                }
                qi6Var.L(i62Var.A0);
                qi6Var.H();
                return;
            case 6:
                View view = i62Var.d0;
                if (view.getTag() == null) {
                    view.animate().alpha(0.0f).setDuration(180L).start();
                    return;
                }
                return;
            case 7:
                View view2 = i62Var.d0;
                view2.setTag(1);
                view2.animate().alpha(0.0f).setDuration(180L).start();
                i62Var.r0();
                return;
            case 8:
                i62Var.v0(0.0d, 0.0d);
                return;
            default:
                i62Var.d.e.g();
                i62Var.invalidate();
                return;
        }
    }
}
