package defpackage;

import android.net.Uri;
public final class xy6 {
    public static final String b;
    public final Uri a;

    static {
        String str = pmc.a;
        b = "0";
    }

    public xy6(yl4 yl4Var) {
        this.a = (Uri) yl4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof xy6) && this.a.equals(((xy6) obj).a)) {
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
