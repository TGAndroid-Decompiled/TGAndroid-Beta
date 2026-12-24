package defpackage;

import java.io.File;
public final class xa0 {
    public final wa0 a;
    public final String b;
    public final File c;

    public xa0(wa0 wa0Var, String str, File file) {
        this.a = wa0Var;
        if (str != null) {
            this.b = str;
            this.c = file;
            return;
        }
        uod.j("Null sessionId");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof xa0) {
                xa0 xa0Var = (xa0) obj;
                if (this.a.equals(xa0Var.a) && this.b.equals(xa0Var.b) && this.c.equals(xa0Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.a + ", sessionId=" + this.b + ", reportFile=" + this.c + "}";
    }
}
