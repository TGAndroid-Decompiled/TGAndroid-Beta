package defpackage;
public final class z54 {
    public final String a;

    public z54(String str) {
        if (str != null) {
            this.a = str;
        } else {
            c9d.i("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z54)) {
            return false;
        }
        return this.a.equals(((z54) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return k10.k(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}
