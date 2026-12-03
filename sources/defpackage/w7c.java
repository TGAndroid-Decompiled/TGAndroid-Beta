package defpackage;

import java.util.Collections;
import java.util.List;
public final class w7c {
    public static final String c;
    public static final String d;
    public final q7c a;
    public final is5 b;

    static {
        String str = gic.a;
        c = "0";
        d = "1";
    }

    public w7c(q7c q7cVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= q7cVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = q7cVar;
        this.b = is5.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w7c.class == obj.getClass()) {
            w7c w7cVar = (w7c) obj;
            if (this.a.equals(w7cVar.a) && this.b.equals(w7cVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public w7c(q7c q7cVar, int i) {
        this(q7cVar, is5.u(Integer.valueOf(i)));
    }
}
