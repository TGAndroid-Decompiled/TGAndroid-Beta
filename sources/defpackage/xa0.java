package defpackage;

import java.util.List;
public final class xa0 extends wz2 {
    public final String a;
    public final int b;
    public final List c;

    public xa0(String str, int i, List list) {
        this.a = str;
        this.b = i;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof wz2) {
            xa0 xa0Var = (xa0) ((wz2) obj);
            if (this.a.equals(xa0Var.a) && this.b == xa0Var.b && this.c.equals(xa0Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        return "Thread{name=" + this.a + ", importance=" + this.b + ", frames=" + this.c + "}";
    }
}
