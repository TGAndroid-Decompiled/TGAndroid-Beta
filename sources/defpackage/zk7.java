package defpackage;

import org.telegram.tgnet.TLRPC;
public final class zk7 implements Runnable {
    public final byte a;
    public final cm7 b;
    public final TLRPC.TL_chatFull c;

    public zk7(cm7 cm7Var, TLRPC.TL_chatFull tL_chatFull, byte b) {
        this.a = b;
        this.b = cm7Var;
        this.c = tL_chatFull;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatFull tL_chatFull = this.c;
        cm7 cm7Var = this.b;
        switch (b) {
            case 0:
                uv7 notificationCenter = cm7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, tL_chatFull, 0, bool, bool);
                return;
            default:
                uv7 notificationCenter2 = cm7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(33, tL_chatFull, 0, bool2, bool2);
                return;
        }
    }
}
