package defpackage;

import android.view.ViewGroup;
public final class xna extends lp {
    public final byte c;
    public final Object d;
    public final ViewGroup e;

    public xna(ViewGroup viewGroup, Object obj, byte b) {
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
                xoa xoaVar = (xoa) obj;
                yd9 adapter = xoaVar.n.getAdapter();
                bqa bqaVar = (bqa) viewGroup;
                vpa vpaVar = bqaVar.L;
                if (adapter == vpaVar) {
                    if (vpaVar.d(i) != 2) {
                        return 1;
                    }
                    return xoaVar.r.J;
                } else if (bqaVar.D1(adapter) == -1) {
                    return 1;
                } else {
                    ((ypa) adapter).getClass();
                    return 1;
                }
            case 1:
                dhc dhcVar = (dhc) obj;
                ahc ahcVar = ((fhc) viewGroup).g3;
                if (ahcVar == null) {
                    return dhcVar.J;
                }
                rfc G = ahcVar.G(i);
                if (G != null && (i2 = G.v) != -1) {
                    return i2;
                }
                return dhcVar.J;
            default:
                dhc dhcVar2 = (dhc) obj;
                ahc ahcVar2 = ((fhc) viewGroup).g3;
                if (ahcVar2 == null) {
                    return dhcVar2.J;
                }
                rfc G2 = ahcVar2.G(i);
                if (G2 != null && (i3 = G2.v) != -1) {
                    return i3;
                }
                return dhcVar2.J;
        }
    }
}
