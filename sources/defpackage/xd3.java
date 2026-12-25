package defpackage;

import android.content.Context;
public final class xd3 extends a91 {
    public final yd3 i0;

    public xd3(yd3 yd3Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.i0 = yd3Var;
    }

    @Override
    public final int b() {
        return 216;
    }

    @Override
    public final void c(int i, boolean z) {
        int i2;
        ae3 ae3Var = (ae3) this.i0.e;
        if (!z) {
            ae3Var.u1();
        } else if (i >= 0 && i < ae3Var.r3.length) {
            int i3 = 0;
            while (true) {
                zd3[] zd3VarArr = ae3Var.r3;
                i2 = -1;
                if (i3 < zd3VarArr.length) {
                    if (zd3VarArr[i3].d == i) {
                        break;
                    }
                    i3++;
                } else {
                    i3 = -1;
                    break;
                }
            }
            int i4 = 0;
            while (true) {
                if (i4 < ae3Var.n3.size()) {
                    vd3 vd3Var = (vd3) ae3Var.n3.get(i4);
                    if (vd3Var != null && vd3Var.a == 2 && vd3Var.h == i3) {
                        i2 = i4;
                        break;
                    }
                    i4++;
                } else {
                    break;
                }
            }
            if (i2 >= 0) {
                ae3Var.l1(new vf(i2, (byte) 3), 0, true);
            } else {
                ae3Var.u1();
            }
        }
    }

    @Override
    public final int d() {
        return 10;
    }
}
