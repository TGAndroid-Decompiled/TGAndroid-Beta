package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wwa extends AnimatorListenerAdapter {
    public final byte a;
    public final x68 b;
    public final sya c;

    public wwa(sya syaVar, int i, x68 x68Var) {
        this.c = syaVar;
        this.a = i;
        this.b = x68Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3;
        sya syaVar = this.c;
        syaVar.P1();
        cxa cxaVar = syaVar.b2;
        int i4 = 8;
        byte b = this.a;
        if (b == 0) {
            i = 0;
        } else {
            i = 8;
        }
        cxaVar.setVisibility(i);
        cxa cxaVar2 = syaVar.n2;
        if (b == 1) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        cxaVar2.setVisibility(i2);
        cxa cxaVar3 = syaVar.w2;
        if (b == 2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        cxaVar3.setVisibility(i3);
        cxa cxaVar4 = syaVar.y2;
        if (b == 3) {
            i4 = 0;
        }
        cxaVar4.setVisibility(i4);
        syaVar.C2();
        syaVar.X2 = null;
        x68 x68Var = this.b;
        if (x68Var != null) {
            x68Var.run();
        }
    }
}
