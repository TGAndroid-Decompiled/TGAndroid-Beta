package defpackage;

import org.telegram.tgnet.TLRPC;
public final class z72 implements g62, vd, am7 {
    public final byte a;
    public final cnc b;

    public z72(cnc cncVar, byte b) {
        this.a = b;
        this.b = cncVar;
    }

    @Override
    public final void a(String str) {
        this.b.a(str);
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new dq8(messageMedia));
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        cnc cncVar = this.b;
        switch (b) {
            case 1:
                if (cncVar != null) {
                    cncVar.a(Boolean.FALSE);
                    return;
                }
                return;
            default:
                cncVar.a(deVar.h(i, true, true));
                return;
        }
    }
}
