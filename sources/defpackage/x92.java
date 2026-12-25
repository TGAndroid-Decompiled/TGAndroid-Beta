package defpackage;

import org.telegram.tgnet.TLRPC;
public final class x92 implements d82, we, os7 {
    public final byte a;
    public final cxc b;

    public x92(cxc cxcVar, byte b) {
        this.a = b;
        this.b = cxcVar;
    }

    @Override
    public final void a(String str) {
        this.b.a(str);
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new hx8(messageMedia));
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        cxc cxcVar = this.b;
        switch (b) {
            case 1:
                if (cxcVar != null) {
                    cxcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            default:
                cxcVar.a(efVar.h(i, true, true));
                return;
        }
    }
}
