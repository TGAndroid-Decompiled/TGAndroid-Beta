package defpackage;

import android.view.WindowInsets;
public class y8d extends x8d {
    public fu5 o;
    public fu5 p;
    public fu5 q;

    public y8d(e9d e9dVar, WindowInsets windowInsets) {
        super(e9dVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override
    public fu5 h() {
        fu5 fu5Var = this.p;
        if (fu5Var == null) {
            fu5 c = fu5.c(this.c.getMandatorySystemGestureInsets());
            this.p = c;
            return c;
        }
        return fu5Var;
    }

    @Override
    public fu5 j() {
        fu5 fu5Var = this.o;
        if (fu5Var == null) {
            fu5 c = fu5.c(this.c.getSystemGestureInsets());
            this.o = c;
            return c;
        }
        return fu5Var;
    }

    @Override
    public fu5 l() {
        fu5 fu5Var = this.q;
        if (fu5Var == null) {
            fu5 c = fu5.c(this.c.getTappableElementInsets());
            this.q = c;
            return c;
        }
        return fu5Var;
    }

    @Override
    public e9d m(int i, int i2, int i3, int i4) {
        return e9d.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override
    public void s(fu5 fu5Var) {
    }
}
