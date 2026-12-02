package defpackage;

import java.util.List;
public final class x90 extends l13 {
    public final String a;
    public final int b;
    public final List c;

    public x90(String str, int i, List list) {
        this.a = str;
        this.b = i;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l13) {
            x90 x90Var = (x90) ((l13) obj);
            if (this.a.equals(x90Var.a) && this.b == x90Var.b && this.c.equals(x90Var.c)) {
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
