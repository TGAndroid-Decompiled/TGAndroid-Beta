package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class yo6 {
    public final Uri a;
    public final String b;

    public yo6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yo6)) {
            return false;
        }
        yo6 yo6Var = (yo6) obj;
        if (Objects.equals(this.a, yo6Var.a) && Objects.equals(this.b, yo6Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public yo6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
