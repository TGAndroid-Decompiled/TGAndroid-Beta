package defpackage;
public final class z34 {
    public final String a;

    public z34(String str) {
        if (str != null) {
            this.a = str;
        } else {
            p4d.j("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z34)) {
            return false;
        }
        return this.a.equals(((z34) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return b00.k(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}
