package defpackage;

import j$.util.Objects;
public final class z40 {
    public final ur4 a;
    public final yt5 b;
    public final o0c c;
    public final n57 d;

    public z40(uga ugaVar) {
        this.a = (ur4) ugaVar.b;
        this.b = (yt5) ugaVar.c;
        this.c = (o0c) ugaVar.d;
        this.d = (n57) ugaVar.e;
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
        yt5 yt5Var = this.b;
        if (yt5Var == null) {
            hashCode = 0;
        } else {
            hashCode = yt5Var.hashCode();
        }
        int hashCode3 = (this.c.hashCode() + ((hashCode2 + hashCode) * 31)) * 31;
        n57 n57Var = this.d;
        if (n57Var != null) {
            i = n57Var.hashCode();
        }
        return hashCode3 + i;
    }
}
