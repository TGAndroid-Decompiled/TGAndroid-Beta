package defpackage;

import j$.util.Objects;
public final class xic extends jr5 {
    public final String b;
    public final String c;

    public xic(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && xic.class == obj.getClass()) {
                xic xicVar = (xic) obj;
                if (this.a.equals(xicVar.a) && Objects.equals(this.b, xicVar.b) && this.c.equals(xicVar.c)) {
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
        int i2 = ku2.i(527, 31, this.a);
        String str = this.b;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        return this.c.hashCode() + ((i2 + i) * 31);
    }

    @Override
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
