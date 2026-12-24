package defpackage;

import org.telegram.tgnet.TLRPC;
public final class wu1 implements xm7 {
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
        i41 i41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                zv1 zv1Var = ((jv1) obj2).a;
                if (i > 0 && zv1Var.getParentActivity() != null && zv1Var.fragmentView != null) {
                    j41 b0 = j41.b0(zv1Var);
                    if (fc7.T3(document)) {
                        i41Var = i41.H;
                    } else {
                        i41Var = i41.J;
                    }
                    b0.m(i41Var, i, 0, 0, zv1Var.Ia).j();
                    return;
                }
                return;
            default:
                ((int[]) obj2)[0] = i;
                ((le2) obj).run();
                return;
        }
    }
}
