package defpackage;

import org.telegram.tgnet.TLRPC;
public final class zu1 implements ql7 {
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
        t41 t41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                yv1 yv1Var = ((kv1) obj2).a;
                if (i > 0 && yv1Var.getParentActivity() != null && yv1Var.fragmentView != null) {
                    u41 b0 = u41.b0(yv1Var);
                    if (xa7.W3(document)) {
                        t41Var = t41.K;
                    } else {
                        t41Var = t41.M;
                    }
                    b0.m(t41Var, i, 0, 0, yv1Var.Na).j();
                    return;
                }
                return;
            default:
                ((int[]) obj2)[0] = i;
                ((be2) obj).run();
                return;
        }
    }
}
