package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
public final class wl9 implements e73 {
    public final ArrayList a;

    public wl9(byte b) {
        switch (b) {
            case 1:
                this.a = new ArrayList();
                return;
            default:
                this.a = new ArrayList();
                return;
        }
    }

    @Override
    public final long a(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j < ((f73) arrayList.get(0)).b) {
                return ((f73) arrayList.get(0)).b;
            }
            for (int i = 1; i < arrayList.size(); i++) {
                long j2 = ((f73) arrayList.get(i)).b;
                if (j < j2) {
                    long j3 = ((f73) arrayList.get(i - 1)).d;
                    if (j3 != -9223372036854775807L && j3 > j && j3 < j2) {
                        return j3;
                    }
                    return j2;
                }
            }
            long j4 = ((f73) s4f.b(arrayList)).d;
            if (j4 != -9223372036854775807L && j < j4) {
                return j4;
            }
            return Long.MIN_VALUE;
        }
        return Long.MIN_VALUE;
    }

    @Override
    public final boolean b(defpackage.f73 r10, long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wl9.b(f73, long):boolean");
    }

    @Override
    public final lv5 c(long j) {
        int f = f(j);
        if (f == 0) {
            jv5 jv5Var = lv5.b;
            return gk9.e;
        }
        f73 f73Var = (f73) this.a.get(f - 1);
        long j2 = f73Var.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            jv5 jv5Var2 = lv5.b;
            return gk9.e;
        }
        return f73Var.a;
    }

    @Override
    public final void clear() {
        this.a.clear();
    }

    @Override
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty() || j < ((f73) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((f73) arrayList.get(i)).b;
            int i2 = (j > j2 ? 1 : (j == j2 ? 0 : -1));
            if (i2 == 0) {
                return j2;
            }
            if (i2 < 0) {
                f73 f73Var = (f73) arrayList.get(i - 1);
                long j3 = f73Var.d;
                if (j3 != -9223372036854775807L && j3 <= j) {
                    return j3;
                }
                return f73Var.b;
            }
        }
        f73 f73Var2 = (f73) s4f.b(arrayList);
        long j4 = f73Var2.d;
        if (j4 != -9223372036854775807L && j >= j4) {
            return j4;
        }
        return f73Var2.b;
    }

    @Override
    public final void e(long j) {
        int f = f(j);
        if (f == 0) {
            return;
        }
        ArrayList arrayList = this.a;
        long j2 = ((f73) arrayList.get(f - 1)).d;
        if (j2 == -9223372036854775807L || j2 >= j) {
            f--;
        }
        arrayList.subList(0, f).clear();
    }

    public final int f(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i < arrayList.size()) {
                if (j < ((f73) arrayList.get(i)).b) {
                    return i;
                }
                i++;
            } else {
                return arrayList.size();
            }
        }
    }

    public final synchronized List g() {
        return DesugarCollections.unmodifiableList(new ArrayList(this.a));
    }

    public wl9(ArrayList arrayList) {
        this.a = arrayList;
    }
}
