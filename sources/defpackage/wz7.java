package defpackage;

import java.util.ArrayList;
public final class wz7 implements Runnable {
    public final byte a;
    public final yz7 b;

    public wz7(yz7 yz7Var, byte b) {
        this.a = b;
        this.b = yz7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yz7 yz7Var = this.b;
        switch (b) {
            case 0:
                yz7Var.invalidate();
                yz7Var.b();
                return;
            default:
                ArrayList arrayList = yz7Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((k79) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}
