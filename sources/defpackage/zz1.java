package defpackage;

import android.animation.AnimatorSet;
import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class zz1 implements Runnable {
    public final byte a;
    public final ChatActivityEnterView b;

    public zz1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final void run() {
        long j;
        long j2;
        long j3;
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                zz1 zz1Var = chatActivityEnterView.j4;
                if ((!chatActivityEnterView.N0() || !chatActivityEnterView.B()) && !e.hasSheets(chatActivityEnterView.H3) && !chatActivityEnterView.Q2 && chatActivityEnterView.I0 != null && chatActivityEnterView.c4 && !chatActivityEnterView.r3 && !an.D && !an.E) {
                    t12 t12Var = chatActivityEnterView.R3;
                    if (t12Var != null) {
                        t12Var.G0();
                    }
                    chatActivityEnterView.I0.requestFocus();
                    an.J3(chatActivityEnterView.I0);
                    an.r(zz1Var);
                    an.i3(zz1Var, 100L);
                    return;
                }
                return;
            case 1:
                fu3 fu3Var = chatActivityEnterView.B6;
                if (fu3Var != null && fu3Var.d) {
                    long j4 = fu3Var.e;
                    if (j4 == 0) {
                        j3 = 0;
                    } else {
                        long j5 = j4 + fu3Var.a;
                        if (fu3Var.C) {
                            j2 = 180;
                        } else {
                            j2 = 0;
                        }
                        j3 = j5 + j2;
                    }
                    j = j3 - SystemClock.uptimeMillis();
                } else {
                    j = 0;
                }
                if (j > 0) {
                    an.i3(this, j + 16);
                    return;
                }
                chatActivityEnterView.F6 = null;
                chatActivityEnterView.D6 = false;
                chatActivityEnterView.E6 = true;
                chatActivityEnterView.G6 = SystemClock.uptimeMillis();
                fu3 fu3Var2 = chatActivityEnterView.B6;
                if (fu3Var2 != null) {
                    fu3Var2.c();
                }
                try {
                    chatActivityEnterView.K1();
                    return;
                } finally {
                    chatActivityEnterView.E6 = false;
                    an.i3(new bz1(chatActivityEnterView, (byte) 28), 450L);
                }
            case 2:
                xz1 xz1Var = chatActivityEnterView.N0;
                if (!chatActivityEnterView.Q2 && !chatActivityEnterView.x3 && chatActivityEnterView.I0 != null && xz1Var != null) {
                    nt3 nt3Var = chatActivityEnterView.m1;
                    if (nt3Var == null || !nt3Var.s()) {
                        if (chatActivityEnterView.I0.length() != 0) {
                            if (xz1Var.getVisibility() == 0 && xz1Var.getAlpha() >= 0.99f && chatActivityEnterView.s2.getVisibility() == 0 && chatActivityEnterView.j3 == null) {
                                chatActivityEnterView.q1(xz1Var);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    int i = chatActivityEnterView.Y6 + 1;
                    chatActivityEnterView.Y6 = i;
                    if (i < 40) {
                        an.i3(this, 50L);
                        return;
                    }
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet = chatActivityEnterView.Z0;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    chatActivityEnterView.Z0.start();
                    return;
                }
                return;
        }
    }
}
