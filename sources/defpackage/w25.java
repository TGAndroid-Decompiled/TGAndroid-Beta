package defpackage;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
public final class w25 implements Runnable {
    public static final ThreadLocal e = new ThreadLocal();
    public static final n67 f = new n67((byte) 7);
    public ArrayList a;
    public long b;
    public long c;
    public ArrayList d;

    public static co9 c(RecyclerView recyclerView, int i, long j) {
        int X = recyclerView.e.X();
        for (int i2 = 0; i2 < X; i2++) {
            co9 X2 = RecyclerView.X(recyclerView.e.W(i2));
            if (X2.c == i && !X2.h()) {
                return null;
            }
        }
        bl2 bl2Var = recyclerView.b;
        try {
            recyclerView.m0();
            co9 k = bl2Var.k(i, j);
            if (k != null) {
                if (k.g() && !k.h()) {
                    bl2Var.h(k.a);
                } else {
                    bl2Var.a(k, false);
                }
            }
            return k;
        } catch (Exception e2) {
            pj4.g(e2, true);
            cm.f3(new cp4(recyclerView, (byte) 16));
            return null;
        } finally {
            recyclerView.n0(false);
        }
    }

    public final void a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.K && this.b == 0) {
            this.b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        ro roVar = recyclerView.x0;
        roVar.c = i;
        roVar.d = i2;
    }

    public final void b(long j) {
        v25 v25Var;
        RecyclerView recyclerView;
        long j2;
        RecyclerView recyclerView2;
        v25 v25Var2;
        boolean z;
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i2);
            int windowVisibility = recyclerView3.getWindowVisibility();
            ro roVar = recyclerView3.x0;
            if (windowVisibility == 0) {
                roVar.c(recyclerView3, false);
                i += roVar.e;
            }
        }
        arrayList.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                ro roVar2 = recyclerView4.x0;
                int abs = Math.abs(roVar2.d) + Math.abs(roVar2.c);
                for (int i5 = 0; i5 < (roVar2.e << 1); i5 += 2) {
                    if (i3 >= arrayList.size()) {
                        Object obj = new Object();
                        arrayList.add(obj);
                        v25Var2 = obj;
                    } else {
                        v25Var2 = (v25) arrayList.get(i3);
                    }
                    int[] iArr = roVar2.b;
                    int i6 = iArr[i5 + 1];
                    if (i6 <= abs) {
                        z = true;
                    } else {
                        z = false;
                    }
                    v25Var2.a = z;
                    v25Var2.b = abs;
                    v25Var2.c = i6;
                    v25Var2.d = recyclerView4;
                    v25Var2.e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList, f);
        for (int i7 = 0; i7 < arrayList.size() && (recyclerView = (v25Var = (v25) arrayList.get(i7)).d) != null; i7++) {
            if (v25Var.a) {
                j2 = Long.MAX_VALUE;
            } else {
                j2 = j;
            }
            co9 c = c(recyclerView, v25Var.e, j2);
            if (c != null && c.b != null && c.g() && !c.h() && (recyclerView2 = (RecyclerView) c.b.get()) != null) {
                if (recyclerView2.U && recyclerView2.e.X() != 0) {
                    recyclerView2.u0();
                }
                ro roVar3 = recyclerView2.x0;
                roVar3.c(recyclerView2, true);
                if (roVar3.e != 0) {
                    try {
                        int i8 = gkc.a;
                        Trace.beginSection("RV Nested Prefetch");
                        zn9 zn9Var = recyclerView2.y0;
                        gn9 gn9Var = recyclerView2.x;
                        zn9Var.d = (byte) 1;
                        zn9Var.e = gn9Var.b();
                        zn9Var.g = false;
                        zn9Var.h = false;
                        zn9Var.i = false;
                        for (int i9 = 0; i9 < (roVar3.e << 1); i9 += 2) {
                            c(recyclerView2, roVar3.b[i9], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i10 = gkc.a;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    continue;
                }
            }
            v25Var.a = false;
            v25Var.b = 0;
            v25Var.c = 0;
            v25Var.d = null;
            v25Var.e = 0;
        }
    }

    @Override
    public final void run() {
        ArrayList arrayList = this.a;
        try {
            int i = gkc.a;
            Trace.beginSection("RV Prefetch");
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long j = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i2);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j = Math.max(recyclerView.getDrawingTime(), j);
                    }
                }
                if (j != 0) {
                    b(TimeUnit.MILLISECONDS.toNanos(j) + this.c);
                }
            }
            this.b = 0L;
            Trace.endSection();
        } catch (Throwable th) {
            this.b = 0L;
            int i3 = gkc.a;
            Trace.endSection();
            throw th;
        }
    }
}
