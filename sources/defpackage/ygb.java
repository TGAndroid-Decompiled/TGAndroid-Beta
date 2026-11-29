package defpackage;

import android.os.SystemClock;
public final class ygb {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final qa0 e;

    public ygb(qa0 qa0Var, int i) {
        this.e = qa0Var;
        this.a = i;
    }

    public final void a() {
        qa0 qa0Var = this.e;
        xjb xjbVar = (xjb) qa0Var.f;
        v74 v74Var = (v74) qa0Var.a;
        int v0 = v74Var.v0();
        if (v74Var.s() && v74Var.h() != 1 && v74Var.h() != 4 && v0 != 0 && v0 != 1) {
            ((vjb) qa0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.c;
            int i = this.a;
            if (z && this.b == v0) {
                if (elapsedRealtime - this.d >= i) {
                    ((q74) qa0Var.c).a.t1(new i74(2, new zgb(4, i), 1003));
                    return;
                }
                return;
            }
            this.c = true;
            this.d = elapsedRealtime;
            this.b = v0;
            xjbVar.g(4);
            xjbVar.a.sendEmptyMessageDelayed(4, i);
            return;
        }
        if (this.c) {
            xjbVar.g(4);
        }
        this.c = false;
    }
}
