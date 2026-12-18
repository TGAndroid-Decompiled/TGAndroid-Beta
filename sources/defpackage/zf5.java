package defpackage;

import org.telegram.ui.Wallet.c;
public final class zf5 implements r18 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public zf5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                vf5 vf5Var = (vf5) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((int[]) obj4)[0] == 2 && cVar.A() >= vf5Var.c) {
                    runnableArr[0].run();
                    return;
                }
                return;
            default:
                v18 v18Var = (v18) obj3;
                r18[] r18VarArr = (r18[]) obj2;
                Runnable runnable = (Runnable) obj;
                if (((ce5) obj4).b() != null) {
                    v18Var.n(r18VarArr[0], 258);
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
