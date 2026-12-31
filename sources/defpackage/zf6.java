package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class zf6 {
    public final Uri a;
    public final String b;

    public zf6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zf6)) {
            return false;
        }
        zf6 zf6Var = (zf6) obj;
        if (Objects.equals(this.a, zf6Var.a) && Objects.equals(this.b, zf6Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public zf6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
