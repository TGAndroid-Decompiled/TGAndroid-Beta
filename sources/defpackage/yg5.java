package defpackage;

import org.telegram.ui.Wallet.c;
public final class yg5 implements a38 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public yg5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj3;
                vg5 vg5Var = (vg5) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((int[]) obj4)[0] == 2 && cVar.C() >= vg5Var.c) {
                    runnableArr[0].run();
                    return;
                }
                return;
            default:
                e38 e38Var = (e38) obj3;
                a38[] a38VarArr = (a38[]) obj2;
                Runnable runnable = (Runnable) obj;
                if (((df5) obj4).d() != null) {
                    e38Var.n(a38VarArr[0], 262);
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
