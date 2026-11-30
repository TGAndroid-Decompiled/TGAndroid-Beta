package defpackage;

import java.io.Serializable;
public final class xh9 implements Serializable {
    public final Throwable a;

    public xh9(Throwable th) {
        th.getClass();
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xh9) {
            if (xt5.a(this.a, ((xh9) obj).a)) {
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
