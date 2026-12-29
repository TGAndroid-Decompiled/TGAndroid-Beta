package defpackage;

import org.telegram.tgnet.TLRPC;
public final class yga implements Runnable {
    public final byte a;
    public final oha b;
    public final y1d c;
    public final TLRPC.Message d;
    public final boolean e;

    public yga(oha ohaVar, y1d y1dVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = ohaVar;
        this.c = y1dVar;
        this.d = message;
        this.e = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.e;
        TLRPC.Message message = this.d;
        y1d y1dVar = this.c;
        oha ohaVar = this.b;
        switch (b) {
            case 0:
                ohaVar.getMessagesController().d4(y1dVar, false);
                nm.h3(new sfa(ohaVar, message, z, (byte) 0));
                return;
            default:
                ohaVar.getMessagesController().d4(y1dVar, false);
                nm.h3(new sfa(ohaVar, message, z, (byte) 1));
                return;
        }
    }
}
