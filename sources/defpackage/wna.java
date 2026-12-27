package defpackage;

import org.telegram.tgnet.TLRPC;
public final class wna implements Runnable {
    public final byte a;
    public final wpa b;
    public final TLRPC.Message c;
    public final int d;

    public wna(wpa wpaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = wpaVar;
        this.c = message;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        wpa wpaVar = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                message.send_state = 2;
                wpaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                wpaVar.c0(message.id);
                int i2 = message.id;
                if (i == 0) {
                    z = false;
                }
                wpaVar.h0(i2, z);
                return;
            default:
                message.send_state = 0;
                wpaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                return;
        }
    }
}
