package defpackage;

import java.util.Iterator;
public final class x26 implements Iterable {
    public static final x26 d = new x26(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public x26(int i, int i2, int i3) {
        if (i3 != 0) {
            if (i3 != Integer.MIN_VALUE) {
                this.a = i;
                this.b = xif.a(i, i2, i3);
                this.c = i3;
                return;
            }
            nn6.k("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        nn6.k("Step must be non-zero.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x26) {
            if (!isEmpty() || !((x26) obj).isEmpty()) {
                x26 x26Var = (x26) obj;
                if (this.a == x26Var.a && this.b == x26Var.b) {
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
        return new w26(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
