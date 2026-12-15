package defpackage;

import j$.util.Objects;
public final class x03 {
    public String a;
    public String b;
    public String c;
    public String d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && x03.class == obj.getClass()) {
            x03 x03Var = (x03) obj;
            if (Objects.equals(this.a, x03Var.a) && Objects.equals(this.c, x03Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.c);
    }
}
