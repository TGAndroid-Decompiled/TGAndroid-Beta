package defpackage;

import java.util.Collections;
import java.util.List;
public final class x7c {
    public static final String c;
    public static final String d;
    public final r7c a;
    public final ks5 b;

    static {
        String str = hic.a;
        c = "0";
        d = "1";
    }

    public x7c(r7c r7cVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= r7cVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = r7cVar;
        this.b = ks5.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && x7c.class == obj.getClass()) {
            x7c x7cVar = (x7c) obj;
            if (this.a.equals(x7cVar.a) && this.b.equals(x7cVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public x7c(r7c r7cVar, int i) {
        this(r7cVar, ks5.u(Integer.valueOf(i)));
    }
}
