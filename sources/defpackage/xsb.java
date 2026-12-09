package defpackage;

import java.util.Arrays;
public final class xsb implements wo {
    public static final xsb b = new xsb(null);
    public final String a;

    public xsb(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xsb)) {
            return false;
        }
        return m4f.a(this.a, ((xsb) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
