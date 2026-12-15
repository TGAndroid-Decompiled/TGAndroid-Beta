package defpackage;

import java.util.ArrayList;
public final class x8a extends yp {
    public final byte c;
    public final maa d;

    public x8a(maa maaVar, byte b) {
        this.c = b;
        this.d = maaVar;
    }

    @Override
    public final int i(int i) {
        int i2;
        byte b = this.c;
        maa maaVar = this.d;
        switch (b) {
            case 0:
                if (maaVar.x0.indexOfKey(i) < 0 && maaVar.A0.indexOfKey(i) < 0 && i != maaVar.f && i != maaVar.E && i != maaVar.n && i != maaVar.h && i != maaVar.w && i != maaVar.a && i != maaVar.y) {
                    if ((i >= maaVar.F && i < maaVar.G) || maaVar.R) {
                        return 8;
                    }
                    return 5;
                }
                return maaVar.s0.J;
            default:
                v9a v9aVar = maaVar.r0;
                int d = v9aVar.d(i);
                if (d == 6) {
                    return maaVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                maa maaVar2 = v9aVar.s;
                if (maaVar2.a0 == 14) {
                    ArrayList arrayList = maaVar2.D1;
                    if (arrayList != null && i >= (i2 = v9aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    int i3 = v9aVar.c;
                    if (i > i3 && (i - i3) - 1 < maaVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
