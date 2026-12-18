package defpackage;

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class x20 implements Runnable {
    public final byte a;
    public final z30 b;
    public final TLRPC.TL_error c;

    public x20(z30 z30Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = z30Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        FrameLayout frameLayout;
        f6c f6cVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        z30 z30Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) z30Var.b;
                f6cVar = z30Var.K0;
                break;
            case 1:
                frameLayout = (FrameLayout) z30Var.b;
                f6cVar = z30Var.K0;
                break;
            case 2:
                frameLayout = (FrameLayout) z30Var.b;
                f6cVar = z30Var.K0;
                break;
            default:
                frameLayout = (FrameLayout) z30Var.b;
                f6cVar = z30Var.K0;
                break;
        }
        wz8.v(frameLayout, f6cVar, tL_error, false);
    }
}
