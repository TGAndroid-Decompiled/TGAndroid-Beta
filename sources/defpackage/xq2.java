package defpackage;

import org.telegram.ui.ActionBar.e;
public final class xq2 implements wm7, tm7 {
    public final int a;
    public final long b;
    public final boolean c;
    public final ax7 d;
    public final Object e;

    public xq2(ze zeVar, e eVar, int i, long j, boolean z) {
        this.d = zeVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override
    public final void n(boolean z) {
        long j = this.b;
        boolean z2 = this.c;
        ((an3) this.d).h4(this.a, j, (bxb) this.e, z2, z);
    }

    @Override
    public final void run(long j) {
        e eVar = (e) this.e;
        ((ze) this.d).dismiss();
        if (j == 0) {
            return;
        }
        mk7.w1(this.a).b3(-j, this.b, false, this.c, new j00(eVar, j, (byte) 1));
    }

    public xq2(an3 an3Var, int i, bxb bxbVar, long j, boolean z) {
        this.d = an3Var;
        this.a = i;
        this.e = bxbVar;
        this.b = j;
        this.c = z;
    }
}
