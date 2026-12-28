package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
public final class y7a implements Runnable {
    public final byte a;
    public final v9a b;

    public y7a(v9a v9aVar, byte b) {
        this.a = b;
        this.b = v9aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v9a v9aVar = this.b;
        switch (b) {
            case 0:
                v9aVar.getClass();
                HashSet hashSet = ep5.a;
                ny2 ny2Var = xt5.z().p;
                if (((CountDownLatch) ny2Var.c) == null) {
                    ny2Var.c = new CountDownLatch(1);
                }
                ep5.b = true;
                ep5.e = false;
                ep5.g = false;
                nm.i3(new y7a(v9aVar, (byte) 2), 0L);
                return;
            case 1:
                ArrayList arrayList = v9aVar.F1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = v9aVar.G1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = v9aVar.I1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                v9aVar.u0.E(true);
                return;
            case 2:
                v9aVar.Z1.start();
                return;
            case 3:
                v9aVar.A(true, true, true);
                return;
            default:
                yv7 e = yv7.e();
                y7a y7aVar = v9aVar.W1;
                e.e.remove(y7aVar);
                yv7.e().d(y7aVar);
                return;
        }
    }
}
