package defpackage;
public abstract class zv4 implements Cloneable {
    public final bw4 a;
    public bw4 b;

    public zv4(bw4 bw4Var) {
        this.a = bw4Var;
        if (!bw4Var.g()) {
            this.b = bw4Var.i();
        } else {
            wd6.i("Default instance must be immutable.");
            throw null;
        }
    }

    public final bw4 a() {
        bw4 b = b();
        b.getClass();
        if (bw4.f(b, true)) {
            return b;
        }
        throw new ddc();
    }

    public final bw4 b() {
        boolean g = this.b.g();
        bw4 bw4Var = this.b;
        if (!g) {
            return bw4Var;
        }
        bw4Var.getClass();
        d09 d09Var = d09.c;
        d09Var.getClass();
        d09Var.a(bw4Var.getClass()).c(bw4Var);
        bw4Var.h();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            bw4 i = this.a.i();
            bw4 bw4Var = this.b;
            d09 d09Var = d09.c;
            d09Var.getClass();
            d09Var.a(i.getClass()).b(i, bw4Var);
            this.b = i;
        }
    }

    public final Object clone() {
        zv4 zv4Var = (zv4) this.a.c(5);
        zv4Var.b = b();
        return zv4Var;
    }
}
