package defpackage;
public final class xu8 {
    public final String a;
    public final String b;
    public final int c;

    public xu8(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xu8) {
            xu8 xu8Var = (xu8) obj;
            if (this.a.equals(xu8Var.a) && this.b.equals(xu8Var.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.c;
    }
}
