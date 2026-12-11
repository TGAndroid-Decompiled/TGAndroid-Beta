package defpackage;

import android.view.WindowInsets;
public class xad extends abd {
    public final WindowInsets.Builder c;

    public xad(kbd kbdVar) {
        super(kbdVar);
        WindowInsets.Builder h;
        WindowInsets g = kbdVar.g();
        if (g != null) {
            h = em1.i(g);
        } else {
            h = em1.h();
        }
        this.c = h;
    }

    @Override
    public kbd b() {
        a();
        kbd h = kbd.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override
    public void e(xv5 xv5Var) {
        this.c.setMandatorySystemGestureInsets(xv5Var.d());
    }

    @Override
    public void f(xv5 xv5Var) {
        this.c.setStableInsets(xv5Var.d());
    }

    @Override
    public void g(xv5 xv5Var) {
        this.c.setSystemGestureInsets(xv5Var.d());
    }

    @Override
    public void h(xv5 xv5Var) {
        this.c.setSystemWindowInsets(xv5Var.d());
    }

    @Override
    public void i(xv5 xv5Var) {
        this.c.setTappableElementInsets(xv5Var.d());
    }

    public xad() {
        this.c = em1.h();
    }
}
