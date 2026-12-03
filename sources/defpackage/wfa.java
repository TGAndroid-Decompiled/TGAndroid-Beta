package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
public final class wfa {
    public static final String b;
    public static final String c;
    public final xfa a;

    static {
        cx6.a("media3.session");
        String str = gic.a;
        b = "0";
        c = "1";
    }

    public wfa(int i, String str, o37 o37Var, Bundle bundle, MediaSession.Token token) {
        this.a = new xfa(i, str, o37Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wfa)) {
            return false;
        }
        return this.a.equals(((wfa) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
