package defpackage;

import org.telegram.tgnet.TLRPC;
public final class zu1 implements ij7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public zu1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(int i) {
        b41 b41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                cw1 cw1Var = ((mv1) obj2).a;
                if (i > 0 && cw1Var.getParentActivity() != null && cw1Var.fragmentView != null) {
                    c41 b0 = c41.b0(cw1Var);
                    if (u87.K3(document)) {
                        b41Var = b41.H;
                    } else {
                        b41Var = b41.J;
                    }
                    b0.m(b41Var, i, 0, 0, cw1Var.Da).j();
                    return;
                }
                return;
            default:
                ((int[]) obj2)[0] = i;
                ((yd2) obj).run();
                return;
        }
    }
}
