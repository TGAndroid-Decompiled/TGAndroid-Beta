package defpackage;
public final class w34 {
    public final String a;

    public w34(String str) {
        if (str != null) {
            this.a = str;
        } else {
            m6d.h("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w34)) {
            return false;
        }
        return this.a.equals(((w34) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return b00.k(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}
