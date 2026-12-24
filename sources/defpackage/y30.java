package defpackage;

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class y30 implements Runnable {
    public final byte a;
    public final a50 b;
    public final TLRPC.TL_error c;

    public y30(a50 a50Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = a50Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        FrameLayout frameLayout;
        h8c h8cVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        a50 a50Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) a50Var.b;
                h8cVar = a50Var.K0;
                break;
            case 1:
                frameLayout = (FrameLayout) a50Var.b;
                h8cVar = a50Var.K0;
                break;
            case 2:
                frameLayout = (FrameLayout) a50Var.b;
                h8cVar = a50Var.K0;
                break;
            default:
                frameLayout = (FrameLayout) a50Var.b;
                h8cVar = a50Var.K0;
                break;
        }
        j19.v(frameLayout, h8cVar, tL_error, false);
    }
}
