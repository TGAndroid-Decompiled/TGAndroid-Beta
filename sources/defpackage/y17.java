package defpackage;

import java.util.Arrays;
public final class y17 {
    public final long a;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof y17) && this.a == ((y17) obj).a && d4f.a(null, null)) {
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
