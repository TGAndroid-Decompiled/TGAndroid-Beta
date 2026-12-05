package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xba implements Runnable {
    public final byte a;
    public final kea b;
    public final TLRPC.Updates c;
    public final TLRPC.Message d;
    public final boolean e;

    public xba(kea keaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = keaVar;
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
        kea keaVar = this.b;
        switch (b) {
            case 0:
                keaVar.getMessagesController().Z3(updates, false);
                pl.e3(new lca(keaVar, message, z, (byte) 1));
                return;
            default:
                keaVar.getMessagesController().Z3(updates, false);
                pl.e3(new lca(keaVar, message, z, (byte) 0));
                return;
        }
    }
}
