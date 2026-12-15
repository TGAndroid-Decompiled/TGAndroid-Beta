package defpackage;

import java.util.ArrayList;
public abstract class z9d extends Thread {
    public final t9d a;

    public z9d(String str, t9d t9dVar, int i) {
        super(str);
        this.a = t9dVar;
    }

    public abstract void a();

    @Override
    public final void run() {
        vl4 vl4Var = this.a.d;
        int i = 0;
        if (vl4Var != null) {
            ArrayList arrayList = (ArrayList) vl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                x95 x95Var = (x95) obj;
                try {
                    try {
                        x95Var.getClass();
                    } catch (Throwable unused) {
                        x95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        a();
        if (vl4Var != null) {
            ArrayList arrayList2 = (ArrayList) vl4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                x95 x95Var2 = (x95) obj2;
                try {
                    try {
                        x95Var2.getClass();
                    } catch (Throwable unused3) {
                        x95Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
