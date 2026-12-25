package defpackage;

import j$.util.Objects;
public final class xkb {
    public final String a;
    public final String b;
    public final ykb c;

    public xkb(String str, String str2, ykb ykbVar) {
        this.a = str;
        this.b = str2;
        this.c = ykbVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof xkb) {
                xkb xkbVar = (xkb) obj;
                if (this.a.equals(xkbVar.a) && this.b.equals(xkbVar.b) && this.c.equals(xkbVar.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
