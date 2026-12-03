package defpackage;
public final class yu7 implements c16 {
    public final c16 a;
    public final bea b;

    public yu7(c16 c16Var) {
        c16Var.getClass();
        this.a = c16Var;
        this.b = new bea(c16Var.d());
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
    public final Object c(prf prfVar) {
        if (prfVar.i()) {
            return prfVar.l(this.a);
        }
        return null;
    }

    @Override
    public final aea d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yu7.class == obj.getClass() && ov5.a(this.a, ((yu7) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
