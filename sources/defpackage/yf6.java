package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class yf6 {
    public final Uri a;
    public final String b;

    public yf6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yf6)) {
            return false;
        }
        yf6 yf6Var = (yf6) obj;
        if (Objects.equals(this.a, yf6Var.a) && Objects.equals(this.b, yf6Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public yf6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
