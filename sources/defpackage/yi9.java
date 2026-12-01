package defpackage;

import java.io.Serializable;
public final class yi9 implements Serializable {
    public final Throwable a;

    public yi9(Throwable th) {
        th.getClass();
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yi9) {
            if (uu5.a(this.a, ((yi9) obj).a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.a + ')';
    }
}
