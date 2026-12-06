package defpackage;

import android.app.Dialog;
import android.view.View;
public final class wh3 extends vve {
    public final byte a = 1;
    public final ks4 b;

    public wh3(xh3 xh3Var, wh3 wh3Var) {
        this.b = xh3Var;
    }

    @Override
    public final View b(int i) {
        byte b = this.a;
        ks4 ks4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((xh3) ks4Var).w0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + ks4Var + " does not have a view");
        }
    }

    @Override
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((xh3) this.b).A0;
            default:
                return false;
        }
    }

    public wh3(ks4 ks4Var) {
        this.b = ks4Var;
    }
}
