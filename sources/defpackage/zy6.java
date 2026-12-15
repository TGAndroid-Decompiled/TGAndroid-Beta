package defpackage;

import android.net.Uri;
public final class zy6 {
    public static final String b;
    public final Uri a;

    static {
        String str = smc.a;
        b = "0";
    }

    public zy6(yl4 yl4Var) {
        this.a = (Uri) yl4Var.b;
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
