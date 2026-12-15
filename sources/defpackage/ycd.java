package defpackage;

import android.view.WindowInsets;
public class ycd extends xcd {
    public sw5 o;
    public sw5 p;
    public sw5 q;

    public ycd(edd eddVar, WindowInsets windowInsets) {
        super(eddVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override
    public sw5 h() {
        sw5 sw5Var = this.p;
        if (sw5Var == null) {
            sw5 c = sw5.c(this.c.getMandatorySystemGestureInsets());
            this.p = c;
            return c;
        }
        return sw5Var;
    }

    @Override
    public sw5 j() {
        sw5 sw5Var = this.o;
        if (sw5Var == null) {
            sw5 c = sw5.c(this.c.getSystemGestureInsets());
            this.o = c;
            return c;
        }
        return sw5Var;
    }

    @Override
    public sw5 l() {
        sw5 sw5Var = this.q;
        if (sw5Var == null) {
            sw5 c = sw5.c(this.c.getTappableElementInsets());
            this.q = c;
            return c;
        }
        return sw5Var;
    }

    @Override
    public edd m(int i, int i2, int i3, int i4) {
        return edd.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override
    public void s(sw5 sw5Var) {
    }
}
