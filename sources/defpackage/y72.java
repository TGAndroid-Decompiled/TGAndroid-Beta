package defpackage;

import org.telegram.tgnet.TLRPC;
public final class y72 implements f62, td, ek7 {
    public final byte a;
    public final mkc b;

    public y72(mkc mkcVar, byte b) {
        this.a = b;
        this.b = mkcVar;
    }

    @Override
    public final void a(String str) {
        this.b.a(str);
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new ao8(messageMedia));
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        mkc mkcVar = this.b;
        switch (b) {
            case 1:
                if (mkcVar != null) {
                    mkcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            default:
                mkcVar.a(wdVar.j(i, true, true));
                return;
        }
    }
}
