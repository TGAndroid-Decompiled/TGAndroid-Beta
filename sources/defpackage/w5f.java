package defpackage;

import j$.util.Objects;
public final class w5f extends ks5 {
    public final String b;
    public final String c;

    public w5f(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && w5f.class == obj.getClass()) {
                w5f w5fVar = (w5f) obj;
                if (this.a.equals(w5fVar.a) && Objects.equals(this.b, w5fVar.b) && this.c.equals(w5fVar.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int k = du2.k(527, 31, this.a);
        String str = this.b;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        return this.c.hashCode() + ((k + i) * 31);
    }

    @Override
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
