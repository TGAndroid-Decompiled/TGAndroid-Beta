package defpackage;

import j$.util.Objects;
public final class wlb {
    public final String a;
    public final String b;
    public final xlb c;

    public wlb(String str, String str2, xlb xlbVar) {
        this.a = str;
        this.b = str2;
        this.c = xlbVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof wlb) {
                wlb wlbVar = (wlb) obj;
                if (this.a.equals(wlbVar.a) && this.b.equals(wlbVar.b) && this.c.equals(wlbVar.c)) {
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
