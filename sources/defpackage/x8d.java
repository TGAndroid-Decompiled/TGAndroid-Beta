package defpackage;

import android.view.WindowInsets;
public class x8d extends w8d {
    public gu5 o;
    public gu5 p;
    public gu5 q;

    public x8d(d9d d9dVar, WindowInsets windowInsets) {
        super(d9dVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override
    public gu5 h() {
        gu5 gu5Var = this.p;
        if (gu5Var == null) {
            gu5 c = gu5.c(this.c.getMandatorySystemGestureInsets());
            this.p = c;
            return c;
        }
        return gu5Var;
    }

    @Override
    public gu5 j() {
        gu5 gu5Var = this.o;
        if (gu5Var == null) {
            gu5 c = gu5.c(this.c.getSystemGestureInsets());
            this.o = c;
            return c;
        }
        return gu5Var;
    }

    @Override
    public gu5 l() {
        gu5 gu5Var = this.q;
        if (gu5Var == null) {
            gu5 c = gu5.c(this.c.getTappableElementInsets());
            this.q = c;
            return c;
        }
        return gu5Var;
    }

    @Override
    public d9d m(int i, int i2, int i3, int i4) {
        return d9d.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override
    public void s(gu5 gu5Var) {
    }
}
