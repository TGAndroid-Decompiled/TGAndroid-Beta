package defpackage;

import java.lang.ref.WeakReference;
public final class wdh extends WeakReference {
    public final int a;

    public wdh(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == wdh.class) {
            if (this == obj) {
                return true;
            }
            wdh wdhVar = (wdh) obj;
            if (this.a == wdhVar.a && get() == wdhVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
