package defpackage;

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class w30 implements Runnable {
    public final byte a;
    public final y40 b;
    public final TLRPC.TL_error c;

    public w30(y40 y40Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = y40Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        FrameLayout frameLayout;
        krd krdVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        y40 y40Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) y40Var.b;
                krdVar = y40Var.K0;
                break;
            case 1:
                frameLayout = (FrameLayout) y40Var.b;
                krdVar = y40Var.K0;
                break;
            case 2:
                frameLayout = (FrameLayout) y40Var.b;
                krdVar = y40Var.K0;
                break;
            default:
                frameLayout = (FrameLayout) y40Var.b;
                krdVar = y40Var.K0;
                break;
        }
        g19.v(frameLayout, krdVar, tL_error, false);
    }
}
