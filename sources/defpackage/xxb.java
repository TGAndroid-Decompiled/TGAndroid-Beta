package defpackage;

import android.os.SystemClock;
public final class xxb {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final kc0 e;

    public xxb(kc0 kc0Var, int i) {
        this.e = kc0Var;
        this.a = i;
    }

    public final void a() {
        kc0 kc0Var = this.e;
        h1c h1cVar = (h1c) kc0Var.f;
        ae4 ae4Var = (ae4) kc0Var.a;
        int v0 = ae4Var.v0();
        if (ae4Var.s() && ae4Var.h() != 1 && ae4Var.h() != 4 && v0 != 0 && v0 != 1) {
            ((f1c) kc0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.c;
            int i = this.a;
            if (z && this.b == v0) {
                if (elapsedRealtime - this.d >= i) {
                    ((ud4) kc0Var.c).a.w1(new jd4(2, new yxb(4, i), 1003));
                    return;
                }
                return;
            }
            this.c = true;
            this.d = elapsedRealtime;
            this.b = v0;
            h1cVar.i(4);
            h1cVar.k(4, i);
            return;
        }
        if (this.c) {
            h1cVar.i(4);
        }
        this.c = false;
    }
}
