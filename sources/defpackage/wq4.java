package defpackage;

import j$.util.Objects;
import java.util.List;
public final class wq4 {
    public String a;
    public String b;
    public List c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wq4)) {
            return false;
        }
        wq4 wq4Var = (wq4) obj;
        if (Objects.equals(this.a, wq4Var.a) && Objects.equals(this.b, wq4Var.b) && Objects.equals(this.c, wq4Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
