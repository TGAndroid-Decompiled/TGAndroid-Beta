package defpackage;

import java.lang.ref.WeakReference;
public final class xt7 implements ut7 {
    public final yt7 a;
    public final WeakReference b;
    public final int c;

    public xt7(yt7 yt7Var, ut7 ut7Var) {
        this.a = yt7Var;
        this.b = new WeakReference(ut7Var);
        this.c = System.identityHashCode(ut7Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ut7 ut7Var = (ut7) this.b.get();
        if (ut7Var != null) {
            ut7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        ut7 ut7Var;
        if (this != obj) {
            if ((obj instanceof xt7) && (ut7Var = (ut7) this.b.get()) != null && ut7Var == ((xt7) obj).b.get()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.c;
    }
}
