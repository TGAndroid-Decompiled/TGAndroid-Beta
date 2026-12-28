package defpackage;

import java.lang.ref.WeakReference;
public final class xv7 implements uv7 {
    public final yv7 a;
    public final WeakReference b;
    public final int c;

    public xv7(yv7 yv7Var, uv7 uv7Var) {
        this.a = yv7Var;
        this.b = new WeakReference(uv7Var);
        this.c = System.identityHashCode(uv7Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        uv7 uv7Var = (uv7) this.b.get();
        if (uv7Var != null) {
            uv7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        uv7 uv7Var;
        if (this != obj) {
            if ((obj instanceof xv7) && (uv7Var = (uv7) this.b.get()) != null && uv7Var == ((xv7) obj).b.get()) {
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
