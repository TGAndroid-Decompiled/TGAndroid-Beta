package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xua implements qhe {
    public final byte a;
    public final pw0 b;
    public final TLRPC.Document c;

    public xua(pw0 pw0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = pw0Var;
        this.c = document;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.Document document = this.c;
        pw0 pw0Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                pw0Var.a(str, document);
                return;
            default:
                pw0Var.a(str, document);
                return;
        }
    }
}
