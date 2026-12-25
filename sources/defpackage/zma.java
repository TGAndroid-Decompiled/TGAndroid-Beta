package defpackage;

import org.telegram.tgnet.TLRPC;
public final class zma implements Runnable {
    public final byte a;
    public final epa b;
    public final TLRPC.Updates c;

    public zma(epa epaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = epaVar;
        this.c = updates;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        epa epaVar = this.b;
        switch (b) {
            case 0:
                epaVar.getMessagesController().e4(updates, false);
                return;
            default:
                epaVar.getMessagesController().e4(updates, false);
                return;
        }
    }
}
