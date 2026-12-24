package defpackage;

import java.util.Arrays;
public final class xwb implements xo {
    public static final xwb b = new xwb(null);
    public final String a;

    public xwb(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xwb)) {
            return false;
        }
        return o9f.a(this.a, ((xwb) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
