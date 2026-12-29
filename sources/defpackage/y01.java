package defpackage;

import java.util.ArrayList;
import java.util.TreeMap;
public final class y01 implements Runnable {
    public final byte a;
    public final p11 b;

    public y01(p11 p11Var, byte b) {
        this.a = b;
        this.b = p11Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        p11 p11Var = this.b;
        switch (b) {
            case 0:
                p11Var.m = null;
                if (p11Var.c == 1) {
                    p11Var.y();
                    return;
                }
                return;
            case 1:
                p11Var.O = null;
                p11Var.u();
                return;
            case 2:
                p11Var.O = null;
                p11Var.u();
                return;
            case 3:
                p11Var.O = null;
                p11Var.u();
                return;
            case 4:
                p11 p11Var2 = this.b;
                s84[] s84VarArr = p11Var2.z;
                p11Var2.n = null;
                byte b2 = p11Var2.c;
                if (b2 != 4) {
                    TreeMap treeMap = p11Var2.d;
                    if (b2 == 2 && p11Var2.t) {
                        s84 s84Var = s84VarArr[p11Var2.y ? 1 : 0];
                        if (p11Var2.o(s84Var)) {
                            long h = p11Var2.a.h();
                            if (!p11Var2.F) {
                                ArrayList arrayList = new ArrayList();
                                for (f11 f11Var : treeMap.values()) {
                                    if (f11Var.c != null && f11Var.b > 1) {
                                        arrayList.add(f11Var);
                                    }
                                }
                                int size = arrayList.size();
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    f11 f11Var2 = (f11) obj;
                                    int a = p11Var2.a(s84Var, h, f11Var2.f, f11Var2.b, 1, f11Var2.a);
                                    if (a >= 0) {
                                        f11Var2.c.cancel();
                                        f11Var2.c = null;
                                        p11Var2.v--;
                                        f11Var2.b = a;
                                        p11Var2.p(f11Var2);
                                    }
                                }
                            } else {
                                ArrayList arrayList2 = new ArrayList(treeMap.values());
                                int size2 = arrayList2.size();
                                int i2 = 0;
                                while (i2 < size2) {
                                    Object obj2 = arrayList2.get(i2);
                                    i2++;
                                    f11 f11Var3 = (f11) obj2;
                                    ArrayList arrayList3 = new ArrayList();
                                    for (n11 n11Var : f11Var3.k.values()) {
                                        m11 l = p11Var2.l(n11Var.a);
                                        if (n11Var.d != null && l != null && n11Var.c > 0) {
                                            arrayList3.add(n11Var);
                                        }
                                    }
                                    int size3 = arrayList3.size();
                                    int i3 = i;
                                    while (i3 < size3) {
                                        int i4 = i3 + 1;
                                        n11 n11Var2 = (n11) arrayList3.get(i3);
                                        m11 l2 = p11Var2.l(n11Var2.a);
                                        s84 s84Var2 = s84VarArr[p11Var2.y ? 1 : 0];
                                        long j = n11Var2.g;
                                        int i5 = size3;
                                        int i6 = n11Var2.c;
                                        l2.getClass();
                                        int a2 = p11Var2.a(s84Var2, h, j, i6, 0, f11Var3.a);
                                        if (a2 >= 0) {
                                            p11Var2.g(n11Var2);
                                            n11Var2.c = a2;
                                            p11Var2.r(f11Var3, n11Var2);
                                        }
                                        i3 = i4;
                                        size3 = i5;
                                        i = 0;
                                    }
                                }
                            }
                        }
                    }
                    p11Var2.B();
                    return;
                }
                return;
            case 5:
                p11Var.l = null;
                p11Var.w();
                return;
            case 6:
                if (p11Var.c == 0) {
                    p11Var.a.a("start");
                    p11Var.y();
                    return;
                }
                return;
            default:
                e11 e11Var = p11Var.a;
                if (p11Var.c == 3) {
                    long h2 = e11Var.h() - p11Var.o;
                    e11Var.a("rejoined after " + h2 + " ms");
                    if (h2 > 30000) {
                        p11Var.e(false);
                        p11.d(p11Var.l);
                        p11Var.l = null;
                        p11Var.y();
                        return;
                    }
                    p11Var.c = (byte) 2;
                    p11Var.e = p11Var.b();
                    p11Var.w();
                    return;
                }
                return;
        }
    }
}
