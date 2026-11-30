package defpackage;

import org.telegram.tgnet.TLRPC;
public final class w8a implements Runnable {
    public final byte a;
    public final kba b;
    public final TLRPC.Updates c;
    public final TLRPC.Message d;
    public final boolean e;

    public w8a(kba kbaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = kbaVar;
        this.c = updates;
        this.d = message;
        this.e = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.e;
        TLRPC.Message message = this.d;
        TLRPC.Updates updates = this.c;
        kba kbaVar = this.b;
        switch (b) {
            case 0:
                kbaVar.getMessagesController().Y3(updates, false);
                hl.d3(new k9a(kbaVar, message, z, (byte) 1));
                return;
            default:
                kbaVar.getMessagesController().Y3(updates, false);
                hl.d3(new k9a(kbaVar, message, z, (byte) 0));
                return;
        }
    }
}
