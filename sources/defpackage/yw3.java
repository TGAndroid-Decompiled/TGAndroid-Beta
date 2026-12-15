package defpackage;

import java.util.ArrayList;
public final class yw3 implements Runnable {
    public final byte a;
    public final zw3 b;

    public yw3(zw3 zw3Var, byte b) {
        this.a = b;
        this.b = zw3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        zw3 zw3Var = this.b;
        switch (b) {
            case 0:
                zw3Var.post(new yw3(zw3Var, (byte) 1));
                return;
            case 1:
                zw3Var.h();
                zw3Var.d();
                return;
            case 2:
                zw3Var.y = false;
                zw3Var.d = false;
                zw3Var.h();
                ArrayList arrayList = zw3Var.a;
                if (!arrayList.isEmpty()) {
                    ((zya) arrayList.get(0)).q = new yw3(zw3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(zw3Var.getHeight(), 2.0d) + Math.pow(zw3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((zya) obj).j(zw3Var.w, zw3Var.x, sqrt, true);
                    }
                    return;
                }
                return;
            case 3:
                zw3Var.post(new yw3(zw3Var, (byte) 4));
                return;
            default:
                zw3Var.j(false, true);
                return;
        }
    }
}
