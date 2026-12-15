package defpackage;

import j$.util.Objects;
public final class xkc extends gs5 {
    public final String b;
    public final String c;

    public xkc(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && xkc.class == obj.getClass()) {
                xkc xkcVar = (xkc) obj;
                if (this.a.equals(xkcVar.a) && Objects.equals(this.b, xkcVar.b) && this.c.equals(xkcVar.c)) {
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
        int h = zu2.h(527, 31, this.a);
        String str = this.b;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        return this.c.hashCode() + ((h + i) * 31);
    }

    @Override
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
