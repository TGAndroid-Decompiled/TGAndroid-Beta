package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
public final class wa3 implements to4 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final r53 i;
    public final e67 j;
    public final hd9 k;
    public final List l;
    public final t06 m;

    public wa3(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, hd9 hd9Var, r53 r53Var, e67 e67Var, ArrayList arrayList, List list) {
        t06 q;
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.k = hd9Var;
        this.i = r53Var;
        this.j = e67Var;
        this.l = arrayList;
        if (list == null) {
            vv4 vv4Var = t06.b;
            q = tq9.e;
        } else {
            q = t06.q(list);
        }
        this.m = q;
        if (list != null && !list.isEmpty()) {
            Uri uri = ((yo6) hyg.c(list)).a;
        }
    }

    @Override
    public final Object a(List list) {
        long j;
        int i;
        long j2;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new lwb(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j3 = 0;
        int i2 = 0;
        while (true) {
            j = -9223372036854775807L;
            if (i2 >= this.l.size()) {
                break;
            }
            lwb lwbVar = (lwb) linkedList.peek();
            lwbVar.getClass();
            if (lwbVar.a != i2) {
                long c = c(i2);
                if (c != -9223372036854775807L) {
                    j3 += c;
                }
            } else {
                mn8 b = b(i2);
                List list2 = b.c;
                lwb lwbVar2 = (lwb) linkedList.poll();
                lwbVar2.getClass();
                int i3 = lwbVar2.a;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i4 = lwbVar2.b;
                    ia iaVar = (ia) list2.get(i4);
                    List list3 = iaVar.c;
                    ArrayList arrayList3 = new ArrayList();
                    while (true) {
                        arrayList3.add((gt9) list3.get(lwbVar2.c));
                        lwbVar2 = (lwb) linkedList.poll();
                        lwbVar2.getClass();
                        i = lwbVar2.a;
                        j2 = j3;
                        if (i != i3 || lwbVar2.b != i4) {
                            break;
                        }
                        j3 = j2;
                    }
                    arrayList2.add(new ia(iaVar.a, iaVar.b, arrayList3, iaVar.d, iaVar.e, iaVar.f));
                    if (i != i3) {
                        break;
                    }
                    j3 = j2;
                }
                linkedList.addFirst(lwbVar2);
                arrayList.add(new mn8(b.a, b.b - j2, arrayList2, b.d));
                j3 = j2;
            }
            i2++;
        }
        long j4 = j3;
        long j5 = this.b;
        if (j5 != -9223372036854775807L) {
            j = j5 - j4;
        }
        return new wa3(this.a, j, this.c, this.d, this.e, this.f, this.g, this.h, this.k, this.i, this.j, arrayList, this.m);
    }

    public final mn8 b(int i) {
        return (mn8) this.l.get(i);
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
            j2 = ((mn8) list.get(i)).b;
        } else {
            j = ((mn8) list.get(i + 1)).b;
            j2 = ((mn8) list.get(i)).b;
        }
        return j - j2;
    }

    public final long d(int i) {
        return ghe.X(c(i));
    }
}
