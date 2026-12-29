package defpackage;

import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class wgi extends rj9 {
    public final byte a;
    public final Object b;

    public wgi(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 2:
                ((emi) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 2:
                ((emi) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 2:
                ((emi) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 2:
                ((emi) this.b).b();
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
                h07 h07Var = (h07) obj;
                long e = h07Var.e();
                if (e != h07Var.a) {
                    h07Var.a = e;
                    h07Var.c();
                    if (h07Var.a != 0) {
                        h07Var.d();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((emi) obj).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void h(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                q8b q8bVar = ((df1) this.b).l;
                if (q8bVar != null) {
                    gni P = ((vn2) q8bVar.b).P();
                    hdi hdiVar = new hdi(str);
                    hdiVar.b = j;
                    hdiVar.c = i;
                    hdiVar.d = j2;
                    hdiVar.e = j3;
                    hfi hfiVar = new hfi(hdiVar);
                    hfiVar.f = P.h;
                    P.d.add(hfiVar);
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
                h07 h07Var = (h07) this.b;
                ArrayList c = hf1.c(iArr);
                if (!((ArrayList) h07Var.d).equals(c)) {
                    h07Var.i();
                    ((xgi) h07Var.f).evictAll();
                    ((ArrayList) h07Var.g).clear();
                    h07Var.d = c;
                    h07.b(h07Var);
                    h07Var.g();
                    h07Var.f();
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
                h07 h07Var = (h07) this.b;
                if (i == 0) {
                    i2 = ((ArrayList) h07Var.d).size();
                } else {
                    i2 = ((SparseIntArray) h07Var.e).get(i, -1);
                    if (i2 == -1) {
                        ((h07) this.b).d();
                        return;
                    }
                }
                ((h07) this.b).i();
                ((ArrayList) ((h07) this.b).d).addAll(i2, hf1.c(iArr));
                h07.b((h07) this.b);
                h07 h07Var2 = (h07) this.b;
                synchronized (((Set) h07Var2.m)) {
                    Iterator it = ((Set) h07Var2.m).iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((h07) this.b).f();
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(s17[] s17VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                h07 h07Var = (h07) this.b;
                SparseIntArray sparseIntArray = (SparseIntArray) h07Var.e;
                ArrayList arrayList = (ArrayList) h07Var.g;
                arrayList.clear();
                int i = 0;
                for (s17 s17Var : s17VarArr) {
                    int i2 = s17Var.b;
                    ((xgi) h07Var.f).put(Integer.valueOf(i2), s17Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        h07Var.d();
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
                h07Var.i();
                hf1.e(arrayList2);
                h07Var.h();
                h07Var.f();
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
                    ((xgi) ((h07) this.b).f).remove(Integer.valueOf(i));
                    int i2 = ((SparseIntArray) ((h07) this.b).e).get(i, -1);
                    h07 h07Var = (h07) this.b;
                    if (i2 == -1) {
                        h07Var.d();
                        return;
                    }
                    ((SparseIntArray) h07Var.e).delete(i);
                    arrayList.add(Integer.valueOf(i2));
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList);
                    ((h07) this.b).i();
                    ((ArrayList) ((h07) this.b).d).removeAll(hf1.c(iArr));
                    h07.b((h07) this.b);
                    h07 h07Var2 = (h07) this.b;
                    hf1.e(arrayList);
                    synchronized (((Set) h07Var2.m)) {
                        Iterator it = ((Set) h07Var2.m).iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    }
                    ((h07) this.b).f();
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
                    ((ArrayList) ((h07) this.b).d).size();
                } else {
                    boolean isEmpty = arrayList2.isEmpty();
                    h07 h07Var = (h07) this.b;
                    if (isEmpty) {
                        zl6 zl6Var = (zl6) h07Var.b;
                        Log.w(zl6Var.a, zl6Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (((SparseIntArray) h07Var.e).get(i, -1) == -1) {
                        ((SparseIntArray) ((h07) this.b).e).get(((Integer) arrayList2.get(0)).intValue(), -1);
                    }
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((SparseIntArray) ((h07) this.b).e).get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((h07) this.b).d();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((h07) this.b).i();
                h07 h07Var2 = (h07) this.b;
                h07Var2.d = arrayList;
                h07.b(h07Var2);
                h07 h07Var3 = (h07) this.b;
                synchronized (((Set) h07Var3.m)) {
                    Iterator it = ((Set) h07Var3.m).iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((h07) this.b).f();
                return;
            default:
                return;
        }
    }

    @Override
    public final void n(int[] iArr) {
        switch (this.a) {
            case 1:
                h07 h07Var = (h07) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    ((xgi) h07Var.f).remove(Integer.valueOf(i2));
                    int i3 = ((SparseIntArray) h07Var.e).get(i2, -1);
                    if (i3 == -1) {
                        h07Var.d();
                        return;
                    }
                    i = zt6.g(i3, i, 1, arrayList);
                }
                Collections.sort(arrayList);
                h07Var.i();
                hf1.e(arrayList);
                h07Var.h();
                h07Var.f();
                return;
            default:
                return;
        }
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 1:
                ((h07) this.b).d();
                return;
            default:
                return;
        }
    }
}
