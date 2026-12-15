package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xea implements Runnable {
    public final byte a;
    public final tga b;
    public final TLRPC.Message c;
    public final int d;

    public xea(tga tgaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = tgaVar;
        this.c = message;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        tga tgaVar = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                message.send_state = 2;
                tgaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                tgaVar.c0(message.id);
                int i2 = message.id;
                if (i == 0) {
                    z = false;
                }
                tgaVar.h0(i2, z);
                return;
            default:
                message.send_state = 0;
                tgaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                return;
        }
    }
}
