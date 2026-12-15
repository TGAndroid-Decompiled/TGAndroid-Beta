package defpackage;

import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
public final class wqf extends wi9 {
    public final byte a;
    public final Object b;

    public wqf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 2:
                ((ewf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 2:
                ((ewf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 2:
                ((ewf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 2:
                ((ewf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void g() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                j07 j07Var = (j07) obj;
                long d = j07Var.d();
                if (d != j07Var.b) {
                    j07Var.b = d;
                    j07Var.b();
                    if (j07Var.b != 0) {
                        j07Var.c();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((ewf) obj).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void h(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                ejd ejdVar = ((af1) this.b).l;
                if (ejdVar != null) {
                    gxf M = ((mo2) ejdVar.b).M();
                    hnf hnfVar = new hnf(str);
                    hnfVar.b = j;
                    hnfVar.c = i;
                    hnfVar.d = j2;
                    hnfVar.e = j3;
                    gpf gpfVar = new gpf(hnfVar);
                    gpfVar.f = M.h;
                    M.d.add(gpfVar);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void i(int[] iArr) {
        switch (this.a) {
            case 1:
                j07 j07Var = (j07) this.b;
                ArrayList c = ef1.c(iArr);
                if (!j07Var.d.equals(c)) {
                    j07Var.h();
                    j07Var.f.evictAll();
                    j07Var.g.clear();
                    j07Var.d = c;
                    j07.a(j07Var);
                    j07Var.f();
                    j07Var.e();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void j(int[] iArr, int i) {
        int i2;
        switch (this.a) {
            case 1:
                j07 j07Var = (j07) this.b;
                if (i == 0) {
                    i2 = j07Var.d.size();
                } else {
                    i2 = j07Var.e.get(i, -1);
                    if (i2 == -1) {
                        ((j07) this.b).c();
                        return;
                    }
                }
                ((j07) this.b).h();
                ((j07) this.b).d.addAll(i2, ef1.c(iArr));
                j07.a((j07) this.b);
                j07 j07Var2 = (j07) this.b;
                synchronized (j07Var2.m) {
                    Iterator it = j07Var2.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((j07) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(m07[] m07VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                j07 j07Var = (j07) this.b;
                SparseIntArray sparseIntArray = j07Var.e;
                ArrayList arrayList = j07Var.g;
                arrayList.clear();
                int i = 0;
                for (m07 m07Var : m07VarArr) {
                    int i2 = m07Var.b;
                    j07Var.f.put(Integer.valueOf(i2), m07Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        j07Var.c();
                        return;
                    }
                    hashSet.add(Integer.valueOf(i3));
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    int i4 = sparseIntArray.get(((Integer) obj).intValue(), -1);
                    if (i4 != -1) {
                        hashSet.add(Integer.valueOf(i4));
                    }
                }
                arrayList.clear();
                ArrayList arrayList2 = new ArrayList(hashSet);
                Collections.sort(arrayList2);
                j07Var.h();
                ef1.e(arrayList2);
                j07Var.g();
                j07Var.e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void l(int[] iArr) {
        switch (this.a) {
            case 1:
                ArrayList arrayList = new ArrayList();
                for (int i : iArr) {
                    ((j07) this.b).f.remove(Integer.valueOf(i));
                    int i2 = ((j07) this.b).e.get(i, -1);
                    j07 j07Var = (j07) this.b;
                    if (i2 == -1) {
                        j07Var.c();
                        return;
                    }
                    j07Var.e.delete(i);
                    arrayList.add(Integer.valueOf(i2));
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList);
                    ((j07) this.b).h();
                    ((j07) this.b).d.removeAll(ef1.c(iArr));
                    j07.a((j07) this.b);
                    j07 j07Var2 = (j07) this.b;
                    ef1.e(arrayList);
                    synchronized (j07Var2.m) {
                        Iterator it = j07Var2.m.iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    }
                    ((j07) this.b).e();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void m(ArrayList arrayList, ArrayList arrayList2, int i) {
        switch (this.a) {
            case 1:
                ArrayList arrayList3 = new ArrayList();
                int i2 = 0;
                if (i == 0) {
                    ((j07) this.b).d.size();
                } else {
                    boolean isEmpty = arrayList2.isEmpty();
                    j07 j07Var = (j07) this.b;
                    if (isEmpty) {
                        el6 el6Var = j07Var.a;
                        Log.w(el6Var.a, el6Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (j07Var.e.get(i, -1) == -1) {
                        ((j07) this.b).e.get(((Integer) arrayList2.get(0)).intValue(), -1);
                    }
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((j07) this.b).e.get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((j07) this.b).c();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((j07) this.b).h();
                j07 j07Var2 = (j07) this.b;
                j07Var2.d = arrayList;
                j07.a(j07Var2);
                j07 j07Var3 = (j07) this.b;
                synchronized (j07Var3.m) {
                    Iterator it = j07Var3.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((j07) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void n(int[] iArr) {
        switch (this.a) {
            case 1:
                j07 j07Var = (j07) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    j07Var.f.remove(Integer.valueOf(i2));
                    int i3 = j07Var.e.get(i2, -1);
                    if (i3 == -1) {
                        j07Var.c();
                        return;
                    }
                    i = jo4.g(i3, i, 1, arrayList);
                }
                Collections.sort(arrayList);
                j07Var.h();
                ef1.e(arrayList);
                j07Var.g();
                j07Var.e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 1:
                ((j07) this.b).c();
                return;
            default:
                return;
        }
    }
}
