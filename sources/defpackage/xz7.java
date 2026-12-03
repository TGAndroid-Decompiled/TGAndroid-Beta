package defpackage;

import java.util.ArrayList;
public final class xz7 implements Runnable {
    public final byte a;
    public final zz7 b;

    public xz7(zz7 zz7Var, byte b) {
        this.a = b;
        this.b = zz7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zz7 zz7Var = this.b;
        switch (b) {
            case 0:
                zz7Var.invalidate();
                zz7Var.b();
                return;
            default:
                ArrayList arrayList = zz7Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((l79) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}
