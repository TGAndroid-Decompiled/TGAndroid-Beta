package defpackage;

import android.view.View;
public final class yv1 extends rp {
    public final byte b;
    public final xv1 c;

    public yv1(xv1 xv1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = xv1Var;
                super("progress", (byte) 0);
                return;
            case 2:
                this.c = xv1Var;
                super("alpha", (byte) 0);
                return;
            default:
                this.c = xv1Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        xv1 xv1Var = this.c;
        switch (b) {
            case 0:
                ((rh7) obj).e = f;
                View view = xv1Var.c.U.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                ((rh7) obj).g = f;
                View view2 = xv1Var.c.U.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                ((rh7) obj).f = f;
                View view3 = xv1Var.c.U.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((rh7) obj).e);
            case 1:
                return Float.valueOf(((rh7) obj).g);
            default:
                return Float.valueOf(((rh7) obj).f);
        }
    }
}
