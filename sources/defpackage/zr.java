package defpackage;
public final class zr extends ja {
    public final String c;
    public final byte d;

    public zr(int i, int i2, String str) {
        super(i, false);
        this.d = i2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && zr.class == obj.getClass()) {
                zr zrVar = (zr) obj;
                if (this.d == zrVar.d && this.c.equals(zrVar.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
