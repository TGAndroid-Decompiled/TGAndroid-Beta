package defpackage;

import org.telegram.tgnet.TLRPC;
public final class w7a implements Runnable {
    public final byte a;
    public final jaa b;
    public final TLRPC.Updates c;
    public final TLRPC.Message d;
    public final boolean e;

    public w7a(jaa jaaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = jaaVar;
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
        jaa jaaVar = this.b;
        switch (b) {
            case 0:
                jaaVar.getMessagesController().Z3(updates, false);
                hm.c3(new k8a(jaaVar, message, z, (byte) 1));
                return;
            default:
                jaaVar.getMessagesController().Z3(updates, false);
                hm.c3(new k8a(jaaVar, message, z, (byte) 0));
                return;
        }
    }
}
