package defpackage;
public final class xb0 {
    public final String a;
    public final String b;

    public xb0(String str, String str2) {
        this.a = str;
        if (str2 != null) {
            this.b = str2;
        } else {
            scg.i("Null version");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof xb0) {
                xb0 xb0Var = (xb0) obj;
                if (this.a.equals(xb0Var.a) && this.b.equals(xb0Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibraryVersion{libraryName=");
        sb.append(this.a);
        sb.append(", version=");
        return c50.k(sb, this.b, "}");
    }
}
