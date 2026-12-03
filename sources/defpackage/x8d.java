package defpackage;

import android.view.WindowInsets;
public class x8d extends w8d {
    public eu5 o;
    public eu5 p;
    public eu5 q;

    public x8d(d9d d9dVar, WindowInsets windowInsets) {
        super(d9dVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override
    public eu5 h() {
        eu5 eu5Var = this.p;
        if (eu5Var == null) {
            eu5 c = eu5.c(this.c.getMandatorySystemGestureInsets());
            this.p = c;
            return c;
        }
        return eu5Var;
    }

    @Override
    public eu5 j() {
        eu5 eu5Var = this.o;
        if (eu5Var == null) {
            eu5 c = eu5.c(this.c.getSystemGestureInsets());
            this.o = c;
            return c;
        }
        return eu5Var;
    }

    @Override
    public eu5 l() {
        eu5 eu5Var = this.q;
        if (eu5Var == null) {
            eu5 c = eu5.c(this.c.getTappableElementInsets());
            this.q = c;
            return c;
        }
        return eu5Var;
    }

    @Override
    public d9d m(int i, int i2, int i3, int i4) {
        return d9d.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override
    public void s(eu5 eu5Var) {
    }
}
