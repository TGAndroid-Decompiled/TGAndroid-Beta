package defpackage;

import org.telegram.tgnet.TLRPC;
public final class yu1 implements tj7 {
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
        b41 b41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                bw1 bw1Var = ((lv1) obj2).a;
                if (i > 0 && bw1Var.getParentActivity() != null && bw1Var.fragmentView != null) {
                    c41 b0 = c41.b0(bw1Var);
                    if (e97.K3(document)) {
                        b41Var = b41.H;
                    } else {
                        b41Var = b41.J;
                    }
                    b0.m(b41Var, i, 0, 0, bw1Var.Da).j();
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
