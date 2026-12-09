package defpackage;

import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
public final class xof extends xh9 {
    public final byte a;
    public final Object b;

    public xof(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 2:
                ((fuf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 2:
                ((fuf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 2:
                ((fuf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 2:
                ((fuf) this.b).b();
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
                uz6 uz6Var = (uz6) obj;
                long d = uz6Var.d();
                if (d != uz6Var.b) {
                    uz6Var.b = d;
                    uz6Var.b();
                    if (uz6Var.b != 0) {
                        uz6Var.c();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((fuf) obj).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void h(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                awd awdVar = ((xe1) this.b).l;
                if (awdVar != null) {
                    ivf M = ((ao2) awdVar.b).M();
                    jlf jlfVar = new jlf(str);
                    jlfVar.b = j;
                    jlfVar.c = i;
                    jlfVar.d = j2;
                    jlfVar.e = j3;
                    inf infVar = new inf(jlfVar);
                    infVar.f = M.h;
                    M.d.add(infVar);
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
                uz6 uz6Var = (uz6) this.b;
                ArrayList c = bf1.c(iArr);
                if (!uz6Var.d.equals(c)) {
                    uz6Var.h();
                    uz6Var.f.evictAll();
                    uz6Var.g.clear();
                    uz6Var.d = c;
                    uz6.a(uz6Var);
                    uz6Var.f();
                    uz6Var.e();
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
                uz6 uz6Var = (uz6) this.b;
                if (i == 0) {
                    i2 = uz6Var.d.size();
                } else {
                    i2 = uz6Var.e.get(i, -1);
                    if (i2 == -1) {
                        ((uz6) this.b).c();
                        return;
                    }
                }
                ((uz6) this.b).h();
                ((uz6) this.b).d.addAll(i2, bf1.c(iArr));
                uz6.a((uz6) this.b);
                uz6 uz6Var2 = (uz6) this.b;
                synchronized (uz6Var2.m) {
                    Iterator it = uz6Var2.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((uz6) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(xz6[] xz6VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                uz6 uz6Var = (uz6) this.b;
                SparseIntArray sparseIntArray = uz6Var.e;
                ArrayList arrayList = uz6Var.g;
                arrayList.clear();
                int i = 0;
                for (xz6 xz6Var : xz6VarArr) {
                    int i2 = xz6Var.b;
                    uz6Var.f.put(Integer.valueOf(i2), xz6Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        uz6Var.c();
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
                uz6Var.h();
                bf1.e(arrayList2);
                uz6Var.g();
                uz6Var.e();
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
                    ((uz6) this.b).f.remove(Integer.valueOf(i));
                    int i2 = ((uz6) this.b).e.get(i, -1);
                    uz6 uz6Var = (uz6) this.b;
                    if (i2 == -1) {
                        uz6Var.c();
                        return;
                    }
                    uz6Var.e.delete(i);
                    arrayList.add(Integer.valueOf(i2));
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList);
                    ((uz6) this.b).h();
                    ((uz6) this.b).d.removeAll(bf1.c(iArr));
                    uz6.a((uz6) this.b);
                    uz6 uz6Var2 = (uz6) this.b;
                    bf1.e(arrayList);
                    synchronized (uz6Var2.m) {
                        Iterator it = uz6Var2.m.iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    }
                    ((uz6) this.b).e();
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
                    ((uz6) this.b).d.size();
                } else {
                    boolean isEmpty = arrayList2.isEmpty();
                    uz6 uz6Var = (uz6) this.b;
                    if (isEmpty) {
                        ek6 ek6Var = uz6Var.a;
                        Log.w(ek6Var.a, ek6Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (uz6Var.e.get(i, -1) == -1) {
                        ((uz6) this.b).e.get(((Integer) arrayList2.get(0)).intValue(), -1);
                    }
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((uz6) this.b).e.get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((uz6) this.b).c();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((uz6) this.b).h();
                uz6 uz6Var2 = (uz6) this.b;
                uz6Var2.d = arrayList;
                uz6.a(uz6Var2);
                uz6 uz6Var3 = (uz6) this.b;
                synchronized (uz6Var3.m) {
                    Iterator it = uz6Var3.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((uz6) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void n(int[] iArr) {
        switch (this.a) {
            case 1:
                uz6 uz6Var = (uz6) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    uz6Var.f.remove(Integer.valueOf(i2));
                    int i3 = uz6Var.e.get(i2, -1);
                    if (i3 == -1) {
                        uz6Var.c();
                        return;
                    }
                    i = bh4.g(i3, i, 1, arrayList);
                }
                Collections.sort(arrayList);
                uz6Var.h();
                bf1.e(arrayList);
                uz6Var.g();
                uz6Var.e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 1:
                ((uz6) this.b).c();
                return;
            default:
                return;
        }
    }
}
