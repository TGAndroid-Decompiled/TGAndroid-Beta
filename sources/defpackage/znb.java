package defpackage;
public final class znb {
    public static final znb e = new znb(false, new wnb(Integer.MIN_VALUE, -2147483647), cob.U, 0.0f);
    public final boolean a;
    public final wnb b;
    public final onb c;
    public final float d;

    public znb(boolean z, wnb wnbVar, onb onbVar, float f) {
        this.a = z;
        this.b = wnbVar;
        this.c = onbVar;
        this.d = f;
    }

    public final onb a(boolean z) {
        onb onbVar = cob.U;
        onb onbVar2 = this.c;
        if (onbVar2 != onbVar) {
            return onbVar2;
        }
        if (this.d == 0.0f) {
            if (z) {
                return cob.V;
            }
            return cob.W;
        }
        return cob.a0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && znb.class == obj.getClass()) {
                znb znbVar = (znb) obj;
                if (this.c.equals(znbVar.c) && this.b.equals(znbVar.b)) {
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
