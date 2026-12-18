package defpackage;

import java.io.File;
public final class x90 {
    public final w90 a;
    public final String b;
    public final File c;

    public x90(w90 w90Var, String str, File file) {
        this.a = w90Var;
        if (str != null) {
            this.b = str;
            this.c = file;
            return;
        }
        ild.c("Null sessionId");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof x90) {
                x90 x90Var = (x90) obj;
                if (this.a.equals(x90Var.a) && this.b.equals(x90Var.b) && this.c.equals(x90Var.c)) {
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
