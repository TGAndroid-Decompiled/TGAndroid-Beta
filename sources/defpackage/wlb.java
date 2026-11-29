package defpackage;
public final class wlb {
    public static final wlb e = new wlb(false, new tlb(Integer.MIN_VALUE, -2147483647), zlb.U, 0.0f);
    public final boolean a;
    public final tlb b;
    public final llb c;
    public final float d;

    public wlb(boolean z, tlb tlbVar, llb llbVar, float f) {
        this.a = z;
        this.b = tlbVar;
        this.c = llbVar;
        this.d = f;
    }

    public final llb a(boolean z) {
        llb llbVar = zlb.U;
        llb llbVar2 = this.c;
        if (llbVar2 != llbVar) {
            return llbVar2;
        }
        if (this.d == 0.0f) {
            if (z) {
                return zlb.V;
            }
            return zlb.W;
        }
        return zlb.a0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && wlb.class == obj.getClass()) {
                wlb wlbVar = (wlb) obj;
                if (this.c.equals(wlbVar.c) && this.b.equals(wlbVar.b)) {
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
