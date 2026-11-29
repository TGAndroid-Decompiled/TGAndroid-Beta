package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zja extends AnimatorListenerAdapter {
    public final byte a;
    public final zla b;

    public zja(zla zlaVar, byte b) {
        this.a = b;
        this.b = zlaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zla zlaVar = this.b;
        switch (b) {
            case 0:
                zlaVar.O0 = null;
                return;
            default:
                r7 r7Var = zlaVar.q0;
                zlaVar.i1 = null;
                boolean z = zlaVar.l1;
                uka[] ukaVarArr = zlaVar.n0;
                int i = 4;
                if (z) {
                    ukaVarArr[1].setVisibility(8);
                    if (r7Var != null && !zlaVar.q()) {
                        if (zlaVar.s0()) {
                            i = 8;
                        }
                        zlaVar.setSearchItemVisibility(i);
                        zlaVar.r0 = 0.0f;
                    } else {
                        zlaVar.r0 = zlaVar.V(0.0f);
                        zlaVar.K1(0.0f);
                    }
                    zlaVar.G1(false);
                    zlaVar.A0 = (byte) 0;
                } else {
                    uka ukaVar = ukaVarArr[0];
                    ukaVarArr[0] = ukaVarArr[1];
                    ukaVarArr[1] = ukaVar;
                    ukaVar.setVisibility(8);
                    if (r7Var != null && zlaVar.A0 == 2) {
                        if (zlaVar.s0()) {
                            i = 8;
                        }
                        zlaVar.setSearchItemVisibility(i);
                    }
                    zlaVar.A0 = (byte) 0;
                    zlaVar.g1(1.0f, ukaVarArr[0].F);
                    zlaVar.S0();
                    zlaVar.q1();
                }
                zlaVar.j1 = false;
                zlaVar.B1 = false;
                zlaVar.A1 = false;
                zlaVar.setHeaderEnabled(true);
                zlaVar.L0.setEnabled(true);
                return;
        }
    }
}
