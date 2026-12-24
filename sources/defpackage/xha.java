package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xha implements Runnable {
    public final byte a;
    public final pia b;
    public final TLRPC.Updates c;
    public final TLRPC.Message d;
    public final boolean e;

    public xha(pia piaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = piaVar;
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
        pia piaVar = this.b;
        switch (b) {
            case 0:
                piaVar.getMessagesController().b4(updates, false);
                bm.g3(new sga(piaVar, message, z, (byte) 1));
                return;
            default:
                piaVar.getMessagesController().b4(updates, false);
                bm.g3(new sga(piaVar, message, z, (byte) 0));
                return;
        }
    }
}
