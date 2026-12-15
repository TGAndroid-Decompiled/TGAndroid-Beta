package defpackage;

import j$.util.Objects;
public final class zkc extends hs5 {
    public final String b;
    public final String c;

    public zkc(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && zkc.class == obj.getClass()) {
                zkc zkcVar = (zkc) obj;
                if (this.a.equals(zkcVar.a) && Objects.equals(this.b, zkcVar.b) && this.c.equals(zkcVar.c)) {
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
