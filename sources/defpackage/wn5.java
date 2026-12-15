package defpackage;

import j$.util.Objects;
public final class wn5 {
    public final fs4 a;
    public final String b;
    public final String c;

    public wn5(fs4 fs4Var, String str, String str2) {
        es4 a = fs4Var.a();
        a.a = null;
        a.l = null;
        this.a = new fs4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof wn5) {
                wn5 wn5Var = (wn5) obj;
                if (this.a.equals(wn5Var.a) && Objects.equals(this.b, wn5Var.b) && Objects.equals(this.c, wn5Var.c)) {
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
