package defpackage;

import j$.util.Objects;
public final class yn5 {
    public final hs4 a;
    public final String b;
    public final String c;

    public yn5(hs4 hs4Var, String str, String str2) {
        gs4 a = hs4Var.a();
        a.a = null;
        a.l = null;
        this.a = new hs4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof yn5) {
                yn5 yn5Var = (yn5) obj;
                if (this.a.equals(yn5Var.a) && Objects.equals(this.b, yn5Var.b) && Objects.equals(this.c, yn5Var.c)) {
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
