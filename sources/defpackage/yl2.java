package defpackage;
public final class yl2 {
    public final String a;
    public final String b;

    public yl2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yl2) {
            yl2 yl2Var = (yl2) obj;
            if (this.a.equals(yl2Var.a) && this.b.equals(yl2Var.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
