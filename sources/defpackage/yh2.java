package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
public final class yh2 implements x43 {
    public final ArrayList a;

    public yh2(byte b) {
        switch (b) {
            case 2:
                this.a = new ArrayList();
                return;
            case 3:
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
            if (j < ((y43) arrayList.get(0)).b) {
                return ((y43) arrayList.get(0)).b;
            }
            for (int i = 1; i < arrayList.size(); i++) {
                long j2 = ((y43) arrayList.get(i)).b;
                if (j < j2) {
                    long j3 = ((y43) arrayList.get(i - 1)).d;
                    if (j3 != -9223372036854775807L && j3 > j && j3 < j2) {
                        return j3;
                    }
                    return j2;
                }
            }
            long j4 = ((y43) ate.b(arrayList)).d;
            if (j4 != -9223372036854775807L && j < j4) {
                return j4;
            }
            return Long.MIN_VALUE;
        }
        return Long.MIN_VALUE;
    }

    @Override
    public final boolean b(defpackage.y43 r10, long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yh2.b(y43, long):boolean");
    }

    @Override
    public final op5 c(long j) {
        int f = f(j);
        if (f == 0) {
            mp5 mp5Var = op5.b;
            return rb9.e;
        }
        y43 y43Var = (y43) this.a.get(f - 1);
        long j2 = y43Var.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            mp5 mp5Var2 = op5.b;
            return rb9.e;
        }
        return y43Var.a;
    }

    @Override
    public final void clear() {
        this.a.clear();
    }

    @Override
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty() || j < ((y43) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((y43) arrayList.get(i)).b;
            int i2 = (j > j2 ? 1 : (j == j2 ? 0 : -1));
            if (i2 == 0) {
                return j2;
            }
            if (i2 < 0) {
                y43 y43Var = (y43) arrayList.get(i - 1);
                long j3 = y43Var.d;
                if (j3 != -9223372036854775807L && j3 <= j) {
                    return j3;
                }
                return y43Var.b;
            }
        }
        y43 y43Var2 = (y43) ate.b(arrayList);
        long j4 = y43Var2.d;
        if (j4 != -9223372036854775807L && j >= j4) {
            return j4;
        }
        return y43Var2.b;
    }

    @Override
    public final void e(long j) {
        int f = f(j);
        if (f == 0) {
            return;
        }
        ArrayList arrayList = this.a;
        long j2 = ((y43) arrayList.get(f - 1)).d;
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
                if (j < ((y43) arrayList.get(i)).b) {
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

    public final xh2 h(int i) {
        return (xh2) this.a.get(i);
    }

    public final ArrayList i(int i, int i2, int i3, boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        int size = arrayList3.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList3.get(i4);
            i4++;
            int[] iArr = (int[]) obj;
            if (!z || iArr[2] != 0) {
                if (i3 != 0) {
                    if (iArr[2] <= i3) {
                        arrayList.add(iArr);
                        arrayList2.remove(iArr);
                    }
                } else if (iArr[0] == i) {
                    if (i2 != 0 && iArr[1] != i2) {
                    }
                    arrayList.add(iArr);
                    arrayList2.remove(iArr);
                }
            }
        }
        return arrayList;
    }

    public yh2(xh2 xh2Var) {
        ArrayList arrayList = new ArrayList(1);
        this.a = arrayList;
        arrayList.add(xh2Var);
    }

    public yh2(ArrayList arrayList) {
        this.a = arrayList;
    }
}
