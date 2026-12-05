package defpackage;

import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
public final class ynf extends jg9 {
    public final byte a;
    public final Object b;

    public ynf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 2:
                ((gtf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 2:
                ((gtf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 2:
                ((gtf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 2:
                ((gtf) this.b).b();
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
                ky6 ky6Var = (ky6) obj;
                long d = ky6Var.d();
                if (d != ky6Var.b) {
                    ky6Var.b = d;
                    ky6Var.b();
                    if (ky6Var.b != 0) {
                        ky6Var.c();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((gtf) obj).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void h(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                hkd hkdVar = ((ne1) this.b).l;
                if (hkdVar != null) {
                    juf M = ((rn2) hkdVar.b).M();
                    kkf kkfVar = new kkf(str);
                    kkfVar.b = j;
                    kkfVar.c = i;
                    kkfVar.d = j2;
                    kkfVar.e = j3;
                    jmf jmfVar = new jmf(kkfVar);
                    jmfVar.f = M.h;
                    M.d.add(jmfVar);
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
                ky6 ky6Var = (ky6) this.b;
                ArrayList c = re1.c(iArr);
                if (!ky6Var.d.equals(c)) {
                    ky6Var.h();
                    ky6Var.f.evictAll();
                    ky6Var.g.clear();
                    ky6Var.d = c;
                    ky6.a(ky6Var);
                    ky6Var.f();
                    ky6Var.e();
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
                ky6 ky6Var = (ky6) this.b;
                if (i == 0) {
                    i2 = ky6Var.d.size();
                } else {
                    i2 = ky6Var.e.get(i, -1);
                    if (i2 == -1) {
                        ((ky6) this.b).c();
                        return;
                    }
                }
                ((ky6) this.b).h();
                ((ky6) this.b).d.addAll(i2, re1.c(iArr));
                ky6.a((ky6) this.b);
                ky6 ky6Var2 = (ky6) this.b;
                synchronized (ky6Var2.m) {
                    Iterator it = ky6Var2.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((ky6) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(ny6[] ny6VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                ky6 ky6Var = (ky6) this.b;
                SparseIntArray sparseIntArray = ky6Var.e;
                ArrayList arrayList = ky6Var.g;
                arrayList.clear();
                int i = 0;
                for (ny6 ny6Var : ny6VarArr) {
                    int i2 = ny6Var.b;
                    ky6Var.f.put(Integer.valueOf(i2), ny6Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        ky6Var.c();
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
                ky6Var.h();
                re1.e(arrayList2);
                ky6Var.g();
                ky6Var.e();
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
                    ((ky6) this.b).f.remove(Integer.valueOf(i));
                    int i2 = ((ky6) this.b).e.get(i, -1);
                    ky6 ky6Var = (ky6) this.b;
                    if (i2 == -1) {
                        ky6Var.c();
                        return;
                    }
                    ky6Var.e.delete(i);
                    arrayList.add(Integer.valueOf(i2));
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList);
                    ((ky6) this.b).h();
                    ((ky6) this.b).d.removeAll(re1.c(iArr));
                    ky6.a((ky6) this.b);
                    ky6 ky6Var2 = (ky6) this.b;
                    re1.e(arrayList);
                    synchronized (ky6Var2.m) {
                        Iterator it = ky6Var2.m.iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    }
                    ((ky6) this.b).e();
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
                    ((ky6) this.b).d.size();
                } else {
                    boolean isEmpty = arrayList2.isEmpty();
                    ky6 ky6Var = (ky6) this.b;
                    if (isEmpty) {
                        ui6 ui6Var = ky6Var.a;
                        Log.w(ui6Var.a, ui6Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (ky6Var.e.get(i, -1) == -1) {
                        ((ky6) this.b).e.get(((Integer) arrayList2.get(0)).intValue(), -1);
                    }
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((ky6) this.b).e.get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((ky6) this.b).c();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((ky6) this.b).h();
                ky6 ky6Var2 = (ky6) this.b;
                ky6Var2.d = arrayList;
                ky6.a(ky6Var2);
                ky6 ky6Var3 = (ky6) this.b;
                synchronized (ky6Var3.m) {
                    Iterator it = ky6Var3.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((ky6) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void n(int[] iArr) {
        switch (this.a) {
            case 1:
                ky6 ky6Var = (ky6) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    ky6Var.f.remove(Integer.valueOf(i2));
                    int i3 = ky6Var.e.get(i2, -1);
                    if (i3 == -1) {
                        ky6Var.c();
                        return;
                    }
                    i = tg4.g(i3, i, 1, arrayList);
                }
                Collections.sort(arrayList);
                ky6Var.h();
                re1.e(arrayList);
                ky6Var.g();
                ky6Var.e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 1:
                ((ky6) this.b).c();
                return;
            default:
                return;
        }
    }
}
