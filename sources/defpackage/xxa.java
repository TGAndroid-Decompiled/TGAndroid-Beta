package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xxa extends AnimatorListenerAdapter {
    public final byte a;
    public final x78 b;
    public final tza c;

    public xxa(tza tzaVar, int i, x78 x78Var) {
        this.c = tzaVar;
        this.a = i;
        this.b = x78Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3;
        tza tzaVar = this.c;
        tzaVar.J1();
        dya dyaVar = tzaVar.X1;
        int i4 = 8;
        byte b = this.a;
        if (b == 0) {
            i = 0;
        } else {
            i = 8;
        }
        dyaVar.setVisibility(i);
        dya dyaVar2 = tzaVar.j2;
        if (b == 1) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        dyaVar2.setVisibility(i2);
        dya dyaVar3 = tzaVar.s2;
        if (b == 2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        dyaVar3.setVisibility(i3);
        dya dyaVar4 = tzaVar.u2;
        if (b == 3) {
            i4 = 0;
        }
        dyaVar4.setVisibility(i4);
        tzaVar.w2();
        tzaVar.T2 = null;
        x78 x78Var = this.b;
        if (x78Var != null) {
            x78Var.run();
        }
    }
}
