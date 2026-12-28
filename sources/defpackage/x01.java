package defpackage;

import java.util.ArrayList;
import java.util.TreeMap;
public final class x01 implements Runnable {
    public final byte a;
    public final o11 b;

    public x01(o11 o11Var, byte b) {
        this.a = b;
        this.b = o11Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        o11 o11Var = this.b;
        switch (b) {
            case 0:
                o11Var.m = null;
                if (o11Var.c == 1) {
                    o11Var.y();
                    return;
                }
                return;
            case 1:
                o11Var.O = null;
                o11Var.u();
                return;
            case 2:
                o11Var.O = null;
                o11Var.u();
                return;
            case 3:
                o11Var.O = null;
                o11Var.u();
                return;
            case 4:
                o11 o11Var2 = this.b;
                r84[] r84VarArr = o11Var2.z;
                o11Var2.n = null;
                byte b2 = o11Var2.c;
                if (b2 != 4) {
                    TreeMap treeMap = o11Var2.d;
                    if (b2 == 2 && o11Var2.t) {
                        r84 r84Var = r84VarArr[o11Var2.y ? 1 : 0];
                        if (o11Var2.o(r84Var)) {
                            long h = o11Var2.a.h();
                            if (!o11Var2.F) {
                                ArrayList arrayList = new ArrayList();
                                for (e11 e11Var : treeMap.values()) {
                                    if (e11Var.c != null && e11Var.b > 1) {
                                        arrayList.add(e11Var);
                                    }
                                }
                                int size = arrayList.size();
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    e11 e11Var2 = (e11) obj;
                                    int a = o11Var2.a(r84Var, h, e11Var2.f, e11Var2.b, 1, e11Var2.a);
                                    if (a >= 0) {
                                        e11Var2.c.cancel();
                                        e11Var2.c = null;
                                        o11Var2.v--;
                                        e11Var2.b = a;
                                        o11Var2.p(e11Var2);
                                    }
                                }
                            } else {
                                ArrayList arrayList2 = new ArrayList(treeMap.values());
                                int size2 = arrayList2.size();
                                int i2 = 0;
                                while (i2 < size2) {
                                    Object obj2 = arrayList2.get(i2);
                                    i2++;
                                    e11 e11Var3 = (e11) obj2;
                                    ArrayList arrayList3 = new ArrayList();
                                    for (m11 m11Var : e11Var3.k.values()) {
                                        l11 l = o11Var2.l(m11Var.a);
                                        if (m11Var.d != null && l != null && m11Var.c > 0) {
                                            arrayList3.add(m11Var);
                                        }
                                    }
                                    int size3 = arrayList3.size();
                                    int i3 = i;
                                    while (i3 < size3) {
                                        int i4 = i3 + 1;
                                        m11 m11Var2 = (m11) arrayList3.get(i3);
                                        l11 l2 = o11Var2.l(m11Var2.a);
                                        r84 r84Var2 = r84VarArr[o11Var2.y ? 1 : 0];
                                        long j = m11Var2.g;
                                        int i5 = size3;
                                        int i6 = m11Var2.c;
                                        l2.getClass();
                                        int a2 = o11Var2.a(r84Var2, h, j, i6, 0, e11Var3.a);
                                        if (a2 >= 0) {
                                            o11Var2.g(m11Var2);
                                            m11Var2.c = a2;
                                            o11Var2.r(e11Var3, m11Var2);
                                        }
                                        i3 = i4;
                                        size3 = i5;
                                        i = 0;
                                    }
                                }
                            }
                        }
                    }
                    o11Var2.B();
                    return;
                }
                return;
            case 5:
                o11Var.l = null;
                o11Var.w();
                return;
            case 6:
                if (o11Var.c == 0) {
                    o11Var.a.a("start");
                    o11Var.y();
                    return;
                }
                return;
            default:
                d11 d11Var = o11Var.a;
                if (o11Var.c == 3) {
                    long h2 = d11Var.h() - o11Var.o;
                    d11Var.a("rejoined after " + h2 + " ms");
                    if (h2 > 30000) {
                        o11Var.e(false);
                        o11.d(o11Var.l);
                        o11Var.l = null;
                        o11Var.y();
                        return;
                    }
                    o11Var.c = (byte) 2;
                    o11Var.e = o11Var.b();
                    o11Var.w();
                    return;
                }
                return;
        }
    }
}
