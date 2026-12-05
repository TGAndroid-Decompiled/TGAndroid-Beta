package defpackage;

import android.net.Uri;
public final class zw6 {
    public static final String b;
    public final Uri a;

    static {
        String str = wjc.a;
        b = "0";
    }

    public zw6(qj4 qj4Var) {
        this.a = (Uri) qj4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof zw6) && this.a.equals(((zw6) obj).a)) {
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
