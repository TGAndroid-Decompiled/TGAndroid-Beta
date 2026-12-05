package defpackage;

import java.io.File;
import java.util.ArrayList;
public final class zs3 implements fkc {
    public final byte a;
    public final dt3 b;

    public zs3(dt3 dt3Var, byte b) {
        this.a = b;
        this.b = dt3Var;
    }

    @Override
    public final void a(Object obj) {
        File file;
        File file2;
        byte b = this.a;
        dt3 dt3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    lfb a = ((ct3) arrayList.get(i)).a();
                    if ((!a.v() && ((file = a.L) == null || !file.exists())) || currentTimeMillis - a.d > 604800000) {
                        arrayList3.add(a);
                    } else {
                        arrayList4.add(a);
                        arrayList2.add(Long.valueOf(a.b));
                    }
                }
                dt3Var.c(arrayList3);
                dt3Var.f = false;
                dt3Var.e = true;
                mdb O1 = kh7.s1(dt3Var.a).O1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    ldb ldbVar = new ldb(O1, (lfb) obj2);
                    O1.c(ldbVar.K, ldbVar, O1.b, false);
                }
                rt7.f(O1.a).k(330, new Object[0]);
                return;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                dt3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    lfb a2 = ((ct3) arrayList5.get(i3)).a();
                    if ((!a2.v() && ((file2 = a2.L) == null || !file2.exists())) || (!a2.g ? currentTimeMillis2 - a2.d > 604800000 : currentTimeMillis2 > a2.J)) {
                        arrayList7.add(a2);
                    } else {
                        dt3Var.b.add(a2);
                        arrayList6.add(Long.valueOf(a2.b));
                    }
                }
                dt3Var.c(arrayList7);
                dt3Var.d = false;
                dt3Var.c = true;
                rt7.f(dt3Var.a).k(333, new Object[0]);
                return;
        }
    }
}
