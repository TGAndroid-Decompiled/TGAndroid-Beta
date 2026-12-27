package defpackage;

import android.net.Uri;
public final class x57 {
    public static final String b;
    public final Uri a;

    static {
        String str = ghe.a;
        b = "0";
    }

    public x57(kc5 kc5Var) {
        this.a = (Uri) kc5Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof x57) && this.a.equals(((x57) obj).a)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
