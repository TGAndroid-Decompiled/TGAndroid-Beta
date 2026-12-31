package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xfa implements yjf {
    public final byte a;
    public final ev0 b;
    public final TLRPC.Document c;

    public xfa(ev0 ev0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = ev0Var;
        this.c = document;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.Document document = this.c;
        ev0 ev0Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                ev0Var.a(str, document);
                return;
            default:
                ev0Var.a(str, document);
                return;
        }
    }
}
