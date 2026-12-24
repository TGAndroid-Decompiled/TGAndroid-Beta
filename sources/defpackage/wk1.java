package defpackage;
public final class wk1 extends xk1 {
    public final Throwable a;

    public wk1(Throwable th) {
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof wk1) {
            if (ry5.a(this.a, ((wk1) obj).a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override
    public final String toString() {
        return "Closed(" + this.a + ')';
    }
}
