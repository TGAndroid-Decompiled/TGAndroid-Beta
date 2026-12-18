package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class wn6 {
    public final Uri a;
    public final String b;

    public wn6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wn6)) {
            return false;
        }
        wn6 wn6Var = (wn6) obj;
        if (Objects.equals(this.a, wn6Var.a) && Objects.equals(this.b, wn6Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public wn6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
