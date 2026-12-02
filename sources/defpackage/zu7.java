package defpackage;
public final class zu7 implements d16 {
    public final d16 a;
    public final cea b;

    public zu7(d16 d16Var) {
        d16Var.getClass();
        this.a = d16Var;
        this.b = new cea(d16Var.d());
    }

    @Override
    public final void b(z30 z30Var, Object obj) {
        if (obj != null) {
            z30Var.j(this.a, obj);
        } else {
            z30Var.g();
        }
    }

    @Override
    public final Object c(qrf qrfVar) {
        if (qrfVar.i()) {
            return qrfVar.l(this.a);
        }
        return null;
    }

    @Override
    public final bea d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zu7.class == obj.getClass() && pv5.a(this.a, ((zu7) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
