package defpackage;

import org.telegram.tgnet.TLRPC;
public final class zda implements Runnable {
    public final byte a;
    public final vfa b;
    public final TLRPC.Message c;
    public final boolean d;

    public zda(vfa vfaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = vfaVar;
        this.c = message;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        vfa vfaVar = this.b;
        switch (b) {
            case 0:
                vfaVar.c0(message.id);
                vfaVar.h0(message.id, z);
                return;
            case 1:
                vfaVar.c0(message.id);
                vfaVar.h0(message.id, z);
                return;
            default:
                vfaVar.f0(message, z);
                return;
        }
    }
}
