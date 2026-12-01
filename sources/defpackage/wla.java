package defpackage;

import android.view.ViewGroup;
public final class wla extends xo {
    public final byte c;
    public final Object d;
    public final ViewGroup e;

    public wla(ViewGroup viewGroup, Object obj, byte b) {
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
                wma wmaVar = (wma) obj;
                yb9 adapter = wmaVar.n.getAdapter();
                coa coaVar = (coa) viewGroup;
                wna wnaVar = coaVar.L;
                if (adapter == wnaVar) {
                    if (wnaVar.d(i) != 2) {
                        return 1;
                    }
                    return wmaVar.r.J;
                } else if (coaVar.y1(adapter) == -1) {
                    return 1;
                } else {
                    ((zna) adapter).getClass();
                    return 1;
                }
            case 1:
                oec oecVar = (oec) obj;
                lec lecVar = ((qec) viewGroup).g3;
                if (lecVar == null) {
                    return oecVar.J;
                }
                cdc G = lecVar.G(i);
                if (G != null && (i2 = G.v) != -1) {
                    return i2;
                }
                return oecVar.J;
            default:
                oec oecVar2 = (oec) obj;
                lec lecVar2 = ((qec) viewGroup).g3;
                if (lecVar2 == null) {
                    return oecVar2.J;
                }
                cdc G2 = lecVar2.G(i);
                if (G2 != null && (i3 = G2.v) != -1) {
                    return i3;
                }
                return oecVar2.J;
        }
    }
}
