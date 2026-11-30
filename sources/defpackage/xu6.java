package defpackage;

import android.net.Uri;
public final class xu6 {
    public static final String b;
    public final Uri a;

    static {
        String str = egc.a;
        b = "0";
    }

    public xu6(yj3 yj3Var) {
        this.a = (Uri) yj3Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof xu6) && this.a.equals(((xu6) obj).a)) {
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
