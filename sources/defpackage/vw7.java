package defpackage;

import java.util.ArrayList;
public final class vw7 implements Runnable {
    public final byte a;
    public final xw7 b;

    public vw7(xw7 xw7Var, byte b) {
        this.a = b;
        this.b = xw7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xw7 xw7Var = this.b;
        switch (b) {
            case 0:
                xw7Var.invalidate();
                xw7Var.b();
                return;
            default:
                ArrayList arrayList = xw7Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((j49) obj).x(true);
                }
                arrayList.clear();
                return;
        }
    }
}
