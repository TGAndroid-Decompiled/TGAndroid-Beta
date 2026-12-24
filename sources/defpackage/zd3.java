package defpackage;

import android.content.Context;
public final class zd3 extends c91 {
    public final ae3 i0;

    public zd3(ae3 ae3Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.i0 = ae3Var;
    }

    @Override
    public final int b() {
        return 216;
    }

    @Override
    public final void c(int i, boolean z) {
        int i2;
        ce3 ce3Var = (ce3) this.i0.e;
        if (!z) {
            ce3Var.u1();
        } else if (i >= 0 && i < ce3Var.r3.length) {
            int i3 = 0;
            while (true) {
                be3[] be3VarArr = ce3Var.r3;
                i2 = -1;
                if (i3 < be3VarArr.length) {
                    if (be3VarArr[i3].d == i) {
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
                if (i4 < ce3Var.n3.size()) {
                    xd3 xd3Var = (xd3) ce3Var.n3.get(i4);
                    if (xd3Var != null && xd3Var.a == 2 && xd3Var.h == i3) {
                        i2 = i4;
                        break;
                    }
                    i4++;
                } else {
                    break;
                }
            }
            if (i2 >= 0) {
                ce3Var.l1(new vf(i2, (byte) 3), 0, true);
            } else {
                ce3Var.u1();
            }
        }
    }

    @Override
    public final int d() {
        return 10;
    }
}
