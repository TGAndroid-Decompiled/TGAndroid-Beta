package defpackage;

import java.util.Arrays;
public final class wnd implements wp {
    public static final wnd b = new wnd(null);
    public final String a;

    public wnd(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wnd)) {
            return false;
        }
        return a3h.a(this.a, ((wnd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
