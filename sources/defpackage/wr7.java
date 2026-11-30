package defpackage;
public final class wr7 implements iy5 {
    public final iy5 a;
    public final cba b;

    public wr7(iy5 iy5Var) {
        iy5Var.getClass();
        this.a = iy5Var;
        this.b = new cba(iy5Var.d());
    }

    @Override
    public final void b(c30 c30Var, Object obj) {
        if (obj != null) {
            c30Var.j(this.a, obj);
        } else {
            c30Var.g();
        }
    }

    @Override
    public final Object c(vnf vnfVar) {
        if (vnfVar.i()) {
            return vnfVar.l(this.a);
        }
        return null;
    }

    @Override
    public final bba d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && wr7.class == obj.getClass() && us5.a(this.a, ((wr7) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
