package defpackage;

import j$.util.Objects;
public final class wt5 {
    public final gx4 a;
    public final String b;
    public final String c;

    public wt5(gx4 gx4Var, String str, String str2) {
        fx4 a = gx4Var.a();
        a.a = null;
        a.l = null;
        this.a = new gx4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof wt5) {
                wt5 wt5Var = (wt5) obj;
                if (this.a.equals(wt5Var.a) && Objects.equals(this.b, wt5Var.b) && Objects.equals(this.c, wt5Var.c)) {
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
