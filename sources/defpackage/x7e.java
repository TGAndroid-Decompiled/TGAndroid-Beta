package defpackage;

import java.lang.ref.WeakReference;
public final class x7e extends WeakReference {
    public final int a;

    public x7e(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == x7e.class) {
            if (this == obj) {
                return true;
            }
            x7e x7eVar = (x7e) obj;
            if (this.a == x7eVar.a && get() == x7eVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
