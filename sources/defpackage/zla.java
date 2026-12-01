package defpackage;

import android.view.ViewGroup;
public final class zla extends xo {
    public final byte c;
    public final Object d;
    public final ViewGroup e;

    public zla(ViewGroup viewGroup, Object obj, byte b) {
        this.c = b;
        this.e = viewGroup;
        this.d = obj;
    }

    @Override
    public final int i(int i) {
        int i2;
        int i3;
        byte b = this.c;
        ViewGroup viewGroup = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                zma zmaVar = (zma) obj;
                cc9 adapter = zmaVar.n.getAdapter();
                foa foaVar = (foa) viewGroup;
                zna znaVar = foaVar.L;
                if (adapter == znaVar) {
                    if (znaVar.d(i) != 2) {
                        return 1;
                    }
                    return zmaVar.r.J;
                } else if (foaVar.y1(adapter) == -1) {
                    return 1;
                } else {
                    ((coa) adapter).getClass();
                    return 1;
                }
            case 1:
                tec tecVar = (tec) obj;
                qec qecVar = ((vec) viewGroup).g3;
                if (qecVar == null) {
                    return tecVar.J;
                }
                hdc G = qecVar.G(i);
                if (G != null && (i2 = G.v) != -1) {
                    return i2;
                }
                return tecVar.J;
            default:
                tec tecVar2 = (tec) obj;
                qec qecVar2 = ((vec) viewGroup).g3;
                if (qecVar2 == null) {
                    return tecVar2.J;
                }
                hdc G2 = qecVar2.G(i);
                if (G2 != null && (i3 = G2.v) != -1) {
                    return i3;
                }
                return tecVar2.J;
        }
    }
}
