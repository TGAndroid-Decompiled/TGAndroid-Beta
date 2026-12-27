package defpackage;

import android.app.Dialog;
import android.view.View;
public final class zl3 extends evg {
    public final byte a = 0;
    public final yx4 b;

    public zl3(am3 am3Var, zl3 zl3Var) {
        this.b = am3Var;
    }

    @Override
    public final View b(int i) {
        byte b = this.a;
        yx4 yx4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((am3) yx4Var).z0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + yx4Var + " does not have a view");
        }
    }

    @Override
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((am3) this.b).D0;
            default:
                return false;
        }
    }

    public zl3(yx4 yx4Var) {
        this.b = yx4Var;
    }
}
