package defpackage;
public abstract class ww4 implements Cloneable {
    public final yw4 a;
    public yw4 b;

    public ww4(yw4 yw4Var) {
        this.a = yw4Var;
        if (!yw4Var.g()) {
            this.b = yw4Var.i();
        } else {
            ue6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final yw4 a() {
        yw4 b = b();
        b.getClass();
        if (yw4.f(b, true)) {
            return b;
        }
        throw new iec();
    }

    public final yw4 b() {
        boolean g = this.b.g();
        yw4 yw4Var = this.b;
        if (!g) {
            return yw4Var;
        }
        yw4Var.getClass();
        g19 g19Var = g19.c;
        g19Var.getClass();
        g19Var.a(yw4Var.getClass()).c(yw4Var);
        yw4Var.h();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            yw4 i = this.a.i();
            yw4 yw4Var = this.b;
            g19 g19Var = g19.c;
            g19Var.getClass();
            g19Var.a(i.getClass()).b(i, yw4Var);
            this.b = i;
        }
    }

    public final Object clone() {
        ww4 ww4Var = (ww4) this.a.c(5);
        ww4Var.b = b();
        return ww4Var;
    }
}
