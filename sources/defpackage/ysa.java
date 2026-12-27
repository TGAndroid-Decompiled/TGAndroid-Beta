package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
public final class ysa {
    public static final String b;
    public static final String c;
    public final zsa a;

    static {
        m67.a("media3.session");
        String str = ghe.a;
        b = "0";
        c = "1";
    }

    public ysa(int i, String str, uc7 uc7Var, Bundle bundle, MediaSession.Token token) {
        this.a = new zsa(i, str, uc7Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ysa)) {
            return false;
        }
        return this.a.equals(((ysa) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
