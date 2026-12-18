package defpackage;

import android.view.WindowInsets;
public class wnd extends vnd {
    public u16 o;
    public u16 p;
    public u16 q;

    public wnd(cod codVar, WindowInsets windowInsets) {
        super(codVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override
    public u16 h() {
        u16 u16Var = this.p;
        if (u16Var == null) {
            u16 c = u16.c(this.c.getMandatorySystemGestureInsets());
            this.p = c;
            return c;
        }
        return u16Var;
    }

    @Override
    public u16 j() {
        u16 u16Var = this.o;
        if (u16Var == null) {
            u16 c = u16.c(this.c.getSystemGestureInsets());
            this.o = c;
            return c;
        }
        return u16Var;
    }

    @Override
    public u16 l() {
        u16 u16Var = this.q;
        if (u16Var == null) {
            u16 c = u16.c(this.c.getTappableElementInsets());
            this.q = c;
            return c;
        }
        return u16Var;
    }

    @Override
    public cod m(int i, int i2, int i3, int i4) {
        return cod.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override
    public void s(u16 u16Var) {
    }
}
