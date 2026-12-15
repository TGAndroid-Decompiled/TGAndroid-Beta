package defpackage;
public final class xx5 extends es5 {
    public final String b;
    public final String c;
    public final String d;

    public xx5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && xx5.class == obj.getClass()) {
                xx5 xx5Var = (xx5) obj;
                if (this.c.equals(xx5Var.c) && this.b.equals(xx5Var.b) && this.d.equals(xx5Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.d.hashCode() + zu2.h(zu2.h(527, 31, this.b), 31, this.c);
    }

    @Override
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
