package defpackage;

import j$.util.Objects;
public final class zbb {
    public final String a;
    public final String b;
    public final acb c;

    public zbb(String str, String str2, acb acbVar) {
        this.a = str;
        this.b = str2;
        this.c = acbVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof zbb) {
                zbb zbbVar = (zbb) obj;
                if (this.a.equals(zbbVar.a) && this.b.equals(zbbVar.b) && this.c.equals(zbbVar.c)) {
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
