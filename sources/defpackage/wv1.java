package defpackage;

import org.telegram.tgnet.TLRPC;
public final class wv1 implements lr7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public wv1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(int i) {
        c51 c51Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                zw1 zw1Var = ((jw1) obj2).a;
                if (i > 0 && zw1Var.getParentActivity() != null && zw1Var.fragmentView != null) {
                    d51 b0 = d51.b0(zw1Var);
                    if (ug7.O3(document)) {
                        c51Var = c51.K;
                    } else {
                        c51Var = c51.M;
                    }
                    b0.m(c51Var, i, 0, 0, zw1Var.Ka).j();
                    return;
                }
                return;
            default:
                ((int[]) obj2)[0] = i;
                ((of2) obj).run();
                return;
        }
    }
}
