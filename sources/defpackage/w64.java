package defpackage;
public final class w64 {
    public final String a;

    public w64(String str) {
        if (str != null) {
            this.a = str;
        } else {
            i3g.j("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w64)) {
            return false;
        }
        return this.a.equals(((w64) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return h50.k(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}
