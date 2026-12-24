package defpackage;

import java.util.ArrayList;
public abstract class zmd extends Thread {
    public final tmd a;

    public zmd(String str, tmd tmdVar, int i) {
        super(str);
        this.a = tmdVar;
    }

    public abstract void a();

    @Override
    public final void run() {
        vq4 vq4Var = this.a.d;
        int i = 0;
        if (vq4Var != null) {
            ArrayList arrayList = (ArrayList) vq4Var.r();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                yf5 yf5Var = (yf5) obj;
                try {
                    try {
                        yf5Var.getClass();
                    } catch (Throwable unused) {
                        yf5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        a();
        if (vq4Var != null) {
            ArrayList arrayList2 = (ArrayList) vq4Var.r();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                yf5 yf5Var2 = (yf5) obj2;
                try {
                    try {
                        yf5Var2.getClass();
                    } catch (Throwable unused3) {
                        yf5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
