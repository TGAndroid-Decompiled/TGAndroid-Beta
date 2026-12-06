package defpackage;

import org.telegram.tgnet.TLRPC;
public final class zl implements gm {
    public final byte a;
    public final jm b;

    public zl(jm jmVar, byte b) {
        this.a = b;
        this.b = jmVar;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        jm jmVar = this.b;
        switch (b) {
            case 0:
                jmVar.e = document;
                jmVar.i(false);
                return;
            default:
                jmVar.e = document;
                jmVar.i(false);
                return;
        }
    }
}
