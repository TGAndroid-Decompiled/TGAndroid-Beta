package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class zkb {
    public final int a;
    public final long b;
    public final Uri c;
    public final x06 d;
    public final x06 e;

    public zkb(int i, long j, Uri uri, zp9 zp9Var, zp9 zp9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = x06.q(zp9Var);
        this.e = x06.q(zp9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zkb)) {
            return false;
        }
        zkb zkbVar = (zkb) obj;
        if (this.a == zkbVar.a && this.b == zkbVar.b && Objects.equals(this.c, zkbVar.c) && Objects.equals(this.d, zkbVar.d) && Objects.equals(this.e, zkbVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
