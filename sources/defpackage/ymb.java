package defpackage;

import java.util.Arrays;
public final class ymb implements vn {
    public static final ymb b = new ymb(null);
    public final String a;

    public ymb(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ymb)) {
            return false;
        }
        return txe.a(this.a, ((ymb) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
