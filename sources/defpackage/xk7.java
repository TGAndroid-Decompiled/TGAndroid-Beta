package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xk7 implements Runnable {
    public final byte a;
    public final am7 b;
    public final TLRPC.TL_chatFull c;

    public xk7(am7 am7Var, TLRPC.TL_chatFull tL_chatFull, byte b) {
        this.a = b;
        this.b = am7Var;
        this.c = tL_chatFull;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatFull tL_chatFull = this.c;
        am7 am7Var = this.b;
        switch (b) {
            case 0:
                sv7 notificationCenter = am7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, tL_chatFull, 0, bool, bool);
                return;
            default:
                sv7 notificationCenter2 = am7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(33, tL_chatFull, 0, bool2, bool2);
                return;
        }
    }
}
