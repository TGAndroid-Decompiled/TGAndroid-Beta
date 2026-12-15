package defpackage;

import java.io.Serializable;
public final class xm9 implements Serializable {
    public final Throwable a;

    public xm9(Throwable th) {
        th.getClass();
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xm9) {
            if (by5.a(this.a, ((xm9) obj).a)) {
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
