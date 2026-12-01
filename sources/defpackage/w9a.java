package defpackage;

import org.telegram.tgnet.TLRPC;
public final class w9a implements Runnable {
    public final byte a;
    public final kca b;
    public final TLRPC.Updates c;
    public final TLRPC.Message d;
    public final boolean e;

    public w9a(kca kcaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = kcaVar;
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
        kca kcaVar = this.b;
        switch (b) {
            case 0:
                kcaVar.getMessagesController().Y3(updates, false);
                gl.d3(new kaa(kcaVar, message, z, (byte) 1));
                return;
            default:
                kcaVar.getMessagesController().Y3(updates, false);
                gl.d3(new kaa(kcaVar, message, z, (byte) 0));
                return;
        }
    }
}
