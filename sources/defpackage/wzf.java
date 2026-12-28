package defpackage;
public abstract class wzf {
    public final g0g a;
    public dx5[] b;

    public wzf() {
        this(new g0g());
    }

    public final void a() {
        dx5[] dx5VarArr = this.b;
        if (dx5VarArr != null) {
            dx5 dx5Var = dx5VarArr[0];
            dx5 dx5Var2 = dx5VarArr[1];
            g0g g0gVar = this.a;
            if (dx5Var2 == null) {
                dx5Var2 = g0gVar.a.f(2);
            }
            if (dx5Var == null) {
                dx5Var = g0gVar.a.f(1);
            }
            h(dx5.a(dx5Var, dx5Var2));
            dx5 dx5Var3 = this.b[r2i.a(16)];
            if (dx5Var3 != null) {
                g(dx5Var3);
            }
            dx5 dx5Var4 = this.b[r2i.a(32)];
            if (dx5Var4 != null) {
                e(dx5Var4);
            }
            dx5 dx5Var5 = this.b[r2i.a(64)];
            if (dx5Var5 != null) {
                i(dx5Var5);
            }
        }
    }

    public abstract g0g b();

    public void c(int i, dx5 dx5Var) {
        if (this.b == null) {
            this.b = new dx5[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[r2i.a(i2)] = dx5Var;
            }
        }
    }

    public void d(int i, dx5 dx5Var) {
        if (i != 8) {
            return;
        }
        ji6.l("Ignoring visibility inset not available for IME");
    }

    public abstract void f(dx5 dx5Var);

    public abstract void h(dx5 dx5Var);

    public wzf(g0g g0gVar) {
        this.a = g0gVar;
    }

    public void e(dx5 dx5Var) {
    }

    public void g(dx5 dx5Var) {
    }

    public void i(dx5 dx5Var) {
    }

    public void j(int i, boolean z) {
    }
}
