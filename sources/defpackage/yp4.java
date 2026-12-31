package defpackage;

import j$.util.Objects;
import java.util.List;
public final class yp4 {
    public String a;
    public String b;
    public List c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yp4)) {
            return false;
        }
        yp4 yp4Var = (yp4) obj;
        if (Objects.equals(this.a, yp4Var.a) && Objects.equals(this.b, yp4Var.b) && Objects.equals(this.c, yp4Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
