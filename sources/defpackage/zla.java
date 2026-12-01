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
                bc9 adapter = zmaVar.n.getAdapter();
                eoa eoaVar = (eoa) viewGroup;
                yna ynaVar = eoaVar.L;
                if (adapter == ynaVar) {
                    if (ynaVar.d(i) != 2) {
                        return 1;
                    }
                    return zmaVar.r.J;
                } else if (eoaVar.y1(adapter) == -1) {
                    return 1;
                } else {
                    ((boa) adapter).getClass();
                    return 1;
                }
            case 1:
                rec recVar = (rec) obj;
                oec oecVar = ((tec) viewGroup).g3;
                if (oecVar == null) {
                    return recVar.J;
                }
                fdc G = oecVar.G(i);
                if (G != null && (i2 = G.v) != -1) {
                    return i2;
                }
                return recVar.J;
            default:
                rec recVar2 = (rec) obj;
                oec oecVar2 = ((tec) viewGroup).g3;
                if (oecVar2 == null) {
                    return recVar2.J;
                }
                fdc G2 = oecVar2.G(i);
                if (G2 != null && (i3 = G2.v) != -1) {
                    return i3;
                }
                return recVar2.J;
        }
    }
}
