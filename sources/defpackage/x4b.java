package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class x4b {
    public final int a;
    public final long b;
    public final Uri c;
    public final op5 d;
    public final op5 e;

    public x4b(int i, long j, Uri uri, rb9 rb9Var, rb9 rb9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = op5.q(rb9Var);
        this.e = op5.q(rb9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x4b)) {
            return false;
        }
        x4b x4bVar = (x4b) obj;
        if (this.a == x4bVar.a && this.b == x4bVar.b && Objects.equals(this.c, x4bVar.c) && Objects.equals(this.d, x4bVar.d) && Objects.equals(this.e, x4bVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
