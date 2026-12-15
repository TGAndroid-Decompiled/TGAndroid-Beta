package defpackage;

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class w88 extends ul8 {
    public final u98 a;

    public w88(u98 u98Var) {
        this.a = u98Var;
    }

    @Override
    public final void A(int i) {
        n7a n7aVar;
        u98 u98Var = this.a;
        byte b = u98Var.T0;
        if (b == 1) {
            n7aVar = u98Var.k1;
        } else if (b == 4) {
            n7aVar = (n7a) u98Var.l1.get(i);
        } else if (b == 2) {
            n7aVar = u98Var.m1;
        } else if (b == 3) {
            n7aVar = u98Var.n1;
        } else {
            n7aVar = (n7a) u98Var.j1.get(i);
        }
        s98 s98Var = (s98) u98Var.o1.remove(n7aVar);
        if (s98Var == null) {
            return;
        }
        String h1 = u98.h1(n7aVar);
        byte b2 = u98Var.T0;
        String str = null;
        if (b2 == 1) {
            u98Var.k1 = null;
            str = o40.j("selfie", h1);
        } else if (b2 == 4) {
            str = o40.j("translation", h1);
        } else if (b2 == 2) {
            u98Var.m1 = null;
            str = o40.j("front", h1);
        } else if (b2 == 3) {
            u98Var.n1 = null;
            str = o40.j("reverse", h1);
        } else if (b2 == 0) {
            str = o40.j("files", h1);
        }
        if (str != null) {
            HashMap hashMap = u98Var.y1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = u98Var.z1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        u98Var.X1(u98Var.T0);
        u98Var.j0.removeView(s98Var);
    }

    @Override
    public final bm8 M(db7 db7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i >= 0) {
            u98 u98Var = this.a;
            if (i < u98Var.j0.getChildCount()) {
                s98 s98Var = (s98) u98Var.j0.getChildAt(i);
                int[] iArr = new int[2];
                s98Var.c.getLocationInWindow(iArr);
                bm8 bm8Var = new bm8();
                bm8Var.b = iArr[0];
                bm8Var.c = iArr[1];
                bm8Var.d = u98Var.j0;
                ImageReceiver imageReceiver = s98Var.c.getImageReceiver();
                bm8Var.a = imageReceiver;
                bm8Var.e = imageReceiver.p();
                return bm8Var;
            }
            return null;
        }
        return null;
    }

    @Override
    public final String c0() {
        if (this.a.T0 == 1) {
            return ki6.a0("PassportDeleteSelfieAlert", null, 2131747223, new Object[0]);
        }
        return ki6.a0("PassportDeleteScanAlert", null, 2131747225, new Object[0]);
    }
}
