package defpackage;

import org.telegram.tgnet.TLRPC;
public final class zna implements Runnable {
    public final byte a;
    public final eqa b;
    public final TLRPC.Updates c;

    public zna(eqa eqaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = eqaVar;
        this.c = updates;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        eqa eqaVar = this.b;
        switch (b) {
            case 0:
                eqaVar.getMessagesController().d4(updates, false);
                return;
            default:
                eqaVar.getMessagesController().d4(updates, false);
                return;
        }
    }
}
