package defpackage;

import android.view.ViewGroup;
public final class xoa extends xp {
    public final byte c;
    public final Object d;
    public final ViewGroup e;

    public xoa(ViewGroup viewGroup, Object obj, byte b) {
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
                ypa ypaVar = (ypa) obj;
                df9 adapter = ypaVar.n.getAdapter();
                era eraVar = (era) viewGroup;
                yqa yqaVar = eraVar.L;
                if (adapter == yqaVar) {
                    if (yqaVar.d(i) != 2) {
                        return 1;
                    }
                    return ypaVar.r.J;
                } else if (eraVar.D1(adapter) == -1) {
                    return 1;
                } else {
                    ((bra) adapter).getClass();
                    return 1;
                }
            case 1:
                uhc uhcVar = (uhc) obj;
                rhc rhcVar = ((whc) viewGroup).h3;
                if (rhcVar == null) {
                    return uhcVar.J;
                }
                ggc G = rhcVar.G(i);
                if (G != null && (i2 = G.v) != -1) {
                    return i2;
                }
                return uhcVar.J;
            default:
                uhc uhcVar2 = (uhc) obj;
                rhc rhcVar2 = ((whc) viewGroup).h3;
                if (rhcVar2 == null) {
                    return uhcVar2.J;
                }
                ggc G2 = rhcVar2.G(i);
                if (G2 != null && (i3 = G2.v) != -1) {
                    return i3;
                }
                return uhcVar2.J;
        }
    }
}
