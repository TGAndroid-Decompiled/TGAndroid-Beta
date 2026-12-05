package defpackage;

import java.io.Serializable;
public final class xk9 implements Serializable {
    public final Throwable a;

    public xk9(Throwable th) {
        th.getClass();
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xk9) {
            if (yv5.a(this.a, ((xk9) obj).a)) {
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
