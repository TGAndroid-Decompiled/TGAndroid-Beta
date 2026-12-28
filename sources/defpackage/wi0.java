package defpackage;

import j$.util.Objects;
public final class wi0 {
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public wi0(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wi0)) {
            return false;
        }
        wi0 wi0Var = (wi0) obj;
        if (this.c == wi0Var.c && this.d == wi0Var.d && Objects.equals(this.a, wi0Var.a) && Objects.equals(this.b, wi0Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, Integer.valueOf(this.c), Integer.valueOf(this.d));
    }
}
