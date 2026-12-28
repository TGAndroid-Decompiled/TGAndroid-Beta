package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
public final class z73 implements cl4 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final i5 i;
    public final gz6 j;
    public final k49 k;
    public final List l;
    public final dv5 m;

    public z73(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, k49 k49Var, i5 i5Var, gz6 gz6Var, ArrayList arrayList, List list) {
        dv5 q;
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.k = k49Var;
        this.i = i5Var;
        this.j = gz6Var;
        this.l = arrayList;
        if (list == null) {
            xr4 xr4Var = dv5.b;
            q = oh9.e;
        } else {
            q = dv5.q(list);
        }
        this.m = q;
        if (list != null && !list.isEmpty()) {
            Uri uri = ((si6) pph.c(list)).a;
        }
    }

    @Override
    public final Object a(List list) {
        long j;
        int i;
        long j2;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new xkb(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j3 = 0;
        int i2 = 0;
        while (true) {
            j = -9223372036854775807L;
            if (i2 >= this.l.size()) {
                break;
            }
            xkb xkbVar = (xkb) linkedList.peek();
            xkbVar.getClass();
            if (xkbVar.a != i2) {
                long c = c(i2);
                if (c != -9223372036854775807L) {
                    j3 += c;
                }
            } else {
                if8 b = b(i2);
                List list2 = b.c;
                xkb xkbVar2 = (xkb) linkedList.poll();
                xkbVar2.getClass();
                int i3 = xkbVar2.a;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i4 = xkbVar2.b;
                    ga gaVar = (ga) list2.get(i4);
                    List list3 = gaVar.c;
                    ArrayList arrayList3 = new ArrayList();
                    while (true) {
                        arrayList3.add((bk9) list3.get(xkbVar2.c));
                        xkbVar2 = (xkb) linkedList.poll();
                        xkbVar2.getClass();
                        i = xkbVar2.a;
                        j2 = j3;
                        if (i != i3 || xkbVar2.b != i4) {
                            break;
                        }
                        j3 = j2;
                    }
                    arrayList2.add(new ga(gaVar.a, gaVar.b, arrayList3, gaVar.d, gaVar.e, gaVar.f));
                    if (i != i3) {
                        break;
                    }
                    j3 = j2;
                }
                linkedList.addFirst(xkbVar2);
                arrayList.add(new if8(b.a, b.b - j2, arrayList2, b.d));
                j3 = j2;
            }
            i2++;
        }
        long j4 = j3;
        long j5 = this.b;
        if (j5 != -9223372036854775807L) {
            j = j5 - j4;
        }
        return new z73(this.a, j, this.c, this.d, this.e, this.f, this.g, this.h, this.k, this.i, this.j, arrayList, this.m);
    }

    public final if8 b(int i) {
        return (if8) this.l.get(i);
    }

    public final long c(int i) {
        long j;
        long j2;
        List list = this.l;
        if (i == list.size() - 1) {
            j = this.b;
            if (j == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            j2 = ((if8) list.get(i)).b;
        } else {
            j = ((if8) list.get(i + 1)).b;
            j2 = ((if8) list.get(i)).b;
        }
        return j - j2;
    }

    public final long d(int i) {
        return t7f.X(c(i));
    }
}
