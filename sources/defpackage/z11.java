package defpackage;

import java.util.ArrayList;
import java.util.TreeMap;
public final class z11 implements Runnable {
    public final byte a;
    public final q21 b;

    public z11(q21 q21Var, byte b) {
        this.a = b;
        this.b = q21Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        q21 q21Var = this.b;
        switch (b) {
            case 0:
                q21Var.m = null;
                if (q21Var.c == 1) {
                    q21Var.y();
                    return;
                }
                return;
            case 1:
                q21Var.O = null;
                q21Var.u();
                return;
            case 2:
                q21Var.O = null;
                q21Var.u();
                return;
            case 3:
                q21Var.O = null;
                q21Var.u();
                return;
            case 4:
                q21 q21Var2 = this.b;
                gc4[] gc4VarArr = q21Var2.z;
                q21Var2.n = null;
                byte b2 = q21Var2.c;
                if (b2 != 4) {
                    TreeMap treeMap = q21Var2.d;
                    if (b2 == 2 && q21Var2.t) {
                        gc4 gc4Var = gc4VarArr[q21Var2.y ? 1 : 0];
                        if (q21Var2.o(gc4Var)) {
                            long h = q21Var2.a.h();
                            if (!q21Var2.F) {
                                ArrayList arrayList = new ArrayList();
                                for (g21 g21Var : treeMap.values()) {
                                    if (g21Var.c != null && g21Var.b > 1) {
                                        arrayList.add(g21Var);
                                    }
                                }
                                int size = arrayList.size();
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    g21 g21Var2 = (g21) obj;
                                    int a = q21Var2.a(gc4Var, h, g21Var2.f, g21Var2.b, 1, g21Var2.a);
                                    if (a >= 0) {
                                        g21Var2.c.cancel();
                                        g21Var2.c = null;
                                        q21Var2.v--;
                                        g21Var2.b = a;
                                        q21Var2.p(g21Var2);
                                    }
                                }
                            } else {
                                ArrayList arrayList2 = new ArrayList(treeMap.values());
                                int size2 = arrayList2.size();
                                int i2 = 0;
                                while (i2 < size2) {
                                    Object obj2 = arrayList2.get(i2);
                                    i2++;
                                    g21 g21Var3 = (g21) obj2;
                                    ArrayList arrayList3 = new ArrayList();
                                    for (o21 o21Var : g21Var3.k.values()) {
                                        n21 l = q21Var2.l(o21Var.a);
                                        if (o21Var.d != null && l != null && o21Var.c > 0) {
                                            arrayList3.add(o21Var);
                                        }
                                    }
                                    int size3 = arrayList3.size();
                                    int i3 = i;
                                    while (i3 < size3) {
                                        int i4 = i3 + 1;
                                        o21 o21Var2 = (o21) arrayList3.get(i3);
                                        n21 l2 = q21Var2.l(o21Var2.a);
                                        gc4 gc4Var2 = gc4VarArr[q21Var2.y ? 1 : 0];
                                        long j = o21Var2.g;
                                        int i5 = size3;
                                        int i6 = o21Var2.c;
                                        l2.getClass();
                                        int a2 = q21Var2.a(gc4Var2, h, j, i6, 0, g21Var3.a);
                                        if (a2 >= 0) {
                                            q21Var2.g(o21Var2);
                                            o21Var2.c = a2;
                                            q21Var2.r(g21Var3, o21Var2);
                                        }
                                        i3 = i4;
                                        size3 = i5;
                                        i = 0;
                                    }
                                }
                            }
                        }
                    }
                    q21Var2.B();
                    return;
                }
                return;
            case 5:
                q21Var.l = null;
                q21Var.w();
                return;
            case 6:
                if (q21Var.c == 0) {
                    q21Var.a.a("start");
                    q21Var.y();
                    return;
                }
                return;
            default:
                f21 f21Var = q21Var.a;
                if (q21Var.c == 3) {
                    long h2 = f21Var.h() - q21Var.o;
                    f21Var.a("rejoined after " + h2 + " ms");
                    if (h2 > 30000) {
                        q21Var.e(false);
                        q21.d(q21Var.l);
                        q21Var.l = null;
                        q21Var.y();
                        return;
                    }
                    q21Var.c = (byte) 2;
                    q21Var.e = q21Var.b();
                    q21Var.w();
                    return;
                }
                return;
        }
    }
}
