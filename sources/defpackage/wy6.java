package defpackage;

import android.net.Uri;
public final class wy6 {
    public static final String b;
    public final Uri a;

    static {
        String str = nmc.a;
        b = "0";
    }

    public wy6(xl4 xl4Var) {
        this.a = (Uri) xl4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof wy6) && this.a.equals(((wy6) obj).a)) {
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
