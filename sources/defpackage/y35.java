package defpackage;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
public final class y35 implements Runnable {
    public static final ThreadLocal e = new ThreadLocal();
    public static final j77 f = new j77((byte) 7);
    public ArrayList a;
    public long b;
    public long c;
    public ArrayList d;

    public static vo9 c(RecyclerView recyclerView, int i, long j) {
        int X = recyclerView.e.X();
        for (int i2 = 0; i2 < X; i2++) {
            vo9 X2 = RecyclerView.X(recyclerView.e.W(i2));
            if (X2.c == i && !X2.h()) {
                return null;
            }
        }
        cm2 cm2Var = recyclerView.b;
        try {
            recyclerView.m0();
            vo9 k = cm2Var.k(i, j);
            if (k != null) {
                if (k.g() && !k.h()) {
                    cm2Var.h(k.a);
                } else {
                    cm2Var.a(k, false);
                }
            }
            return k;
        } catch (Exception e2) {
            rk4.g(e2, true);
            cn.g3(new yo4(recyclerView, (byte) 22));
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
        rp rpVar = recyclerView.x0;
        rpVar.c = i;
        rpVar.d = i2;
    }

    public final void b(long j) {
        x35 x35Var;
        RecyclerView recyclerView;
        long j2;
        RecyclerView recyclerView2;
        x35 x35Var2;
        boolean z;
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i2);
            int windowVisibility = recyclerView3.getWindowVisibility();
            rp rpVar = recyclerView3.x0;
            if (windowVisibility == 0) {
                rpVar.c(recyclerView3, false);
                i += rpVar.e;
            }
        }
        arrayList.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                rp rpVar2 = recyclerView4.x0;
                int abs = Math.abs(rpVar2.d) + Math.abs(rpVar2.c);
                for (int i5 = 0; i5 < (rpVar2.e << 1); i5 += 2) {
                    if (i3 >= arrayList.size()) {
                        Object obj = new Object();
                        arrayList.add(obj);
                        x35Var2 = obj;
                    } else {
                        x35Var2 = (x35) arrayList.get(i3);
                    }
                    int[] iArr = rpVar2.b;
                    int i6 = iArr[i5 + 1];
                    if (i6 <= abs) {
                        z = true;
                    } else {
                        z = false;
                    }
                    x35Var2.a = z;
                    x35Var2.b = abs;
                    x35Var2.c = i6;
                    x35Var2.d = recyclerView4;
                    x35Var2.e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList, f);
        for (int i7 = 0; i7 < arrayList.size() && (recyclerView = (x35Var = (x35) arrayList.get(i7)).d) != null; i7++) {
            if (x35Var.a) {
                j2 = Long.MAX_VALUE;
            } else {
                j2 = j;
            }
            vo9 c = c(recyclerView, x35Var.e, j2);
            if (c != null && c.b != null && c.g() && !c.h() && (recyclerView2 = (RecyclerView) c.b.get()) != null) {
                if (recyclerView2.U && recyclerView2.e.X() != 0) {
                    recyclerView2.u0();
                }
                rp rpVar3 = recyclerView2.x0;
                rpVar3.c(recyclerView2, true);
                if (rpVar3.e != 0) {
                    try {
                        int i8 = alc.a;
                        Trace.beginSection("RV Nested Prefetch");
                        so9 so9Var = recyclerView2.y0;
                        zn9 zn9Var = recyclerView2.x;
                        so9Var.d = (byte) 1;
                        so9Var.e = zn9Var.b();
                        so9Var.g = false;
                        so9Var.h = false;
                        so9Var.i = false;
                        for (int i9 = 0; i9 < (rpVar3.e << 1); i9 += 2) {
                            c(recyclerView2, rpVar3.b[i9], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i10 = alc.a;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    continue;
                }
            }
            x35Var.a = false;
            x35Var.b = 0;
            x35Var.c = 0;
            x35Var.d = null;
            x35Var.e = 0;
        }
    }

    @Override
    public final void run() {
        ArrayList arrayList = this.a;
        try {
            int i = alc.a;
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
            int i3 = alc.a;
            Trace.endSection();
            throw th;
        }
    }
}
