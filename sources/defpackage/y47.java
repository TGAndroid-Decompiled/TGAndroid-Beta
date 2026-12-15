package defpackage;

import java.util.List;
public final class y47 implements n57, o57, ew2 {
    public final t57 a;
    public final int b;
    public final int c;

    public y47(t57 t57Var, int i, int i2) {
        this.a = t57Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        fp8 fp8Var = (fp8) obj;
        t57 t57Var = this.a;
        ((a47) t57Var.a.get()).getClass();
        r57 r57Var = t57Var.n;
        if (r57Var != null) {
            r57Var.setFixedSize(this.b, this.c);
        }
    }

    @Override
    public final void b(fp8 fp8Var, x27 x27Var, List list) {
        t57 t57Var = this.a;
        fp8Var.r0(list, t57Var.f(x27Var, fp8Var, this.b), t57Var.f(x27Var, fp8Var, this.c));
    }

    @Override
    public final void f(fp8 fp8Var, x27 x27Var) {
        t57 t57Var = this.a;
        fp8Var.P(t57Var.f(x27Var, fp8Var, this.b), t57Var.f(x27Var, fp8Var, this.c));
    }
}
