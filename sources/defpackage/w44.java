package defpackage;
public final class w44 {
    public final String a;

    public w44(String str) {
        if (str != null) {
            this.a = str;
        } else {
            s5d.j("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w44)) {
            return false;
        }
        return this.a.equals(((w44) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return m00.k(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}
