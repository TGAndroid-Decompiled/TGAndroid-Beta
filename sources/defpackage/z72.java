package defpackage;

import org.telegram.tgnet.TLRPC;
public final class z72 implements g62, vd, ul7 {
    public final byte a;
    public final qmc b;

    public z72(qmc qmcVar, byte b) {
        this.a = b;
        this.b = qmcVar;
    }

    @Override
    public final void a(String str) {
        this.b.a(str);
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new xp8(messageMedia));
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        qmc qmcVar = this.b;
        switch (b) {
            case 1:
                if (qmcVar != null) {
                    qmcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            default:
                qmcVar.a(deVar.h(i, true, true));
                return;
        }
    }
}
