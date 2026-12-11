package defpackage;

import j$.util.Objects;
public final class z40 {
    public final sr4 a;
    public final xt5 b;
    public final j0c c;
    public final b57 d;

    public z40(mga mgaVar) {
        this.a = (sr4) mgaVar.b;
        this.b = (xt5) mgaVar.c;
        this.c = (j0c) mgaVar.d;
        this.d = (b57) mgaVar.e;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof z40) {
                z40 z40Var = (z40) obj;
                if (this.a.equals(z40Var.a) && Objects.equals(this.b, z40Var.b) && this.c.equals(z40Var.c) && Objects.equals(this.d, z40Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 961;
        int i = 0;
        xt5 xt5Var = this.b;
        if (xt5Var == null) {
            hashCode = 0;
        } else {
            hashCode = xt5Var.hashCode();
        }
        int hashCode3 = (this.c.hashCode() + ((hashCode2 + hashCode) * 31)) * 31;
        b57 b57Var = this.d;
        if (b57Var != null) {
            i = b57Var.hashCode();
        }
        return hashCode3 + i;
    }
}
