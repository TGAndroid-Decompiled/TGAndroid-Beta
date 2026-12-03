package defpackage;

import java.io.File;
import java.util.ArrayList;
public final class ys3 implements qic {
    public final byte a;
    public final ct3 b;

    public ys3(ct3 ct3Var, byte b) {
        this.a = b;
        this.b = ct3Var;
    }

    @Override
    public final void a(Object obj) {
        File file;
        File file2;
        byte b = this.a;
        ct3 ct3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    wdb a = ((bt3) arrayList.get(i)).a();
                    if ((!a.v() && ((file = a.L) == null || !file.exists())) || currentTimeMillis - a.d > 604800000) {
                        arrayList3.add(a);
                    } else {
                        arrayList4.add(a);
                        arrayList2.add(Long.valueOf(a.b));
                    }
                }
                ct3Var.c(arrayList3);
                ct3Var.f = false;
                ct3Var.e = true;
                xbb O1 = ah7.s1(ct3Var.a).O1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    wbb wbbVar = new wbb(O1, (wdb) obj2);
                    O1.c(wbbVar.K, wbbVar, O1.b, false);
                }
                es7.f(O1.a).k(328, new Object[0]);
                return;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                ct3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    wdb a2 = ((bt3) arrayList5.get(i3)).a();
                    if ((!a2.v() && ((file2 = a2.L) == null || !file2.exists())) || (!a2.g ? currentTimeMillis2 - a2.d > 604800000 : currentTimeMillis2 > a2.J)) {
                        arrayList7.add(a2);
                    } else {
                        ct3Var.b.add(a2);
                        arrayList6.add(Long.valueOf(a2.b));
                    }
                }
                ct3Var.c(arrayList7);
                ct3Var.d = false;
                ct3Var.c = true;
                es7.f(ct3Var.a).k(331, new Object[0]);
                return;
        }
    }
}
