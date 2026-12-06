package defpackage;

import j$.util.Objects;
public final class ww6 {
    public final boolean a;
    public final String b;
    public final String c;

    public ww6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ww6.class == obj.getClass()) {
                ww6 ww6Var = (ww6) obj;
                if (this.a == ww6Var.a && Objects.equals(this.b, ww6Var.b) && Objects.equals(this.c, ww6Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), this.b, this.c);
    }
}
