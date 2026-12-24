package defpackage;

import android.view.ViewTreeObserver;
public final class wk5 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final yl5 b;

    public wk5(yl5 yl5Var, byte b) {
        this.a = b;
        this.b = yl5Var;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        yl5 yl5Var = this.b;
        switch (b) {
            case 0:
                yl5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                yl5Var.S3.h(null);
                cn.Z3(yl5Var.d4);
                yl5Var.b.requestLayout();
                return false;
            default:
                yl5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                yl5Var.S3.h(null);
                cn.Z3(yl5Var.d4);
                yl5Var.b.requestLayout();
                return false;
        }
    }
}
