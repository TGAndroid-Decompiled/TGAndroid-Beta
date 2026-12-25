package defpackage;
public abstract class yod {
    public final ipd a;
    public x26[] b;

    public yod() {
        this(new ipd());
    }

    public final void a() {
        x26[] x26VarArr = this.b;
        if (x26VarArr != null) {
            x26 x26Var = x26VarArr[0];
            x26 x26Var2 = x26VarArr[1];
            ipd ipdVar = this.a;
            if (x26Var2 == null) {
                x26Var2 = ipdVar.a.f(2);
            }
            if (x26Var == null) {
                x26Var = ipdVar.a.f(1);
            }
            h(x26.a(x26Var, x26Var2));
            x26 x26Var3 = this.b[sqf.a(16)];
            if (x26Var3 != null) {
                g(x26Var3);
            }
            x26 x26Var4 = this.b[sqf.a(32)];
            if (x26Var4 != null) {
                e(x26Var4);
            }
            x26 x26Var5 = this.b[sqf.a(64)];
            if (x26Var5 != null) {
                i(x26Var5);
            }
        }
    }

    public abstract ipd b();

    public void c(int i, x26 x26Var) {
        if (this.b == null) {
            this.b = new x26[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[sqf.a(i2)] = x26Var;
            }
        }
    }

    public void d(int i, x26 x26Var) {
        if (i != 8) {
            return;
        }
        to6.k("Ignoring visibility inset not available for IME");
    }

    public abstract void f(x26 x26Var);

    public abstract void h(x26 x26Var);

    public yod(ipd ipdVar) {
        this.a = ipdVar;
    }

    public void e(x26 x26Var) {
    }

    public void g(x26 x26Var) {
    }

    public void i(x26 x26Var) {
    }

    public void j(int i, boolean z) {
    }
}
