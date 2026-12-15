package defpackage;
public abstract class xy4 implements Cloneable {
    public final zy4 a;
    public zy4 b;

    public xy4(zy4 zy4Var) {
        this.a = zy4Var;
        if (!zy4Var.g()) {
            this.b = zy4Var.i();
        } else {
            gi6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final zy4 a() {
        zy4 b = b();
        b.getClass();
        if (zy4.f(b, true)) {
            return b;
        }
        throw new ljc();
    }

    public final zy4 b() {
        boolean g = this.b.g();
        zy4 zy4Var = this.b;
        if (!g) {
            return zy4Var;
        }
        zy4Var.getClass();
        t59 t59Var = t59.c;
        t59Var.getClass();
        t59Var.a(zy4Var.getClass()).c(zy4Var);
        zy4Var.h();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            zy4 i = this.a.i();
            zy4 zy4Var = this.b;
            t59 t59Var = t59.c;
            t59Var.getClass();
            t59Var.a(i.getClass()).b(i, zy4Var);
            this.b = i;
        }
    }

    public final Object clone() {
        xy4 xy4Var = (xy4) this.a.c(5);
        xy4Var.b = b();
        return xy4Var;
    }
}
