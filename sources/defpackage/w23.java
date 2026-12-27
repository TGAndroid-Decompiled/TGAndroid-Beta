package defpackage;

import j$.util.Objects;
public final class w23 {
    public String a;
    public String b;
    public String c;
    public String d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w23.class == obj.getClass()) {
            w23 w23Var = (w23) obj;
            if (Objects.equals(this.a, w23Var.a) && Objects.equals(this.c, w23Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.c);
    }
}
