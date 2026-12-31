package defpackage;
public final class y44 {
    public final String a;

    public y44(String str) {
        if (str != null) {
            this.a = str;
        } else {
            scg.i("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y44)) {
            return false;
        }
        return this.a.equals(((y44) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return c50.k(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}
