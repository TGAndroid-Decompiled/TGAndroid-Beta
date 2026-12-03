package defpackage;

import java.io.File;
import java.util.ArrayList;
public final class xs3 implements pic {
    public final byte a;
    public final bt3 b;

    public xs3(bt3 bt3Var, byte b) {
        this.a = b;
        this.b = bt3Var;
    }

    @Override
    public final void a(Object obj) {
        File file;
        File file2;
        byte b = this.a;
        bt3 bt3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    vdb a = ((at3) arrayList.get(i)).a();
                    if ((!a.v() && ((file = a.L) == null || !file.exists())) || currentTimeMillis - a.d > 604800000) {
                        arrayList3.add(a);
                    } else {
                        arrayList4.add(a);
                        arrayList2.add(Long.valueOf(a.b));
                    }
                }
                bt3Var.c(arrayList3);
                bt3Var.f = false;
                bt3Var.e = true;
                wbb O1 = yg7.s1(bt3Var.a).O1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    vbb vbbVar = new vbb(O1, (vdb) obj2);
                    O1.c(vbbVar.K, vbbVar, O1.b, false);
                }
                ds7.f(O1.a).k(328, new Object[0]);
                return;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                bt3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    vdb a2 = ((at3) arrayList5.get(i3)).a();
                    if ((!a2.v() && ((file2 = a2.L) == null || !file2.exists())) || (!a2.g ? currentTimeMillis2 - a2.d > 604800000 : currentTimeMillis2 > a2.J)) {
                        arrayList7.add(a2);
                    } else {
                        bt3Var.b.add(a2);
                        arrayList6.add(Long.valueOf(a2.b));
                    }
                }
                bt3Var.c(arrayList7);
                bt3Var.d = false;
                bt3Var.c = true;
                ds7.f(bt3Var.a).k(331, new Object[0]);
                return;
        }
    }
}
