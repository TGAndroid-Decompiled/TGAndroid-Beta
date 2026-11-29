package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vva extends AnimatorListenerAdapter {
    public final byte a;
    public final z58 b;
    public final sxa c;

    public vva(sxa sxaVar, int i, z58 z58Var) {
        this.c = sxaVar;
        this.a = i;
        this.b = z58Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3;
        sxa sxaVar = this.c;
        sxaVar.P1();
        bwa bwaVar = sxaVar.b2;
        int i4 = 8;
        byte b = this.a;
        if (b == 0) {
            i = 0;
        } else {
            i = 8;
        }
        bwaVar.setVisibility(i);
        bwa bwaVar2 = sxaVar.n2;
        if (b == 1) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        bwaVar2.setVisibility(i2);
        bwa bwaVar3 = sxaVar.w2;
        if (b == 2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        bwaVar3.setVisibility(i3);
        bwa bwaVar4 = sxaVar.y2;
        if (b == 3) {
            i4 = 0;
        }
        bwaVar4.setVisibility(i4);
        sxaVar.C2();
        sxaVar.X2 = null;
        z58 z58Var = this.b;
        if (z58Var != null) {
            z58Var.run();
        }
    }
}
