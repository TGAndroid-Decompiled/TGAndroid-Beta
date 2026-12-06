package defpackage;

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class z5b extends qj8 {
    public final gf0 a;
    public final LinearLayout b;
    public final long c;

    public z5b(gf0 gf0Var, LinearLayout linearLayout, long j) {
        this.a = gf0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        gf0 gf0Var = this.a;
        ImageReceiver imageReceiver = gf0Var.getImageReceiver();
        int[] iArr = new int[2];
        gf0Var.getLocationInWindow(iArr);
        xj8 xj8Var = new xj8();
        xj8Var.b = iArr[0];
        xj8Var.c = iArr[1];
        xj8Var.d = this.b;
        xj8Var.m = null;
        xj8Var.a = imageReceiver;
        if (z) {
            xj8Var.e = imageReceiver.p();
        }
        xj8Var.h = imageReceiver.z();
        xj8Var.f = this.c;
        xj8Var.j = 0;
        xj8Var.i = 0;
        return xj8Var;
    }
}
