package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
public final class wsd implements Runnable {
    public final byte a;
    public final jud b;

    public wsd(jud judVar, byte b) {
        this.a = b;
        this.b = judVar;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        float f = 0.0f;
        jud judVar = this.b;
        switch (b) {
            case 0:
                judVar.e0 = false;
                int i2 = judVar.b0;
                int i3 = judVar.c0;
                mrd mrdVar = judVar.w;
                int i4 = judVar.n;
                if (i4 == 1) {
                    if (i3 == 0) {
                        mrdVar.c = i2;
                        ord.s1(false, false);
                    } else if (i3 == 1) {
                        mrdVar.d = i2;
                        ord.s1(true, true);
                        judVar.z0.n1();
                        judVar.a0.setHasChanges(judVar.d1(judVar.n));
                        judVar.z1(true);
                    }
                } else if (i4 == 2) {
                    if (i3 == 0) {
                        mrdVar.j = i2;
                    } else if (i3 == 1) {
                        int C0 = ord.C0(ord.ze);
                        if (i2 == 0 && C0 != 0) {
                            mrdVar.k = 4294967296L;
                        } else {
                            mrdVar.k = i2;
                        }
                    } else if (i3 == 2) {
                        int C02 = ord.C0(ord.Ae);
                        if (i2 == 0 && C02 != 0) {
                            mrdVar.l = 4294967296L;
                        } else {
                            mrdVar.l = i2;
                        }
                    } else if (i3 == 3) {
                        int C03 = ord.C0(ord.Be);
                        if (i2 == 0 && C03 != 0) {
                            mrdVar.m = 4294967296L;
                        } else {
                            mrdVar.m = i2;
                        }
                    }
                    ord.s1(true, false);
                    judVar.a0.setHasChanges(judVar.d1(judVar.n));
                    judVar.z1(true);
                } else if (i4 == 3) {
                    if (i3 == 0) {
                        mrdVar.e = i2;
                    } else if (i3 == 1) {
                        mrdVar.f = i2;
                    } else if (i3 == 2) {
                        int i5 = mrdVar.g;
                        mrdVar.g = i2;
                        if (i5 != 0) {
                            if (i2 == 0) {
                                judVar.A0.s(0);
                            }
                        } else if (i2 != 0) {
                            judVar.A0.i(0);
                            judVar.r1();
                        }
                    } else {
                        mrdVar.h = i2;
                    }
                    int i6 = judVar.c0;
                    if (i6 >= 0) {
                        judVar.P0[1].b(i6, i2);
                    }
                    ord.s1(true, true);
                    judVar.z0.n1();
                    judVar.a0.setHasChanges(judVar.d1(judVar.n));
                    judVar.z1(true);
                }
                int size = judVar.n0.size();
                for (int i7 = 0; i7 < size; i7++) {
                    ssd ssdVar = (ssd) judVar.n0.get(i7);
                    ssdVar.e(judVar.getThemedColor(ssdVar.e), false, false);
                }
                judVar.s0.n1();
                judVar.z0.n1();
                ya1 ya1Var = judVar.f0;
                if (ya1Var != null) {
                    ya1Var.invalidate();
                }
                judVar.c0 = -1;
                return;
            case 1:
                judVar.presentFragment(elb.m0(judVar.getMessagesController().O0(Long.valueOf(-judVar.O1)), true));
                return;
            case 2:
                judVar.u1.N0(false);
                boolean a = judVar.a.a();
                qj9 qj9Var = judVar.S1;
                if (a) {
                    i = qj9Var.e[0];
                } else {
                    i = 0;
                }
                qj9Var.L(i);
                qj9 qj9Var2 = judVar.S1;
                if (qj9Var2 != null) {
                    qj9Var2.start();
                }
                judVar.o1(false);
                judVar.f1();
                judVar.v1();
                if (judVar.n0 != null) {
                    for (int i8 = 0; i8 < judVar.n0.size(); i8++) {
                        ((ssd) judVar.n0.get(i8)).e(judVar.getThemedColor(((ssd) judVar.n0.get(i8)).e), false, false);
                    }
                }
                if (judVar.R1) {
                    bud budVar = judVar.u1;
                    if (budVar != null && budVar.a()) {
                        judVar.W1.setVisibility(0);
                        judVar.W1.a(judVar.s1);
                    } else {
                        judVar.W1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = judVar.U1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        judVar.U1.cancel();
                    }
                    float f2 = judVar.t1;
                    if (judVar.u1.a()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    judVar.U1 = ofFloat;
                    ofFloat.addUpdateListener(new yrb(judVar, (byte) 7));
                    judVar.U1.addListener(new otd(judVar, (byte) 5));
                    judVar.U1.setDuration(250L);
                    judVar.U1.setInterpolator(d93.f);
                    judVar.U1.start();
                    return;
                }
                return;
            default:
                if (judVar.getParentActivity() != null && judVar.getParentActivity() != null) {
                    boolean z = pxa.a;
                    SharedPreferences.Editor edit = kq7.g1().edit();
                    int i9 = pxa.Q + 1;
                    pxa.Q = i9;
                    edit.putInt("dayNightWallpaperSwitchHint", i9);
                    edit.apply();
                    os5 os5Var = new os5(7, null, judVar.getParentActivity(), true);
                    os5Var.setAlpha(0.0f);
                    os5Var.setVisibility(4);
                    os5Var.setShowingDuration(4000L);
                    judVar.p0.addView(os5Var, tzg.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (judVar.u1.a()) {
                        os5Var.setText(qo6.M0(2131746444, null));
                    } else {
                        os5Var.setText(qo6.M0(2131746443, null));
                    }
                    os5Var.b();
                    os5Var.c(judVar.T1);
                    os5Var.setExtraTranslationY(-an.M(14.0f));
                    return;
                }
                return;
        }
    }
}
