package defpackage;

import android.net.Uri;
public final class vv6 {
    public static final String b;
    public final Uri a;

    static {
        String str = jhc.a;
        b = "0";
    }

    public vv6(mi4 mi4Var) {
        this.a = (Uri) mi4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof vv6) && this.a.equals(((vv6) obj).a)) {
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
