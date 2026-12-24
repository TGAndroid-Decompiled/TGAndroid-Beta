package defpackage;

import java.util.Collections;
import java.util.List;
public final class yec {
    public static final String c;
    public static final String d;
    public final sec a;
    public final lv5 b;

    static {
        String str = spc.a;
        c = "0";
        d = "1";
    }

    public yec(sec secVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= secVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = secVar;
        this.b = lv5.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yec.class == obj.getClass()) {
            yec yecVar = (yec) obj;
            if (this.a.equals(yecVar.a) && this.b.equals(yecVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public yec(sec secVar, int i) {
        this(secVar, lv5.u(Integer.valueOf(i)));
    }
}
