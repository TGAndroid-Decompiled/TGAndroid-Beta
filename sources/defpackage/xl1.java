package defpackage;

import java.util.Iterator;
public final class xl1 implements Iterable {
    public final char a;
    public final char b;

    static {
        new xl1((char) 1, (char) 0);
    }

    public xl1(char c, char c2) {
        this.a = c;
        this.b = (char) ezh.a(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xl1) {
            char c = this.a;
            char c2 = this.b;
            if (vy5.d(c, c2) > 0) {
                xl1 xl1Var = (xl1) obj;
                if (vy5.d(xl1Var.a, xl1Var.b) > 0) {
                    return true;
                }
            }
            xl1 xl1Var2 = (xl1) obj;
            if (c == xl1Var2.a && c2 == xl1Var2.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        char c = this.a;
        char c2 = this.b;
        if (vy5.d(c, c2) > 0) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override
    public final Iterator iterator() {
        return new wl1(this.a, this.b);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
