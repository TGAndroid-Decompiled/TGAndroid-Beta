package defpackage;
public final class ys extends ma {
    public final String c;
    public final byte d;

    public ys(int i, int i2, String str) {
        super(i, false);
        this.d = i2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ys.class == obj.getClass()) {
                ys ysVar = (ys) obj;
                if (this.d == ysVar.d && this.c.equals(ysVar.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
