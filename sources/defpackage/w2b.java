package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class w2b extends AnimatorListenerAdapter {
    public final byte a;
    public final f18 b;
    public final v4b c;

    public w2b(v4b v4bVar, int i, f18 f18Var) {
        this.c = v4bVar;
        this.a = i;
        this.b = f18Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3;
        v4b v4bVar = this.c;
        v4bVar.O1();
        e3b e3bVar = v4bVar.a2;
        int i4 = 8;
        byte b = this.a;
        if (b == 0) {
            i = 0;
        } else {
            i = 8;
        }
        e3bVar.setVisibility(i);
        e3b e3bVar2 = v4bVar.p2;
        if (b == 1) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        e3bVar2.setVisibility(i2);
        e3b e3bVar3 = v4bVar.y2;
        if (b == 2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        e3bVar3.setVisibility(i3);
        e3b e3bVar4 = v4bVar.A2;
        if (b == 3) {
            i4 = 0;
        }
        e3bVar4.setVisibility(i4);
        v4bVar.F2();
        v4bVar.d3 = null;
        f18 f18Var = this.b;
        if (f18Var != null) {
            f18Var.run();
        }
    }
}
