package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class xa3 extends kf9 {
    public static final int A3 = 0;
    public boolean i3;
    public int j3;
    public final tb6 k3;
    public final va3 l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public final float[] o3;
    public final int[] p3;
    public final ArrayList q3;
    public wa3[] r3;
    public wa3[] s3;
    public final boolean[] t3;
    public long u3;
    public long v3;
    public long w3;
    public boolean x3;
    public ua3 y3;
    public final ab3 z3;

    public xa3(ab3 ab3Var, Activity activity) {
        super(activity, null);
        c65 c65Var;
        this.z3 = ab3Var;
        this.i3 = false;
        this.j3 = 0;
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new float[7];
        this.p3 = new int[7];
        this.q3 = new ArrayList();
        this.t3 = new boolean[7];
        c65Var = ((e) ab3Var).glassEngine;
        c65Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        tb6 tb6Var = new tb6();
        this.k3 = tb6Var;
        setLayoutManager(tb6Var);
        va3 va3Var = new va3(this, (byte) 0);
        this.l3 = va3Var;
        setAdapter(va3Var);
        z1();
        setOnItemClickListener(new t(this, (byte) 20));
        qe3 qe3Var = new qe3();
        qe3Var.n(220L);
        qe3Var.o(h63.h);
        qe3Var.C = false;
        qe3Var.m = false;
        setItemAnimator(qe3Var);
        di0.i(this, ab3Var.h, ab3Var.n, nm.M(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long I1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.j3;
        ab3 ab3Var = this.z3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) ab3Var).currentAccount;
            return bab.c(i2).d(this.j3 - 1, i);
        }
        i3 = ((e) ab3Var).currentAccount;
        long d = bab.c(i3).d(0, i);
        i4 = ((e) ab3Var).currentAccount;
        i5 = ((e) ab3Var).currentAccount;
        return bab.c(i5).d(2, i) + bab.c(i4).d(1, i) + d;
    }

    public final long J1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.j3;
        ab3 ab3Var = this.z3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) ab3Var).currentAccount;
            return bab.c(i).h[this.j3 - 1];
        }
        i2 = ((e) ab3Var).currentAccount;
        long j = bab.c(i2).h[0];
        i3 = ((e) ab3Var).currentAccount;
        long j2 = bab.c(i3).h[1];
        i4 = ((e) ab3Var).currentAccount;
        long[] jArr = {j, j2, bab.c(i4).h[2]};
        long j3 = Long.MAX_VALUE;
        for (int i6 = 0; i6 < 3; i6++) {
            long j4 = jArr[i6];
            if (j3 > j4) {
                j3 = j4;
            }
        }
        return j3;
    }

    public final long K1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.j3;
        ab3 ab3Var = this.z3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) ab3Var).currentAccount;
            return bab.c(i2).e(this.j3 - 1, i);
        }
        i3 = ((e) ab3Var).currentAccount;
        long e = bab.c(i3).e(0, i);
        i4 = ((e) ab3Var).currentAccount;
        i5 = ((e) ab3Var).currentAccount;
        return bab.c(i5).e(2, i) + bab.c(i4).e(1, i) + e;
    }

    public final void L1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        this.u3 = I1(6) + K1(6);
        this.v3 = I1(6);
        this.w3 = K1(6);
        if (this.r3 == null) {
            this.r3 = new wa3[7];
        }
        if (this.s3 == null) {
            this.s3 = new wa3[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = ab3.y;
            int length = iArr.length;
            float[] fArr = this.o3;
            if (i14 < length) {
                int i15 = iArr[i14];
                long I1 = I1(i15) + K1(i15);
                wa3[] wa3VarArr = this.s3;
                wa3[] wa3VarArr2 = this.r3;
                long I12 = I1(iArr[i14]);
                long K1 = K1(iArr[i14]);
                int i16 = iArr[i14];
                int i17 = this.j3;
                ab3 ab3Var = this.z3;
                if (i17 != 1 && i17 != 2) {
                    i = 2;
                    if (i17 != 3) {
                        i11 = ((e) ab3Var).currentAccount;
                        int i18 = bab.c(i11).f[0][i16];
                        i12 = ((e) ab3Var).currentAccount;
                        int i19 = bab.c(i12).f[1][i16] + i18;
                        i13 = ((e) ab3Var).currentAccount;
                        i3 = bab.c(i13).f[2][i16] + i19;
                        i4 = iArr[i14];
                        i5 = this.j3;
                        if (i5 != 1 || i5 == i || i5 == 3) {
                            i6 = ((e) ab3Var).currentAccount;
                            i7 = bab.c(i6).e[this.j3 - 1][i4];
                        } else {
                            i8 = ((e) ab3Var).currentAccount;
                            int i20 = bab.c(i8).e[0][i4];
                            i9 = ((e) ab3Var).currentAccount;
                            int i21 = bab.c(i9).e[1][i4] + i20;
                            i10 = ((e) ab3Var).currentAccount;
                            i7 = bab.c(i10).e[2][i4] + i21;
                        }
                        ?? obj = new Object();
                        obj.d = i14;
                        obj.c = I1;
                        obj.b = true;
                        obj.e = I12;
                        obj.g = i3;
                        obj.f = K1;
                        obj.h = i7;
                        wa3VarArr2[i14] = obj;
                        wa3VarArr[i14] = obj;
                        fArr[i14] = ((float) I1) / ((float) this.u3);
                        i14++;
                    }
                } else {
                    i = 2;
                }
                i2 = ((e) ab3Var).currentAccount;
                i3 = bab.c(i2).f[this.j3 - 1][i16];
                i4 = iArr[i14];
                i5 = this.j3;
                if (i5 != 1) {
                }
                i6 = ((e) ab3Var).currentAccount;
                i7 = bab.c(i6).e[this.j3 - 1][i4];
                ?? obj2 = new Object();
                obj2.d = i14;
                obj2.c = I1;
                obj2.b = true;
                obj2.e = I12;
                obj2.g = i3;
                obj2.f = K1;
                obj2.h = i7;
                wa3VarArr2[i14] = obj2;
                wa3VarArr[i14] = obj2;
                fArr[i14] = ((float) I1) / ((float) this.u3);
                i14++;
            } else {
                Arrays.sort(this.r3, new a23((byte) 3));
                nm.f3(fArr, this.p3);
                Arrays.fill(this.t3, true);
                return;
            }
        }
    }

    public final void M1(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa3.M1(boolean):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }
}
