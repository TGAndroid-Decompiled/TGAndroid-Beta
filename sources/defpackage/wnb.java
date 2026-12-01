package defpackage;
public final class wnb {
    public static final wnb e = new wnb(false, new tnb(Integer.MIN_VALUE, -2147483647), znb.U, 0.0f);
    public final boolean a;
    public final tnb b;
    public final lnb c;
    public final float d;

    public wnb(boolean z, tnb tnbVar, lnb lnbVar, float f) {
        this.a = z;
        this.b = tnbVar;
        this.c = lnbVar;
        this.d = f;
    }

    public final lnb a(boolean z) {
        lnb lnbVar = znb.U;
        lnb lnbVar2 = this.c;
        if (lnbVar2 != lnbVar) {
            return lnbVar2;
        }
        if (this.d == 0.0f) {
            if (z) {
                return znb.V;
            }
            return znb.W;
        }
        return znb.a0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && wnb.class == obj.getClass()) {
                wnb wnbVar = (wnb) obj;
                if (this.c.equals(wnbVar.c) && this.b.equals(wnbVar.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
