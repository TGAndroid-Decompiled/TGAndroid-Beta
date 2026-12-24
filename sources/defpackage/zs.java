package defpackage;
public final class zs extends na {
    public final String c;
    public final byte d;

    public zs(int i, int i2, String str) {
        super(i, false);
        this.d = i2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && zs.class == obj.getClass()) {
                zs zsVar = (zs) obj;
                if (this.d == zsVar.d && this.c.equals(zsVar.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
