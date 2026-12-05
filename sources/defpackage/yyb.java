package defpackage;
public final class yyb implements jk7 {
    public final long a;

    public yyb(long j) {
        this.a = j;
    }

    @Override
    public final mr4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yyb.class == obj.getClass() && this.a == ((yyb) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return h1f.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override
    public final void b(tx6 tx6Var) {
    }
}
