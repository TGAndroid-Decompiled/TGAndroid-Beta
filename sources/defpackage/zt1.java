package defpackage;

import org.telegram.tgnet.TLRPC;
public final class zt1 implements lg7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public zt1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(int i) {
        d31 d31Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                cv1 cv1Var = ((mu1) obj2).a;
                if (i > 0 && cv1Var.getParentActivity() != null && cv1Var.fragmentView != null) {
                    e31 b0 = e31.b0(cv1Var);
                    if (y57.J3(document)) {
                        d31Var = d31.H;
                    } else {
                        d31Var = d31.J;
                    }
                    b0.m(d31Var, i, 0, 0, cv1Var.Ca).j();
                    return;
                }
                return;
            default:
                ((int[]) obj2)[0] = i;
                ((qc2) obj).run();
                return;
        }
    }
}
