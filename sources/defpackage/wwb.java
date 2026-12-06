package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
public final class wwb implements Runnable {
    public final byte a;
    public final jyb b;

    public wwb(jyb jybVar, byte b) {
        this.a = b;
        this.b = jybVar;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        float f = 0.0f;
        jyb jybVar = this.b;
        switch (b) {
            case 0:
                jybVar.b0 = false;
                int i2 = jybVar.Y;
                int i3 = jybVar.Z;
                qvb qvbVar = jybVar.w;
                int i4 = jybVar.n;
                if (i4 == 1) {
                    if (i3 == 0) {
                        qvbVar.c = i2;
                        svb.t1(false, false);
                    } else if (i3 == 1) {
                        qvbVar.d = i2;
                        svb.t1(true, true);
                        jybVar.w0.m1();
                        jybVar.X.setHasChanges(jybVar.V0(jybVar.n));
                        jybVar.r1(true);
                    }
                } else if (i4 == 2) {
                    if (i3 == 0) {
                        qvbVar.j = i2;
                    } else if (i3 == 1) {
                        int D0 = svb.D0(svb.Fe);
                        if (i2 == 0 && D0 != 0) {
                            qvbVar.k = 4294967296L;
                        } else {
                            qvbVar.k = i2;
                        }
                    } else if (i3 == 2) {
                        int D02 = svb.D0(svb.Ge);
                        if (i2 == 0 && D02 != 0) {
                            qvbVar.l = 4294967296L;
                        } else {
                            qvbVar.l = i2;
                        }
                    } else if (i3 == 3) {
                        int D03 = svb.D0(svb.He);
                        if (i2 == 0 && D03 != 0) {
                            qvbVar.m = 4294967296L;
                        } else {
                            qvbVar.m = i2;
                        }
                    }
                    svb.t1(true, false);
                    jybVar.X.setHasChanges(jybVar.V0(jybVar.n));
                    jybVar.r1(true);
                } else if (i4 == 3) {
                    if (i3 == 0) {
                        qvbVar.e = i2;
                    } else if (i3 == 1) {
                        qvbVar.f = i2;
                    } else if (i3 == 2) {
                        int i5 = qvbVar.g;
                        qvbVar.g = i2;
                        if (i5 != 0) {
                            if (i2 == 0) {
                                jybVar.x0.r(0);
                            }
                        } else if (i2 != 0) {
                            jybVar.x0.i(0);
                            jybVar.j1();
                        }
                    } else {
                        qvbVar.h = i2;
                    }
                    int i6 = jybVar.Z;
                    if (i6 >= 0) {
                        jybVar.M0[1].b(i6, i2);
                    }
                    svb.t1(true, true);
                    jybVar.w0.m1();
                    jybVar.X.setHasChanges(jybVar.V0(jybVar.n));
                    jybVar.r1(true);
                }
                int size = jybVar.k0.size();
                for (int i7 = 0; i7 < size; i7++) {
                    swb swbVar = (swb) jybVar.k0.get(i7);
                    swbVar.e(jybVar.getThemedColor(swbVar.e), false, false);
                }
                jybVar.p0.m1();
                jybVar.w0.m1();
                e91 e91Var = jybVar.c0;
                if (e91Var != null) {
                    e91Var.invalidate();
                }
                jybVar.Z = -1;
                return;
            case 1:
                jybVar.presentFragment(l9b.e0(jybVar.getMessagesController().M0(Long.valueOf(-jybVar.L1)), true));
                return;
            case 2:
                jybVar.r1.j(false);
                boolean b2 = jybVar.a.b();
                d99 d99Var = jybVar.P1;
                if (b2) {
                    i = d99Var.e[0];
                } else {
                    i = 0;
                }
                d99Var.L(i);
                d99 d99Var2 = jybVar.P1;
                if (d99Var2 != null) {
                    d99Var2.start();
                }
                jybVar.g1(false);
                jybVar.X0();
                jybVar.n1();
                if (jybVar.k0 != null) {
                    for (int i8 = 0; i8 < jybVar.k0.size(); i8++) {
                        ((swb) jybVar.k0.get(i8)).e(jybVar.getThemedColor(((swb) jybVar.k0.get(i8)).e), false, false);
                    }
                }
                if (jybVar.O1) {
                    byb bybVar = jybVar.r1;
                    if (bybVar != null && bybVar.b()) {
                        jybVar.T1.setVisibility(0);
                        jybVar.T1.a(jybVar.p1);
                    } else {
                        jybVar.T1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = jybVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        jybVar.R1.cancel();
                    }
                    float f2 = jybVar.q1;
                    if (jybVar.r1.b()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    jybVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new dxb(jybVar, (byte) 0));
                    jybVar.R1.addListener(new oxb(jybVar, (byte) 5));
                    jybVar.R1.setDuration(250L);
                    jybVar.R1.setInterpolator(n63.f);
                    jybVar.R1.start();
                    return;
                }
                return;
            default:
                if (jybVar.getParentActivity() != null && jybVar.getParentActivity() != null) {
                    boolean z = fma.a;
                    SharedPreferences.Editor edit = qh7.e1().edit();
                    int i9 = fma.R + 1;
                    fma.R = i9;
                    edit.putInt("dayNightWallpaperSwitchHint", i9);
                    edit.apply();
                    vk5 vk5Var = new vk5(7, null, jybVar.getParentActivity(), true);
                    vk5Var.setAlpha(0.0f);
                    vk5Var.setVisibility(4);
                    vk5Var.setShowingDuration(4000L);
                    jybVar.m0.addView(vk5Var, n0f.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (jybVar.r1.b()) {
                        vk5Var.setText(fg6.M0(2131746555, null));
                    } else {
                        vk5Var.setText(fg6.M0(2131746554, null));
                    }
                    vk5Var.b();
                    vk5Var.c(jybVar.Q1);
                    vk5Var.setExtraTranslationY(-ul.M(14.0f));
                    return;
                }
                return;
        }
    }
}
