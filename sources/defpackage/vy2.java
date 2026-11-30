package defpackage;

import android.view.View;
import android.view.WindowInsets;
public final class vy2 implements pr4, it7 {
    public final az2 a;

    public vy2(az2 az2Var) {
        this.a = az2Var;
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        boolean z;
        WindowInsets g = i5dVar.g();
        az2 az2Var = this.a;
        az2Var.q0(g);
        fm0 fm0Var = az2Var.T1;
        if (i5dVar.a.f(8).d > 0) {
            z = true;
        } else {
            z = false;
        }
        fm0Var.a(z, true);
        return i5d.b;
    }

    @Override
    public final void a(int i) {
        int min = Math.min(i, gl.M(144.0f));
        if (i > 0) {
            min -= gl.M(8.0f);
        }
        az2 az2Var = this.a;
        if (az2Var.g2 != min) {
            az2Var.g2 = min;
            az2Var.S1.a(min);
            az2Var.c2.postOnAnimation(new ee2(az2Var, (byte) 18));
        }
    }
}
