package defpackage;

import java.util.ArrayList;
public final class y8a extends yp {
    public final byte c;
    public final naa d;

    public y8a(naa naaVar, byte b) {
        this.c = b;
        this.d = naaVar;
    }

    @Override
    public final int i(int i) {
        int i2;
        byte b = this.c;
        naa naaVar = this.d;
        switch (b) {
            case 0:
                if (naaVar.x0.indexOfKey(i) < 0 && naaVar.A0.indexOfKey(i) < 0 && i != naaVar.f && i != naaVar.E && i != naaVar.n && i != naaVar.h && i != naaVar.w && i != naaVar.a && i != naaVar.y) {
                    if ((i >= naaVar.F && i < naaVar.G) || naaVar.R) {
                        return 8;
                    }
                    return 5;
                }
                return naaVar.s0.J;
            default:
                w9a w9aVar = naaVar.r0;
                int d = w9aVar.d(i);
                if (d == 6) {
                    return naaVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                naa naaVar2 = w9aVar.s;
                if (naaVar2.a0 == 14) {
                    ArrayList arrayList = naaVar2.D1;
                    if (arrayList != null && i >= (i2 = w9aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    int i3 = w9aVar.c;
                    if (i > i3 && (i - i3) - 1 < naaVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
