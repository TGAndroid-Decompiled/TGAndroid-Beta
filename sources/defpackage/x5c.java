package defpackage;

import java.util.Collections;
import java.util.List;
public final class x5c {
    public static final String c;
    public static final String d;
    public final r5c a;
    public final sq5 b;

    static {
        String str = egc.a;
        c = "0";
        d = "1";
    }

    public x5c(r5c r5cVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= r5cVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = r5cVar;
        this.b = sq5.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && x5c.class == obj.getClass()) {
            x5c x5cVar = (x5c) obj;
            if (this.a.equals(x5cVar.a) && this.b.equals(x5cVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public x5c(r5c r5cVar, int i) {
        this(r5cVar, sq5.u(Integer.valueOf(i)));
    }
}
