package defpackage;

import org.telegram.tgnet.TLRPC;
public final class yj7 implements Runnable {
    public final byte a;
    public final wl7 b;
    public final TLRPC.TL_chatFull c;

    public yj7(wl7 wl7Var, TLRPC.TL_chatFull tL_chatFull, byte b) {
        this.a = b;
        this.b = wl7Var;
        this.c = tL_chatFull;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatFull tL_chatFull = this.c;
        wl7 wl7Var = this.b;
        switch (b) {
            case 0:
                ov7 notificationCenter = wl7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, tL_chatFull, 0, bool, bool);
                return;
            default:
                ov7 notificationCenter2 = wl7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(33, tL_chatFull, 0, bool2, bool2);
                return;
        }
    }
}
