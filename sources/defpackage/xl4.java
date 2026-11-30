package defpackage;

import android.view.View;
public final class xl4 {
    public final in4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public xl4(in4 in4Var) {
        this.a = in4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            in4 in4Var = this.a;
            if (!z && !this.c && !this.d && this.e) {
                View view = in4Var.a;
                xk0 xk0Var = in4Var.l;
                view.removeOnLayoutChangeListener(xk0Var);
                in4Var.a.addOnLayoutChangeListener(xk0Var);
                in4Var.c();
                this.g = System.currentTimeMillis();
                return;
            }
            gn4 gn4Var = in4Var.b;
            if (!gn4Var.e()) {
                return;
            }
            gn4Var.G = true;
            gn4Var.x.start();
            gn4Var.D.setEmpty();
        }
    }
}
