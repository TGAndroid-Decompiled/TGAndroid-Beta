package defpackage;

import android.view.View;
public final class wt1 extends qn {
    public final byte b;
    public final vt1 c;

    public wt1(vt1 vt1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = vt1Var;
                super("progress", (byte) 0);
                return;
            case 2:
                this.c = vt1Var;
                super("alpha", (byte) 0);
                return;
            default:
                this.c = vt1Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        vt1 vt1Var = this.c;
        switch (b) {
            case 0:
                ((v77) obj).e = f;
                View view = vt1Var.c.R.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                ((v77) obj).g = f;
                View view2 = vt1Var.c.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                ((v77) obj).f = f;
                View view3 = vt1Var.c.R.fragmentView;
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
                return Float.valueOf(((v77) obj).e);
            case 1:
                return Float.valueOf(((v77) obj).g);
            default:
                return Float.valueOf(((v77) obj).f);
        }
    }
}
