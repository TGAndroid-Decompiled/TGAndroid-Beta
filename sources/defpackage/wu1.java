package defpackage;

import org.telegram.tgnet.TLRPC;
public final class wu1 implements hh7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public wu1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(int i) {
        c41 c41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                zv1 zv1Var = ((jv1) obj2).a;
                if (i > 0 && zv1Var.getParentActivity() != null && zv1Var.fragmentView != null) {
                    d41 b0 = d41.b0(zv1Var);
                    if (s67.J3(document)) {
                        c41Var = c41.H;
                    } else {
                        c41Var = c41.J;
                    }
                    b0.m(c41Var, i, 0, 0, zv1Var.Ca).j();
                    return;
                }
                return;
            default:
                ((int[]) obj2)[0] = i;
                ((nd2) obj).run();
                return;
        }
    }
}
