package defpackage;

import j$.util.Objects;
public final class zdb {
    public final String a;
    public final String b;
    public final aeb c;

    public zdb(String str, String str2, aeb aebVar) {
        this.a = str;
        this.b = str2;
        this.c = aebVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof zdb) {
                zdb zdbVar = (zdb) obj;
                if (this.a.equals(zdbVar.a) && this.b.equals(zdbVar.b) && this.c.equals(zdbVar.c)) {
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
