package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class xf6 {
    public final Uri a;
    public final String b;

    public xf6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xf6)) {
            return false;
        }
        xf6 xf6Var = (xf6) obj;
        if (Objects.equals(this.a, xf6Var.a) && Objects.equals(this.b, xf6Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public xf6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
