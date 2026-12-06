package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class xv1 extends p7 {
    public float a;
    public final gw1 b;

    public xv1(gw1 gw1Var) {
        this.b = gw1Var;
    }

    @Override
    public final boolean a() {
        if (this.b.J3 == null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b() {
        gw1 gw1Var;
        gw1 gw1Var2 = this.b;
        if (!gw1Var2.Fd.f) {
            if (gw1Var2.J3 != null && gw1Var2.E1 != null) {
                View currentView = gw1Var2.F1.getCurrentView();
                if (currentView instanceof ow1) {
                    gw1Var = ((ow1) currentView).a;
                } else {
                    gw1Var = gw1Var2;
                }
                if (!gw1Var.Dd.f) {
                    gw1Var.oc(true);
                    return false;
                }
                int currentPosition = gw1Var2.E1.a.getCurrentPosition();
                byte b = gw1Var2.G1;
                if (currentPosition != b) {
                    gw1Var2.E1.a.e(b, b);
                    return false;
                }
            } else if (gw1Var2.Dd.f) {
                gw1Var2.oc(false);
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean d() {
        return this.b.C3;
    }

    @Override
    public final void f() {
        int i;
        gw1 gw1Var = this.b;
        gw1Var.c6();
        if (gw1Var.D3 == null && gw1Var.E3 == null) {
            if (gw1Var.C3) {
                gw1Var.X1.getAdapter().U(null, 0, null, false, true);
                gw1Var.C3 = false;
                gw1Var.k0.P("", true);
            }
            t7 t7Var = gw1Var.k0;
            if (gw1Var.i8()) {
                i = 2131745541;
            } else {
                i = 2131745509;
            }
            t7Var.setSearchFieldHint(fg6.M0(i, null));
            gw1Var.h3.setVisibility(0);
            ImageView imageView = gw1Var.i3;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            gw1Var.D3 = null;
            gw1Var.E3 = null;
            return;
        }
        ImageView imageView2 = gw1Var.i3;
        if (imageView2 != null) {
            imageView2.callOnClick();
        }
    }

    @Override
    public final void h() {
        int i;
        int i2;
        int i3;
        k97 k97Var;
        TLRPC.Chat chat;
        gw1 gw1Var = this.b;
        gw1Var.H3 = false;
        gw1Var.fd();
        gw1Var.sd();
        ImageView imageView = gw1Var.h3;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = gw1Var.i3;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (gw1Var.C3) {
            gw1Var.X1.getAdapter().U(null, 0, null, false, true);
            gw1Var.C3 = false;
        }
        gw1Var.X1.setReversed(false);
        gw1Var.X1.getAdapter().l0 = false;
        gw1Var.y5();
        gw1Var.D3 = null;
        gw1Var.E3 = null;
        gw1Var.J3 = null;
        t7 t7Var = gw1Var.k0;
        if (gw1Var.i8()) {
            i = 2131745541;
        } else {
            i = 2131745509;
        }
        t7Var.setSearchFieldHint(fg6.M0(i, null));
        gw1Var.k0.setSearchFieldCaption(null);
        gw1Var.Ed.a(false, true);
        gw1Var.Fd.a(false, true);
        if (gw1Var.a0.K0() && TextUtils.isEmpty(gw1Var.a0.getSlowModeTimer()) && (((chat = gw1Var.e) == null || se2.q(chat)) && !gw1Var.f8())) {
            t7 t7Var2 = gw1Var.j0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            r6 r6Var = gw1Var.g0;
            if (r6Var != null) {
                r6Var.e(0);
            }
            ts2 ts2Var = gw1Var.f0;
            if (ts2Var != null) {
                ts2Var.b(true);
            }
            t7 t7Var3 = gw1Var.p0;
            if (t7Var3 != null && gw1Var.ja) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = gw1Var.q0;
            if (r6Var2 != null && gw1Var.ka) {
                r6Var2.e(8);
            }
            t7 t7Var4 = gw1Var.l0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
            t7 t7Var5 = gw1Var.m0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(8);
            }
        } else {
            t7 t7Var6 = gw1Var.j0;
            if (t7Var6 != null) {
                t7Var6.setVisibility(0);
            }
            r6 r6Var3 = gw1Var.q0;
            if (r6Var3 != null && gw1Var.ka) {
                r6Var3.e(0);
            }
            t7 t7Var7 = gw1Var.l0;
            if (t7Var7 != null) {
                t7Var7.setVisibility(0);
            }
            t7 t7Var8 = gw1Var.p0;
            if (t7Var8 != null && gw1Var.ja) {
                t7Var8.setVisibility(0);
            }
            r6 r6Var4 = gw1Var.g0;
            if (r6Var4 != null) {
                r6Var4.e(8);
            }
            ts2 ts2Var2 = gw1Var.f0;
            if (ts2Var2 != null) {
                ts2Var2.b(false);
            }
        }
        if (gw1Var.F1 != null) {
            if (gw1Var.E1.a.getCurrentPosition() != 0) {
                gw1Var.E1.a.e(0, 0);
                gw1Var.H1 = true;
            } else {
                gw1Var.F1.h.clear();
            }
        }
        int i4 = gw1Var.g4;
        if (i4 == 3 || i4 == 8 || ((gw1Var.s4 == 0 && !ijc.B(gw1Var.f)) || ((k97Var = gw1Var.m4) != null && k97Var.N1() < 10))) {
            gw1Var.k0.setVisibility(8);
        }
        gw1Var.r0 = false;
        gw1Var.Fd();
        yw6 mediaDataController = gw1Var.getMediaDataController();
        mediaDataController.Z0.clear();
        mediaDataController.a1.clear();
        mediaDataController.b1.clear();
        if (gw1Var.d4 == 3) {
            i3 = ((e) gw1Var).currentAccount;
            mj5.a(i3).b(3).a();
        } else {
            i2 = ((e) gw1Var).currentAccount;
            mj5 a = mj5.a(i2);
            a.b.a();
            a.c.a();
        }
        uh7 uh7Var = gw1Var.b4;
        if (uh7Var != null) {
            uh7Var.f();
        }
        gw1Var.db();
        gw1Var.Qc(false);
        gw1Var.id(0, true);
        gw1Var.Id(false);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 0.0f);
        ofFloat.addUpdateListener(new wv1(this, (byte) 2));
        ofFloat.setInterpolator(n63.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        gw1Var.Dd.a(false, true);
        gw1Var.rd();
        gw1Var.F3 = null;
        gw1Var.sd();
        gw1Var.fd();
        ft1 ft1Var = gw1Var.D1;
        if (ft1Var != null) {
            ft1Var.d.N(new i62((byte) 2));
            ft1Var.h = 0L;
            gw1Var.D1.g(false);
        }
        qs1 qs1Var = gw1Var.E1;
        if (qs1Var != null) {
            qs1Var.b(false);
        }
        gw1Var.Kb(false);
    }

    @Override
    public final void i() {
        qs1 qs1Var;
        int i;
        gw1 gw1Var = this.b;
        boolean z = true;
        gw1Var.H3 = true;
        gw1Var.fd();
        gw1Var.sd();
        if (((gw1Var.s4 != 0 && gw1Var.g4 != 3) || ijc.B(gw1Var.f)) && !gw1Var.hd) {
            gw1Var.Ba(null);
        }
        if (gw1Var.k5) {
            gw1Var.saveKeyboardPositionBeforeTransition();
            if (!gw1Var.ob) {
                Activity parentActivity = gw1Var.getParentActivity();
                i = ((e) gw1Var).classGuid;
                ul.X2(parentActivity, i);
            }
            ul.f3(new hp1(this, (byte) 12), 500L);
            uk5 uk5Var = gw1Var.v2;
            if (uk5Var != null) {
                uk5Var.f(true);
            }
            uk5 uk5Var2 = gw1Var.x2;
            if (uk5Var2 != null) {
                uk5Var2.f(true);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
        ofFloat.addUpdateListener(new wv1(this, (byte) 1));
        ofFloat.setInterpolator(n63.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        ft1 ft1Var = gw1Var.D1;
        if (ft1Var != null) {
            if (gw1Var.ob || !ft1Var.a() || gw1Var.J3 != null) {
                z = false;
            }
            ft1Var.g(z);
        }
        if (gw1Var.J3 != null && (qs1Var = gw1Var.E1) != null) {
            int currentPosition = qs1Var.a.getCurrentPosition();
            byte b = gw1Var.G1;
            if (currentPosition != b) {
                gw1Var.E1.a.e(b, b);
            }
        }
    }

    @Override
    public final void j(xk4 xk4Var) {
        gw1 gw1Var = this.b;
        ft1 ft1Var = gw1Var.D1;
        if (ft1Var != null) {
            ft1Var.d.N(new i62((byte) 2));
            ft1Var.h = 0L;
        }
        gw1Var.F3 = null;
        gw1Var.sd();
        gw1Var.fd();
        gw1Var.Kb(false);
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        nvb nvbVar;
        gw1 gw1Var = this.b;
        boolean z = false;
        gw1Var.pd(0, 0, -1);
        if (editTextBoldCursor != null) {
            str = editTextBoldCursor.getText().toString();
        } else {
            str = gw1Var.I3;
        }
        gw1Var.I3 = str;
        if (!TextUtils.isEmpty(str) && (gw1Var.I3.startsWith("$") || gw1Var.I3.startsWith("#"))) {
            gw1Var.d6();
            if (gw1Var.I3.contains("@")) {
                String str2 = gw1Var.I3;
                nvbVar = ((e) gw1Var).resourceProvider;
                gw1Var.presentFragment(new dj5(str2, nvbVar));
                return;
            }
            if (gw1Var.J3 == null) {
                gw1Var.J3 = gw1Var.I3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
                ofFloat.addUpdateListener(new wv1(this, (byte) 0));
                ofFloat.setInterpolator(n63.h);
                ofFloat.setDuration(320L);
                ofFloat.start();
                ft1 ft1Var = gw1Var.D1;
                if (ft1Var != null) {
                    if (!gw1Var.ob && ft1Var.a() && gw1Var.J3 == null) {
                        z = true;
                    }
                    ft1Var.g(z);
                }
            }
            gw1Var.J3 = gw1Var.I3;
            gw1Var.d5(true);
            i2 = ((e) gw1Var).currentAccount;
            mj5.a(i2).c(gw1Var.J3);
            gw1Var.I1.f.O(true);
            View currentView = gw1Var.F1.getCurrentView();
            if (gw1Var.d4 == 3) {
                i4 = ((e) gw1Var).currentAccount;
                mj5.a(i4).b(3).a();
            } else {
                i3 = ((e) gw1Var).currentAccount;
                mj5 a = mj5.a(i3);
                a.b.a();
                a.c.a();
            }
            if (currentView instanceof ow1) {
                ((ow1) currentView).a.td(gw1Var.J3);
            }
            gw1Var.rd();
            gw1Var.s2.e(true, true);
            gw1Var.oc(true);
            z = true;
        } else {
            gw1Var.J3 = null;
            qs1 qs1Var = gw1Var.E1;
            if (qs1Var != null) {
                qs1Var.b(false);
                gw1Var.rd();
            }
            qs1 qs1Var2 = gw1Var.E1;
            if (qs1Var2 != null && qs1Var2.a.getCurrentPosition() != 0) {
                gw1Var.E1.a.e(0, 0);
            }
        }
        qs1 qs1Var3 = gw1Var.E1;
        if (qs1Var3 != null) {
            qs1Var3.b(z);
        }
        yw6 mediaDataController = gw1Var.getMediaDataController();
        String str3 = gw1Var.I3;
        long j = gw1Var.l6;
        long j2 = gw1Var.d7;
        i = ((e) gw1Var).classGuid;
        mediaDataController.a2(str3, j, j2, i, 0, gw1Var.s4, false, gw1Var.D3, gw1Var.E3, true, gw1Var.F3);
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        gw1 gw1Var = this.b;
        in0 in0Var = gw1Var.Fd;
        if (gw1Var.J3 == null) {
            gw1Var.oc(false);
        }
        gw1Var.c6();
        if (gw1Var.C3) {
            gw1Var.X1.getAdapter().U("@" + editTextBoldCursor.getText().toString(), 0, gw1Var.M6, true, true);
        } else if (gw1Var.D3 == null && gw1Var.E3 == null && gw1Var.i3 != null && TextUtils.equals(editTextBoldCursor.getText(), fg6.M0(2131745439, null))) {
            gw1Var.i3.callOnClick();
        }
        if (gw1Var.J3 != null) {
            if (editTextBoldCursor.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z != in0Var.f) {
                if (z) {
                    gw1Var.d6();
                }
                in0Var.a(z, true);
                os1 os1Var = gw1Var.F1;
                if (os1Var != null) {
                    os1Var.E(0);
                }
                if (z) {
                    gw1Var.oc(true);
                }
                gw1Var.Qc(false);
            }
        }
    }

    @Override
    public final boolean m() {
        if (this.b.J3 == null) {
            return true;
        }
        return false;
    }
}
