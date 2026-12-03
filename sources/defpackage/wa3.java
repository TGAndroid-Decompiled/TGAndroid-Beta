package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class wa3 extends lc9 {
    public static final int x3 = 0;
    public boolean f3;
    public int g3;
    public final u86 h3;
    public final ua3 i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final float[] l3;
    public final int[] m3;
    public final ArrayList n3;
    public va3[] o3;
    public va3[] p3;
    public final boolean[] q3;
    public long r3;
    public long s3;
    public long t3;
    public boolean u3;
    public ta3 v3;
    public final za3 w3;

    public wa3(za3 za3Var, Activity activity) {
        super(activity, null);
        d25 d25Var;
        this.w3 = za3Var;
        this.f3 = false;
        this.g3 = 0;
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new float[7];
        this.m3 = new int[7];
        this.n3 = new ArrayList();
        this.q3 = new boolean[7];
        d25Var = ((e) za3Var).glassEngine;
        d25Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        u86 u86Var = new u86();
        this.h3 = u86Var;
        setLayoutManager(u86Var);
        ua3 ua3Var = new ua3(this, (byte) 0);
        this.i3 = ua3Var;
        setAdapter(ua3Var);
        y1();
        setOnItemClickListener(new u(this, (byte) 19));
        yd3 yd3Var = new yd3();
        yd3Var.n(220L);
        yd3Var.o(j63.h);
        yd3Var.C = false;
        yd3Var.m = false;
        setItemAnimator(yd3Var);
        ch0.i(this, za3Var.h, za3Var.n, ol.M(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long G1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.g3;
        za3 za3Var = this.w3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) za3Var).currentAccount;
            return s7b.c(i2).d(this.g3 - 1, i);
        }
        i3 = ((e) za3Var).currentAccount;
        long d = s7b.c(i3).d(0, i);
        i4 = ((e) za3Var).currentAccount;
        i5 = ((e) za3Var).currentAccount;
        return s7b.c(i5).d(2, i) + s7b.c(i4).d(1, i) + d;
    }

    public final long H1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.g3;
        za3 za3Var = this.w3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) za3Var).currentAccount;
            return s7b.c(i).h[this.g3 - 1];
        }
        i2 = ((e) za3Var).currentAccount;
        long j = s7b.c(i2).h[0];
        i3 = ((e) za3Var).currentAccount;
        long j2 = s7b.c(i3).h[1];
        i4 = ((e) za3Var).currentAccount;
        long[] jArr = {j, j2, s7b.c(i4).h[2]};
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
        int i6 = this.g3;
        za3 za3Var = this.w3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) za3Var).currentAccount;
            return s7b.c(i2).e(this.g3 - 1, i);
        }
        i3 = ((e) za3Var).currentAccount;
        long e = s7b.c(i3).e(0, i);
        i4 = ((e) za3Var).currentAccount;
        i5 = ((e) za3Var).currentAccount;
        return s7b.c(i5).e(2, i) + s7b.c(i4).e(1, i) + e;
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
        this.r3 = G1(6) + I1(6);
        this.s3 = G1(6);
        this.t3 = I1(6);
        if (this.o3 == null) {
            this.o3 = new va3[7];
        }
        if (this.p3 == null) {
            this.p3 = new va3[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = za3.y;
            int length = iArr.length;
            float[] fArr = this.l3;
            if (i14 < length) {
                int i15 = iArr[i14];
                long G1 = G1(i15) + I1(i15);
                va3[] va3VarArr = this.p3;
                va3[] va3VarArr2 = this.o3;
                long G12 = G1(iArr[i14]);
                long I1 = I1(iArr[i14]);
                int i16 = iArr[i14];
                int i17 = this.g3;
                za3 za3Var = this.w3;
                if (i17 != 1 && i17 != 2) {
                    i = 2;
                    if (i17 != 3) {
                        i11 = ((e) za3Var).currentAccount;
                        int i18 = s7b.c(i11).f[0][i16];
                        i12 = ((e) za3Var).currentAccount;
                        int i19 = s7b.c(i12).f[1][i16] + i18;
                        i13 = ((e) za3Var).currentAccount;
                        i3 = s7b.c(i13).f[2][i16] + i19;
                        i4 = iArr[i14];
                        i5 = this.g3;
                        if (i5 != 1 || i5 == i || i5 == 3) {
                            i6 = ((e) za3Var).currentAccount;
                            i7 = s7b.c(i6).e[this.g3 - 1][i4];
                        } else {
                            i8 = ((e) za3Var).currentAccount;
                            int i20 = s7b.c(i8).e[0][i4];
                            i9 = ((e) za3Var).currentAccount;
                            int i21 = s7b.c(i9).e[1][i4] + i20;
                            i10 = ((e) za3Var).currentAccount;
                            i7 = s7b.c(i10).e[2][i4] + i21;
                        }
                        ?? obj = new Object();
                        obj.d = i14;
                        obj.c = G1;
                        obj.b = true;
                        obj.e = G12;
                        obj.g = i3;
                        obj.f = I1;
                        obj.h = i7;
                        va3VarArr2[i14] = obj;
                        va3VarArr[i14] = obj;
                        fArr[i14] = ((float) G1) / ((float) this.r3);
                        i14++;
                    }
                } else {
                    i = 2;
                }
                i2 = ((e) za3Var).currentAccount;
                i3 = s7b.c(i2).f[this.g3 - 1][i16];
                i4 = iArr[i14];
                i5 = this.g3;
                if (i5 != 1) {
                }
                i6 = ((e) za3Var).currentAccount;
                i7 = s7b.c(i6).e[this.g3 - 1][i4];
                ?? obj2 = new Object();
                obj2.d = i14;
                obj2.c = G1;
                obj2.b = true;
                obj2.e = G12;
                obj2.g = i3;
                obj2.f = I1;
                obj2.h = i7;
                va3VarArr2[i14] = obj2;
                va3VarArr[i14] = obj2;
                fArr[i14] = ((float) G1) / ((float) this.r3);
                i14++;
            } else {
                Arrays.sort(this.o3, new b23((byte) 3));
                ol.b3(fArr, this.m3);
                Arrays.fill(this.q3, true);
                return;
            }
        }
    }

    public final void K1(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa3.K1(boolean):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }
}
