package defpackage;

import org.telegram.tgnet.TLRPC;
public final class wca implements Runnable {
    public final byte a;
    public final vea b;
    public final TLRPC.Message c;
    public final boolean d;

    public wca(vea veaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = veaVar;
        this.c = message;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        vea veaVar = this.b;
        switch (b) {
            case 0:
                veaVar.c0(message.id);
                veaVar.h0(message.id, z);
                return;
            case 1:
                veaVar.c0(message.id);
                veaVar.h0(message.id, z);
                return;
            default:
                veaVar.f0(message, z);
                return;
        }
    }
}
