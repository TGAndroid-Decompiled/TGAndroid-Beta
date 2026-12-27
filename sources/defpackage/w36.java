package defpackage;

import java.util.Iterator;
public final class w36 implements Iterable {
    public static final w36 d = new w36(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public w36(int i, int i2, int i3) {
        if (i3 != 0) {
            if (i3 != Integer.MIN_VALUE) {
                this.a = i;
                this.b = r4h.a(i, i2, i3);
                this.c = i3;
                return;
            }
            po6.j("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        po6.j("Step must be non-zero.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof w36) {
            if (!isEmpty() || !((w36) obj).isEmpty()) {
                w36 w36Var = (w36) obj;
                if (this.a == w36Var.a && this.b == w36Var.b) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.a * 31) + this.b;
    }

    public final boolean isEmpty() {
        if (this.a > this.b) {
            return true;
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        return new v36(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
