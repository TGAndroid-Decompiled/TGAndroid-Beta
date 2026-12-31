package defpackage;

import android.widget.FrameLayout;
public final class z20 implements Runnable {
    public final byte a;
    public final e40 b;
    public final wx5 c;

    public z20(e40 e40Var, wx5 wx5Var, byte b) {
        this.a = b;
        this.b = e40Var;
        this.c = wx5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wx5 wx5Var = this.c;
        e40 e40Var = this.b;
        switch (b) {
            case 0:
                wx5Var.v();
                e40Var.E0(1);
                return;
            case 1:
                wx5Var.v();
                e40Var.E0(2);
                return;
            case 2:
                wx5Var.v();
                e40Var.E0(4);
                return;
            case 3:
                wx5Var.v();
                e40Var.E0(7);
                return;
            default:
                e40Var.K0(true);
                os2.v(null, 2131753866, new j41((FrameLayout) e40Var.b, e40Var.K0), 2131624202, 36);
                wx5Var.v();
                return;
        }
    }
}
