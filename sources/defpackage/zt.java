package defpackage;
public final class zt extends na {
    public final String c;
    public final byte d;

    public zt(int i, int i2, String str) {
        super(i, false);
        this.d = i2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && zt.class == obj.getClass()) {
                zt ztVar = (zt) obj;
                if (this.d == ztVar.d && this.c.equals(ztVar.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
