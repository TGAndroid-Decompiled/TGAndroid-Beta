package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class wf6 {
    public final Uri a;
    public final String b;

    public wf6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wf6)) {
            return false;
        }
        wf6 wf6Var = (wf6) obj;
        if (Objects.equals(this.a, wf6Var.a) && Objects.equals(this.b, wf6Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public wf6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
