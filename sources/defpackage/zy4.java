package defpackage;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
public final class zy4 implements Runnable {
    public static final ThreadLocal e = new ThreadLocal();
    public static final y17 f = new y17((byte) 7);
    public ArrayList a;
    public long b;
    public long c;
    public ArrayList d;

    public static cj9 c(RecyclerView recyclerView, int i, long j) {
        int V = recyclerView.e.V();
        for (int i2 = 0; i2 < V; i2++) {
            cj9 X = RecyclerView.X(recyclerView.e.U(i2));
            if (X.c == i && !X.h()) {
                return null;
            }
        }
        yj2 yj2Var = recyclerView.b;
        try {
            recyclerView.m0();
            cj9 k = yj2Var.k(i, j);
            if (k != null) {
                if (k.g() && !k.h()) {
                    yj2Var.h(k.a);
                } else {
                    yj2Var.a(k, false);
                }
            }
            return k;
        } catch (Exception e2) {
            zf4.g(e2, true);
            bm.g3(new mn4(recyclerView, (byte) 15));
            return null;
        } finally {
            recyclerView.n0(false);
        }
    }

    public final void a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.H && this.b == 0) {
            this.b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        qo qoVar = recyclerView.u0;
        qoVar.c = i;
        qoVar.d = i2;
    }

    public final void b(long j) {
        yy4 yy4Var;
        RecyclerView recyclerView;
        long j2;
        RecyclerView recyclerView2;
        yy4 yy4Var2;
        boolean z;
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i2);
            int windowVisibility = recyclerView3.getWindowVisibility();
            qo qoVar = recyclerView3.u0;
            if (windowVisibility == 0) {
                qoVar.c(recyclerView3, false);
                i += qoVar.e;
            }
        }
        arrayList.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                qo qoVar2 = recyclerView4.u0;
                int abs = Math.abs(qoVar2.d) + Math.abs(qoVar2.c);
                for (int i5 = 0; i5 < (qoVar2.e << 1); i5 += 2) {
                    if (i3 >= arrayList.size()) {
                        Object obj = new Object();
                        arrayList.add(obj);
                        yy4Var2 = obj;
                    } else {
                        yy4Var2 = (yy4) arrayList.get(i3);
                    }
                    int[] iArr = qoVar2.b;
                    int i6 = iArr[i5 + 1];
                    if (i6 <= abs) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yy4Var2.a = z;
                    yy4Var2.b = abs;
                    yy4Var2.c = i6;
                    yy4Var2.d = recyclerView4;
                    yy4Var2.e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList, f);
        for (int i7 = 0; i7 < arrayList.size() && (recyclerView = (yy4Var = (yy4) arrayList.get(i7)).d) != null; i7++) {
            if (yy4Var.a) {
                j2 = Long.MAX_VALUE;
            } else {
                j2 = j;
            }
            cj9 c = c(recyclerView, yy4Var.e, j2);
            if (c != null && c.b != null && c.g() && !c.h() && (recyclerView2 = (RecyclerView) c.b.get()) != null) {
                if (recyclerView2.R && recyclerView2.e.V() != 0) {
                    recyclerView2.u0();
                }
                qo qoVar3 = recyclerView2.u0;
                qoVar3.c(recyclerView2, true);
                if (qoVar3.e != 0) {
                    try {
                        int i8 = mec.a;
                        Trace.beginSection("RV Nested Prefetch");
                        zi9 zi9Var = recyclerView2.v0;
                        gi9 gi9Var = recyclerView2.x;
                        zi9Var.d = (byte) 1;
                        zi9Var.e = gi9Var.b();
                        zi9Var.g = false;
                        zi9Var.h = false;
                        zi9Var.i = false;
                        for (int i9 = 0; i9 < (qoVar3.e << 1); i9 += 2) {
                            c(recyclerView2, qoVar3.b[i9], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i10 = mec.a;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    continue;
                }
            }
            yy4Var.a = false;
            yy4Var.b = 0;
            yy4Var.c = 0;
            yy4Var.d = null;
            yy4Var.e = 0;
        }
    }

    @Override
    public final void run() {
        ArrayList arrayList = this.a;
        try {
            int i = mec.a;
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
            int i3 = mec.a;
            Trace.endSection();
            throw th;
        }
    }
}
