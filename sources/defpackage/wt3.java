package defpackage;

import java.io.File;
import java.util.ArrayList;
public final class wt3 implements cnc {
    public final byte a;
    public final au3 b;

    public wt3(au3 au3Var, byte b) {
        this.a = b;
        this.b = au3Var;
    }

    @Override
    public final void a(Object obj) {
        File file;
        File file2;
        byte b = this.a;
        au3 au3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    iib a = ((zt3) arrayList.get(i)).a();
                    if ((!a.v() && ((file = a.L) == null || !file.exists())) || currentTimeMillis - a.d > 604800000) {
                        arrayList3.add(a);
                    } else {
                        arrayList4.add(a);
                        arrayList2.add(Long.valueOf(a.b));
                    }
                }
                au3Var.c(arrayList3);
                au3Var.f = false;
                au3Var.e = true;
                egb O1 = oj7.s1(au3Var.a).O1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    dgb dgbVar = new dgb(O1, (iib) obj2);
                    O1.c(dgbVar.K, dgbVar, O1.b, false);
                }
                uv7.f(O1.a).k(330, new Object[0]);
                return;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                au3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    iib a2 = ((zt3) arrayList5.get(i3)).a();
                    if ((!a2.v() && ((file2 = a2.L) == null || !file2.exists())) || (!a2.g ? currentTimeMillis2 - a2.d > 604800000 : currentTimeMillis2 > a2.J)) {
                        arrayList7.add(a2);
                    } else {
                        au3Var.b.add(a2);
                        arrayList6.add(Long.valueOf(a2.b));
                    }
                }
                au3Var.c(arrayList7);
                au3Var.d = false;
                au3Var.c = true;
                uv7.f(au3Var.a).k(333, new Object[0]);
                return;
        }
    }
}
