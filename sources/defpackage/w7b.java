package defpackage;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
public final class w7b extends wm1 {
    public long[] l;
    public long[][] m;
    public int n;

    public w7b(wm1 wm1Var, long j) {
        this.d = new ArrayList();
        this.e = 0L;
        this.f = Long.MAX_VALUE;
        this.g = 0.0f;
        this.h = 0.0f;
        this.i = 0;
        this.j = 0;
        int binarySearch = Arrays.binarySearch(wm1Var.a, j);
        int i = binarySearch - 4;
        int i2 = binarySearch + 4;
        if (i < 0) {
            i2 += -i;
            i = 0;
        }
        long[] jArr = wm1Var.a;
        if (i2 > jArr.length - 1) {
            i -= i2 - jArr.length;
            i2 = jArr.length - 1;
        }
        i = i < 0 ? 0 : i;
        int i3 = (i2 - i) + 1;
        this.a = new long[i3];
        this.b = new float[i3];
        this.d = new ArrayList();
        for (int i4 = 0; i4 < wm1Var.d.size(); i4++) {
            vm1 vm1Var = new vm1();
            vm1Var.a = new long[i3];
            vm1Var.c = ((vm1) wm1Var.d.get(i4)).c;
            vm1Var.d = ((vm1) wm1Var.d.get(i4)).d;
            vm1Var.g = ((vm1) wm1Var.d.get(i4)).g;
            vm1Var.h = ((vm1) wm1Var.d.get(i4)).h;
            vm1Var.i = ((vm1) wm1Var.d.get(i4)).i;
            this.d.add(vm1Var);
        }
        int i5 = 0;
        while (i <= i2) {
            this.a[i5] = wm1Var.a[i];
            for (int i6 = 0; i6 < this.d.size(); i6++) {
                ((vm1) this.d.get(i6)).a[i5] = ((vm1) wm1Var.d.get(i6)).a[i];
            }
            i5++;
            i++;
        }
        this.k = 86400000L;
        e();
    }

    @Override
    public final void e() {
        super.e();
        this.n = 0;
        int length = this.b.length;
        int size = this.d.size();
        int f = le9.f(length, 140.0f, 1);
        int i = length / f;
        this.m = (long[][]) Array.newInstance(Long.TYPE, size, i);
        long[] jArr = new long[size];
        for (int i2 = 0; i2 < length; i2++) {
            for (int i3 = 0; i3 < size; i3++) {
                long j = ((vm1) this.d.get(i3)).a[i2];
                if (j > jArr[i3]) {
                    jArr[i3] = j;
                }
            }
            if (i2 % f == 0) {
                for (int i4 = 0; i4 < size; i4++) {
                    this.m[i4][this.n] = jArr[i4];
                    jArr[i4] = 0;
                }
                int i5 = this.n + 1;
                this.n = i5;
                if (i5 >= i) {
                    return;
                }
            }
        }
    }
}
