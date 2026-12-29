package defpackage;

import j$.util.Objects;
public final class xz6 {
    public final boolean a;
    public final String b;
    public final String c;

    public xz6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && xz6.class == obj.getClass()) {
                xz6 xz6Var = (xz6) obj;
                if (this.a == xz6Var.a && Objects.equals(this.b, xz6Var.b) && Objects.equals(this.c, xz6Var.c)) {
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
