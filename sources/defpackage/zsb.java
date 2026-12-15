package defpackage;
public final class zsb {
    public static final zsb e = new zsb(false, new wsb(Integer.MIN_VALUE, -2147483647), ctb.U, 0.0f);
    public final boolean a;
    public final wsb b;
    public final osb c;
    public final float d;

    public zsb(boolean z, wsb wsbVar, osb osbVar, float f) {
        this.a = z;
        this.b = wsbVar;
        this.c = osbVar;
        this.d = f;
    }

    public final osb a(boolean z) {
        osb osbVar = ctb.U;
        osb osbVar2 = this.c;
        if (osbVar2 != osbVar) {
            return osbVar2;
        }
        if (this.d == 0.0f) {
            if (z) {
                return ctb.V;
            }
            return ctb.W;
        }
        return ctb.a0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && zsb.class == obj.getClass()) {
                zsb zsbVar = (zsb) obj;
                if (this.c.equals(zsbVar.c) && this.b.equals(zsbVar.b)) {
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
