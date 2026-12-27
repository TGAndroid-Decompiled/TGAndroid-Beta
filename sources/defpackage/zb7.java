package defpackage;

import java.util.List;
public final class zb7 implements oc7, pc7, fy2 {
    public final uc7 a;
    public final int b;
    public final int c;

    public zb7(uc7 uc7Var, int i, int i2) {
        this.a = uc7Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(kx8 kx8Var, z97 z97Var, List list) {
        uc7 uc7Var = this.a;
        kx8Var.r0(list, uc7Var.f(z97Var, kx8Var, this.b), uc7Var.f(z97Var, kx8Var, this.c));
    }

    @Override
    public final void accept(Object obj) {
        kx8 kx8Var = (kx8) obj;
        uc7 uc7Var = this.a;
        ((ab7) uc7Var.a.get()).getClass();
        sc7 sc7Var = uc7Var.n;
        if (sc7Var != null) {
            sc7Var.setFixedSize(this.b, this.c);
        }
    }

    @Override
    public final void g(kx8 kx8Var, z97 z97Var) {
        uc7 uc7Var = this.a;
        kx8Var.P(uc7Var.f(z97Var, kx8Var, this.b), uc7Var.f(z97Var, kx8Var, this.c));
    }
}
