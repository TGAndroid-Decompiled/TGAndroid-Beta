package defpackage;
public final class wz7 implements e46 {
    public final e46 a;
    public final pia b;

    public wz7(e46 e46Var) {
        e46Var.getClass();
        this.a = e46Var;
        this.b = new pia(e46Var.d());
    }

    @Override
    public final void b(d50 d50Var, Object obj) {
        if (obj != null) {
            d50Var.j(this.a, obj);
        } else {
            d50Var.g();
        }
    }

    @Override
    public final Object c(cmi cmiVar) {
        if (cmiVar.i()) {
            return cmiVar.l(this.a);
        }
        return null;
    }

    @Override
    public final oia d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && wz7.class == obj.getClass() && vy5.a(this.a, ((wz7) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
