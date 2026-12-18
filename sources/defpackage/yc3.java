package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class yc3 extends bn9 {
    public static final int B3 = 0;
    public final bd3 A3;
    public boolean j3;
    public int k3;
    public final ug6 l3;
    public final wc3 m3;
    public final ArrayList n3;
    public final ArrayList o3;
    public final float[] p3;
    public final int[] q3;
    public final ArrayList r3;
    public xc3[] s3;
    public xc3[] t3;
    public final boolean[] u3;
    public long v3;
    public long w3;
    public long x3;
    public boolean y3;
    public vc3 z3;

    public yc3(bd3 bd3Var, Activity activity) {
        super(activity, null);
        b95 b95Var;
        this.A3 = bd3Var;
        this.j3 = false;
        this.k3 = 0;
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.p3 = new float[7];
        this.q3 = new int[7];
        this.r3 = new ArrayList();
        this.u3 = new boolean[7];
        b95Var = ((e) bd3Var).glassEngine;
        b95Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        ug6 ug6Var = new ug6();
        this.l3 = ug6Var;
        setLayoutManager(ug6Var);
        wc3 wc3Var = new wc3(this, (byte) 0);
        this.m3 = wc3Var;
        setAdapter(wc3Var);
        y1();
        setOnItemClickListener(new t(this, (byte) 19));
        pg3 pg3Var = new pg3();
        pg3Var.n(220L);
        pg3Var.o(i83.h);
        pg3Var.C = false;
        pg3Var.m = false;
        setItemAnimator(pg3Var);
        zh0.i(this, bd3Var.h, bd3Var.n, cm.M(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long G1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.k3;
        bd3 bd3Var = this.A3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) bd3Var).currentAccount;
            return rjb.c(i2).d(this.k3 - 1, i);
        }
        i3 = ((e) bd3Var).currentAccount;
        long d = rjb.c(i3).d(0, i);
        i4 = ((e) bd3Var).currentAccount;
        i5 = ((e) bd3Var).currentAccount;
        return rjb.c(i5).d(2, i) + rjb.c(i4).d(1, i) + d;
    }

    public final long H1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.k3;
        bd3 bd3Var = this.A3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) bd3Var).currentAccount;
            return rjb.c(i).h[this.k3 - 1];
        }
        i2 = ((e) bd3Var).currentAccount;
        long j = rjb.c(i2).h[0];
        i3 = ((e) bd3Var).currentAccount;
        long j2 = rjb.c(i3).h[1];
        i4 = ((e) bd3Var).currentAccount;
        long[] jArr = {j, j2, rjb.c(i4).h[2]};
        long j3 = Long.MAX_VALUE;
        for (int i6 = 0; i6 < 3; i6++) {
            long j4 = jArr[i6];
            if (j3 > j4) {
                j3 = j4;
            }
        }
        return j3;
    }

    public final long I1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.k3;
        bd3 bd3Var = this.A3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) bd3Var).currentAccount;
            return rjb.c(i2).e(this.k3 - 1, i);
        }
        i3 = ((e) bd3Var).currentAccount;
        long e = rjb.c(i3).e(0, i);
        i4 = ((e) bd3Var).currentAccount;
        i5 = ((e) bd3Var).currentAccount;
        return rjb.c(i5).e(2, i) + rjb.c(i4).e(1, i) + e;
    }

    public final void J1() {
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
        this.v3 = G1(6) + I1(6);
        this.w3 = G1(6);
        this.x3 = I1(6);
        if (this.s3 == null) {
            this.s3 = new xc3[7];
        }
        if (this.t3 == null) {
            this.t3 = new xc3[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = bd3.y;
            int length = iArr.length;
            float[] fArr = this.p3;
            if (i14 < length) {
                int i15 = iArr[i14];
                long G1 = G1(i15) + I1(i15);
                xc3[] xc3VarArr = this.t3;
                xc3[] xc3VarArr2 = this.s3;
                long G12 = G1(iArr[i14]);
                long I1 = I1(iArr[i14]);
                int i16 = iArr[i14];
                int i17 = this.k3;
                bd3 bd3Var = this.A3;
                if (i17 != 1 && i17 != 2) {
                    i = 2;
                    if (i17 != 3) {
                        i11 = ((e) bd3Var).currentAccount;
                        int i18 = rjb.c(i11).f[0][i16];
                        i12 = ((e) bd3Var).currentAccount;
                        int i19 = rjb.c(i12).f[1][i16] + i18;
                        i13 = ((e) bd3Var).currentAccount;
                        i3 = rjb.c(i13).f[2][i16] + i19;
                        i4 = iArr[i14];
                        i5 = this.k3;
                        if (i5 != 1 || i5 == i || i5 == 3) {
                            i6 = ((e) bd3Var).currentAccount;
                            i7 = rjb.c(i6).e[this.k3 - 1][i4];
                        } else {
                            i8 = ((e) bd3Var).currentAccount;
                            int i20 = rjb.c(i8).e[0][i4];
                            i9 = ((e) bd3Var).currentAccount;
                            int i21 = rjb.c(i9).e[1][i4] + i20;
                            i10 = ((e) bd3Var).currentAccount;
                            i7 = rjb.c(i10).e[2][i4] + i21;
                        }
                        ?? obj = new Object();
                        obj.d = i14;
                        obj.c = G1;
                        obj.b = true;
                        obj.e = G12;
                        obj.g = i3;
                        obj.f = I1;
                        obj.h = i7;
                        xc3VarArr2[i14] = obj;
                        xc3VarArr[i14] = obj;
                        fArr[i14] = ((float) G1) / ((float) this.v3);
                        i14++;
                    }
                } else {
                    i = 2;
                }
                i2 = ((e) bd3Var).currentAccount;
                i3 = rjb.c(i2).f[this.k3 - 1][i16];
                i4 = iArr[i14];
                i5 = this.k3;
                if (i5 != 1) {
                }
                i6 = ((e) bd3Var).currentAccount;
                i7 = rjb.c(i6).e[this.k3 - 1][i4];
                ?? obj2 = new Object();
                obj2.d = i14;
                obj2.c = G1;
                obj2.b = true;
                obj2.e = G12;
                obj2.g = i3;
                obj2.f = I1;
                obj2.h = i7;
                xc3VarArr2[i14] = obj2;
                xc3VarArr[i14] = obj2;
                fArr[i14] = ((float) G1) / ((float) this.v3);
                i14++;
            } else {
                Arrays.sort(this.s3, new a43((byte) 3));
                cm.d3(fArr, this.q3);
                Arrays.fill(this.u3, true);
                return;
            }
        }
    }

    public final void K1(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc3.K1(boolean):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }
}
