package defpackage;

import org.telegram.tgnet.TLRPC;
public final class z9a implements Runnable {
    public final byte a;
    public final nca b;
    public final TLRPC.Updates c;
    public final TLRPC.Message d;
    public final boolean e;

    public z9a(nca ncaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = ncaVar;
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
        nca ncaVar = this.b;
        switch (b) {
            case 0:
                ncaVar.getMessagesController().Y3(updates, false);
                gl.d3(new naa(ncaVar, message, z, (byte) 1));
                return;
            default:
                ncaVar.getMessagesController().Y3(updates, false);
                gl.d3(new naa(ncaVar, message, z, (byte) 0));
                return;
        }
    }
}
