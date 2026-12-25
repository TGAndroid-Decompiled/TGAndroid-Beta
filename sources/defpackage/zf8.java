package defpackage;

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class zf8 extends ws8 {
    public final wg8 a;

    public zf8(wg8 wg8Var) {
        this.a = wg8Var;
    }

    @Override
    public final void A(int i) {
        ufa ufaVar;
        wg8 wg8Var = this.a;
        byte b = wg8Var.W0;
        if (b == 1) {
            ufaVar = wg8Var.n1;
        } else if (b == 4) {
            ufaVar = (ufa) wg8Var.o1.get(i);
        } else if (b == 2) {
            ufaVar = wg8Var.p1;
        } else if (b == 3) {
            ufaVar = wg8Var.q1;
        } else {
            ufaVar = (ufa) wg8Var.m1.get(i);
        }
        ug8 ug8Var = (ug8) wg8Var.r1.remove(ufaVar);
        if (ug8Var == null) {
            return;
        }
        String o1 = wg8.o1(ufaVar);
        byte b2 = wg8Var.W0;
        String str = null;
        if (b2 == 1) {
            wg8Var.n1 = null;
            str = y50.i("selfie", o1);
        } else if (b2 == 4) {
            str = y50.i("translation", o1);
        } else if (b2 == 2) {
            wg8Var.p1 = null;
            str = y50.i("front", o1);
        } else if (b2 == 3) {
            wg8Var.q1 = null;
            str = y50.i("reverse", o1);
        } else if (b2 == 0) {
            str = y50.i("files", o1);
        }
        if (str != null) {
            HashMap hashMap = wg8Var.B1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = wg8Var.C1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        wg8Var.e2(wg8Var.W0);
        wg8Var.m0.removeView(ug8Var);
    }

    @Override
    public final dt8 M(qh7 qh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i >= 0) {
            wg8 wg8Var = this.a;
            if (i < wg8Var.m0.getChildCount()) {
                ug8 ug8Var = (ug8) wg8Var.m0.getChildAt(i);
                int[] iArr = new int[2];
                ug8Var.c.getLocationInWindow(iArr);
                dt8 dt8Var = new dt8();
                dt8Var.b = iArr[0];
                dt8Var.c = iArr[1];
                dt8Var.d = wg8Var.m0;
                ImageReceiver imageReceiver = ug8Var.c.getImageReceiver();
                dt8Var.a = imageReceiver;
                dt8Var.e = imageReceiver.o();
                return dt8Var;
            }
            return null;
        }
        return null;
    }

    @Override
    public final String c0() {
        if (this.a.W0 == 1) {
            return uo6.a0("PassportDeleteSelfieAlert", null, 2131747146, new Object[0]);
        }
        return uo6.a0("PassportDeleteScanAlert", null, 2131747148, new Object[0]);
    }
}
