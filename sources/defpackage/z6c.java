package defpackage;

import java.util.Collections;
import java.util.List;
public final class z6c {
    public static final String c;
    public static final String d;
    public final t6c a;
    public final or5 b;

    static {
        String str = ghc.a;
        c = "0";
        d = "1";
    }

    public z6c(t6c t6cVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= t6cVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = t6cVar;
        this.b = or5.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && z6c.class == obj.getClass()) {
            z6c z6cVar = (z6c) obj;
            if (this.a.equals(z6cVar.a) && this.b.equals(z6cVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public z6c(t6c t6cVar, int i) {
        this(t6cVar, or5.u(Integer.valueOf(i)));
    }
}
