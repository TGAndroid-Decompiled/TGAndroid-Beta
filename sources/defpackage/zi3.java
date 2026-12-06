package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class zi3 implements Runnable {
    public final byte a;
    public final xl3 b;
    public final TLRPC.TL_attachMenuBot c;
    public final LaunchActivity d;

    public zi3(xl3 xl3Var, TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = xl3Var;
        this.c = tL_attachMenuBot;
        this.d = launchActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        LaunchActivity launchActivity = this.d;
        TLRPC.TL_attachMenuBot tL_attachMenuBot = this.c;
        xl3 xl3Var = this.b;
        switch (b) {
            case 0:
                xl3Var.d4(tL_attachMenuBot, launchActivity);
                return;
            default:
                xl3Var.b4(tL_attachMenuBot, launchActivity);
                return;
        }
    }
}
