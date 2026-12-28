package defpackage;

import android.net.Uri;
public final class zy6 {
    public static final String b;
    public final Uri a;

    static {
        String str = t7f.a;
        b = "0";
    }

    public zy6(yd3 yd3Var) {
        this.a = (Uri) yd3Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof zy6) && this.a.equals(((zy6) obj).a)) {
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
