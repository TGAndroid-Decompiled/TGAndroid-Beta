package defpackage;

import org.telegram.ui.ActionBar.e;
public final class wq2 implements rl7, ol7 {
    public final int a;
    public final long b;
    public final boolean c;
    public final uv7 d;
    public final Object e;

    public wq2(ze zeVar, e eVar, int i, long j, boolean z) {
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
        ((zm3) this.d).h4(this.a, j, (tub) this.e, z2, z);
    }

    @Override
    public final void run(long j) {
        e eVar = (e) this.e;
        ((ze) this.d).dismiss();
        if (j == 0) {
            return;
        }
        gj7.w1(this.a).d3(-j, this.b, false, this.c, new j00(eVar, j, (byte) 1));
    }

    public wq2(zm3 zm3Var, int i, tub tubVar, long j, boolean z) {
        this.d = zm3Var;
        this.a = i;
        this.e = tubVar;
        this.b = j;
        this.c = z;
    }
}
