package defpackage;
public abstract class vy4 implements Cloneable {
    public final xy4 a;
    public xy4 b;

    public vy4(xy4 xy4Var) {
        this.a = xy4Var;
        if (!xy4Var.g()) {
            this.b = xy4Var.i();
        } else {
            ei6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final xy4 a() {
        xy4 b = b();
        b.getClass();
        if (xy4.f(b, true)) {
            return b;
        }
        throw new ejc();
    }

    public final xy4 b() {
        boolean g = this.b.g();
        xy4 xy4Var = this.b;
        if (!g) {
            return xy4Var;
        }
        xy4Var.getClass();
        q59 q59Var = q59.c;
        q59Var.getClass();
        q59Var.a(xy4Var.getClass()).c(xy4Var);
        xy4Var.h();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            xy4 i = this.a.i();
            xy4 xy4Var = this.b;
            q59 q59Var = q59.c;
            q59Var.getClass();
            q59Var.a(i.getClass()).b(i, xy4Var);
            this.b = i;
        }
    }

    public final Object clone() {
        vy4 vy4Var = (vy4) this.a.c(5);
        vy4Var.b = b();
        return vy4Var;
    }
}
