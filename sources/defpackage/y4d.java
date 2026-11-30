package defpackage;
public abstract class y4d {
    public final i5d a;
    public lr5[] b;

    public y4d() {
        this(new i5d());
    }

    public final void a() {
        lr5[] lr5VarArr = this.b;
        if (lr5VarArr != null) {
            lr5 lr5Var = lr5VarArr[0];
            lr5 lr5Var2 = lr5VarArr[1];
            i5d i5dVar = this.a;
            if (lr5Var2 == null) {
                lr5Var2 = i5dVar.a.f(2);
            }
            if (lr5Var == null) {
                lr5Var = i5dVar.a.f(1);
            }
            g(lr5.a(lr5Var, lr5Var2));
            lr5 lr5Var3 = this.b[z5f.a(16)];
            if (lr5Var3 != null) {
                f(lr5Var3);
            }
            lr5 lr5Var4 = this.b[z5f.a(32)];
            if (lr5Var4 != null) {
                d(lr5Var4);
            }
            lr5 lr5Var5 = this.b[z5f.a(64)];
            if (lr5Var5 != null) {
                h(lr5Var5);
            }
        }
    }

    public abstract i5d b();

    public void c(int i, lr5 lr5Var) {
        if (this.b == null) {
            this.b = new lr5[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[z5f.a(i2)] = lr5Var;
            }
        }
    }

    public abstract void e(lr5 lr5Var);

    public abstract void g(lr5 lr5Var);

    public y4d(i5d i5dVar) {
        this.a = i5dVar;
    }

    public void d(lr5 lr5Var) {
    }

    public void f(lr5 lr5Var) {
    }

    public void h(lr5 lr5Var) {
    }

    public void i(int i, boolean z) {
    }
}
