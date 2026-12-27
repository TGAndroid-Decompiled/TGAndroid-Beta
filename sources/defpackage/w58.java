package defpackage;
public final class w58 implements aa6 {
    public final aa6 a;
    public final yqa b;

    public w58(aa6 aa6Var) {
        aa6Var.getClass();
        this.a = aa6Var;
        this.b = new yqa(aa6Var.d());
    }

    @Override
    public final void b(s50 s50Var, Object obj) {
        if (obj != null) {
            s50Var.j(this.a, obj);
        } else {
            s50Var.g();
        }
    }

    @Override
    public final Object c(bsh bshVar) {
        if (bshVar.i()) {
            return bshVar.l(this.a);
        }
        return null;
    }

    @Override
    public final xqa d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w58.class == obj.getClass() && i46.a(this.a, ((w58) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
