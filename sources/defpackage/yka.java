package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yka extends AnimatorListenerAdapter {
    public final byte a;
    public final yma b;

    public yka(yma ymaVar, byte b) {
        this.a = b;
        this.b = ymaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yma ymaVar = this.b;
        switch (b) {
            case 0:
                ymaVar.O0 = null;
                return;
            default:
                r7 r7Var = ymaVar.q0;
                ymaVar.i1 = null;
                boolean z = ymaVar.l1;
                tla[] tlaVarArr = ymaVar.n0;
                int i = 4;
                if (z) {
                    tlaVarArr[1].setVisibility(8);
                    if (r7Var != null && !ymaVar.q()) {
                        if (ymaVar.s0()) {
                            i = 8;
                        }
                        ymaVar.setSearchItemVisibility(i);
                        ymaVar.r0 = 0.0f;
                    } else {
                        ymaVar.r0 = ymaVar.V(0.0f);
                        ymaVar.K1(0.0f);
                    }
                    ymaVar.G1(false);
                    ymaVar.A0 = (byte) 0;
                } else {
                    tla tlaVar = tlaVarArr[0];
                    tlaVarArr[0] = tlaVarArr[1];
                    tlaVarArr[1] = tlaVar;
                    tlaVar.setVisibility(8);
                    if (r7Var != null && ymaVar.A0 == 2) {
                        if (ymaVar.s0()) {
                            i = 8;
                        }
                        ymaVar.setSearchItemVisibility(i);
                    }
                    ymaVar.A0 = (byte) 0;
                    ymaVar.g1(1.0f, tlaVarArr[0].F);
                    ymaVar.S0();
                    ymaVar.q1();
                }
                ymaVar.j1 = false;
                ymaVar.B1 = false;
                ymaVar.A1 = false;
                ymaVar.setHeaderEnabled(true);
                ymaVar.L0.setEnabled(true);
                return;
        }
    }
}
