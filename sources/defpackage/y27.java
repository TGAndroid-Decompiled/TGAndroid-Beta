package defpackage;

import java.util.Arrays;
public final class y27 {
    public final long a;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof y27) && this.a == ((y27) obj).a && l6f.a(null, null)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), 0, Boolean.FALSE, null});
    }
}
