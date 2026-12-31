package defpackage;

import java.io.File;
import java.util.ArrayList;
public final class ws3 implements yjf {
    public final byte a;
    public final at3 b;

    public ws3(at3 at3Var, byte b) {
        this.a = b;
        this.b = at3Var;
    }

    @Override
    public final void a(Object obj) {
        File file;
        File file2;
        byte b = this.a;
        at3 at3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    bbb a = ((zs3) arrayList.get(i)).a();
                    if ((!a.v() && ((file = a.L) == null || !file.exists())) || currentTimeMillis - a.d > 604800000) {
                        arrayList3.add(a);
                    } else {
                        arrayList4.add(a);
                        arrayList2.add(Long.valueOf(a.b));
                    }
                }
                at3Var.c(arrayList3);
                at3Var.f = false;
                at3Var.e = true;
                t8b S1 = gg7.w1(at3Var.a).S1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    s8b s8bVar = new s8b(S1, (bbb) obj2);
                    S1.c(s8bVar.N, s8bVar, S1.b, false);
                }
                ws7.f(S1.a).k(334, new Object[0]);
                return;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                at3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    bbb a2 = ((zs3) arrayList5.get(i3)).a();
                    if ((!a2.v() && ((file2 = a2.L) == null || !file2.exists())) || (!a2.g ? currentTimeMillis2 - a2.d > 604800000 : currentTimeMillis2 > a2.J)) {
                        arrayList7.add(a2);
                    } else {
                        at3Var.b.add(a2);
                        arrayList6.add(Long.valueOf(a2.b));
                    }
                }
                at3Var.c(arrayList7);
                at3Var.d = false;
                at3Var.c = true;
                ws7.f(at3Var.a).k(337, new Object[0]);
                return;
        }
    }
}
