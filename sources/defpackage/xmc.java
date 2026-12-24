package defpackage;

import java.util.Collections;
import java.util.List;
public final class xmc {
    public static final String c;
    public static final String d;
    public final rmc a;
    public final b16 b;

    static {
        String str = ayc.a;
        c = "0";
        d = "1";
    }

    public xmc(rmc rmcVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= rmcVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = rmcVar;
        this.b = b16.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xmc.class == obj.getClass()) {
            xmc xmcVar = (xmc) obj;
            if (this.a.equals(xmcVar.a) && this.b.equals(xmcVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public xmc(rmc rmcVar, int i) {
        this(rmcVar, b16.u(Integer.valueOf(i)));
    }
}
