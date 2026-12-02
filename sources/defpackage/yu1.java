package defpackage;

import org.telegram.tgnet.TLRPC;
public final class yu1 implements ij7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public yu1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(int i) {
        a41 a41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                bw1 bw1Var = ((lv1) obj2).a;
                if (i > 0 && bw1Var.getParentActivity() != null && bw1Var.fragmentView != null) {
                    b41 b0 = b41.b0(bw1Var);
                    if (t87.J3(document)) {
                        a41Var = a41.H;
                    } else {
                        a41Var = a41.J;
                    }
                    b0.m(a41Var, i, 0, 0, bw1Var.Da).j();
                    return;
                }
                return;
            default:
                ((int[]) obj2)[0] = i;
                ((xd2) obj).run();
                return;
        }
    }
}
