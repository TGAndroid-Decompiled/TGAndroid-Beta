package defpackage;

import java.util.ArrayList;
public final class w04 implements Runnable {
    public final byte a;
    public final x04 b;

    public w04(x04 x04Var, byte b) {
        this.a = b;
        this.b = x04Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        x04 x04Var = this.b;
        switch (b) {
            case 0:
                x04Var.post(new w04(x04Var, (byte) 1));
                return;
            case 1:
                x04Var.h();
                x04Var.d();
                return;
            case 2:
                x04Var.y = false;
                x04Var.d = false;
                x04Var.h();
                ArrayList arrayList = x04Var.a;
                if (!arrayList.isEmpty()) {
                    ((y8b) arrayList.get(0)).q = new w04(x04Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(x04Var.getHeight(), 2.0d) + Math.pow(x04Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((y8b) obj).j(x04Var.w, x04Var.x, sqrt, true);
                    }
                    return;
                }
                return;
            case 3:
                x04Var.post(new w04(x04Var, (byte) 4));
                return;
            default:
                x04Var.j(false, true);
                return;
        }
    }
}
