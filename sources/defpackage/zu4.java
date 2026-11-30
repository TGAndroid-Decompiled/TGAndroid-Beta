package defpackage;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
public final class zu4 implements Runnable {
    public static final ThreadLocal e = new ThreadLocal();
    public static final rv6 f = new rv6((byte) 7);
    public ArrayList a;
    public long b;
    public long c;
    public ArrayList d;

    public static na9 c(RecyclerView recyclerView, int i, long j) {
        int T = recyclerView.e.T();
        for (int i2 = 0; i2 < T; i2++) {
            na9 V = RecyclerView.V(recyclerView.e.S(i2));
            if (V.c == i && !V.h()) {
                return null;
            }
        }
        wh2 wh2Var = recyclerView.b;
        try {
            recyclerView.k0();
            na9 k = wh2Var.k(i, j);
            if (k != null) {
                if (k.g() && !k.h()) {
                    wh2Var.h(k.a);
                } else {
                    wh2Var.a(k, false);
                }
            }
            return k;
        } catch (Exception e2) {
            yc4.g(e2, true);
            gl.d3(new lm4(recyclerView, (byte) 10));
            return null;
        } finally {
            recyclerView.l0(false);
        }
    }

    public final void a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.H && this.b == 0) {
            this.b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        on onVar = recyclerView.u0;
        onVar.b = i;
        onVar.c = i2;
    }

    public final void b(long j) {
        yu4 yu4Var;
        RecyclerView recyclerView;
        long j2;
        RecyclerView recyclerView2;
        yu4 yu4Var2;
        boolean z;
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i2);
            int windowVisibility = recyclerView3.getWindowVisibility();
            on onVar = recyclerView3.u0;
            if (windowVisibility == 0) {
                onVar.c(recyclerView3, false);
                i += onVar.d;
            }
        }
        arrayList.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                on onVar2 = recyclerView4.u0;
                int abs = Math.abs(onVar2.c) + Math.abs(onVar2.b);
                for (int i5 = 0; i5 < (onVar2.d << 1); i5 += 2) {
                    if (i3 >= arrayList.size()) {
                        Object obj = new Object();
                        arrayList.add(obj);
                        yu4Var2 = obj;
                    } else {
                        yu4Var2 = (yu4) arrayList.get(i3);
                    }
                    int[] iArr = onVar2.a;
                    int i6 = iArr[i5 + 1];
                    if (i6 <= abs) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yu4Var2.a = z;
                    yu4Var2.b = abs;
                    yu4Var2.c = i6;
                    yu4Var2.d = recyclerView4;
                    yu4Var2.e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList, f);
        for (int i7 = 0; i7 < arrayList.size() && (recyclerView = (yu4Var = (yu4) arrayList.get(i7)).d) != null; i7++) {
            if (yu4Var.a) {
                j2 = Long.MAX_VALUE;
            } else {
                j2 = j;
            }
            na9 c = c(recyclerView, yu4Var.e, j2);
            if (c != null && c.b != null && c.g() && !c.h() && (recyclerView2 = (RecyclerView) c.b.get()) != null) {
                if (recyclerView2.R && recyclerView2.e.T() != 0) {
                    recyclerView2.s0();
                }
                on onVar3 = recyclerView2.u0;
                onVar3.c(recyclerView2, true);
                if (onVar3.d != 0) {
                    try {
                        int i8 = e4c.a;
                        Trace.beginSection("RV Nested Prefetch");
                        ka9 ka9Var = recyclerView2.v0;
                        r99 r99Var = recyclerView2.x;
                        ka9Var.d = (byte) 1;
                        ka9Var.e = r99Var.b();
                        ka9Var.g = false;
                        ka9Var.h = false;
                        ka9Var.i = false;
                        for (int i9 = 0; i9 < (onVar3.d << 1); i9 += 2) {
                            c(recyclerView2, onVar3.a[i9], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i10 = e4c.a;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    continue;
                }
            }
            yu4Var.a = false;
            yu4Var.b = 0;
            yu4Var.c = 0;
            yu4Var.d = null;
            yu4Var.e = 0;
        }
    }

    @Override
    public final void run() {
        ArrayList arrayList = this.a;
        try {
            int i = e4c.a;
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
            int i3 = e4c.a;
            Trace.endSection();
            throw th;
        }
    }
}
