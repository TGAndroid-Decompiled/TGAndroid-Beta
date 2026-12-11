package defpackage;

import android.net.Uri;
public final class yx6 {
    public static final String b;
    public final Uri a;

    static {
        String str = nkc.a;
        b = "0";
    }

    public yx6(fj4 fj4Var) {
        this.a = (Uri) fj4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof yx6) && this.a.equals(((yx6) obj).a)) {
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
