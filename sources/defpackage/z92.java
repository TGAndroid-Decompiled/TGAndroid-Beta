package defpackage;

import org.telegram.tgnet.TLRPC;
public final class z92 implements f82, we, ct7 {
    public final byte a;
    public final kyc b;

    public z92(kyc kycVar, byte b) {
        this.a = b;
        this.b = kycVar;
    }

    @Override
    public final void a(String str) {
        this.b.a(str);
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new hy8(messageMedia));
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        kyc kycVar = this.b;
        switch (b) {
            case 1:
                if (kycVar != null) {
                    kycVar.a(Boolean.FALSE);
                    return;
                }
                return;
            default:
                kycVar.a(efVar.h(i, true, true));
                return;
        }
    }
}
