package defpackage;

import org.telegram.ui.ActionBar.e;
public final class zs1 implements r28 {
    public final int a;
    public final g27 b;
    public final wx1 c;
    public final wx1 d;

    public zs1(wx1 wx1Var, int i, g27 g27Var, wx1 wx1Var2) {
        this.d = wx1Var;
        this.a = i;
        this.b = g27Var;
        this.c = wx1Var2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = v28.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            cn.h3(new ys1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            v28.f(i3).n(this, i4);
        }
    }
}
