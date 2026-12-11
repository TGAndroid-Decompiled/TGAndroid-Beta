package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class yv1 extends p7 {
    public float a;
    public final hw1 b;

    public yv1(hw1 hw1Var) {
        this.b = hw1Var;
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
        hw1 hw1Var;
        hw1 hw1Var2 = this.b;
        if (!hw1Var2.Jd.f) {
            if (hw1Var2.J3 != null && hw1Var2.E1 != null) {
                View currentView = hw1Var2.F1.getCurrentView();
                if (currentView instanceof pw1) {
                    hw1Var = ((pw1) currentView).a;
                } else {
                    hw1Var = hw1Var2;
                }
                if (!hw1Var.Hd.f) {
                    hw1Var.pc(true);
                    return false;
                }
                int currentPosition = hw1Var2.E1.a.getCurrentPosition();
                byte b = hw1Var2.G1;
                if (currentPosition != b) {
                    hw1Var2.E1.a.f(b, b);
                    return false;
                }
            } else if (hw1Var2.Hd.f) {
                hw1Var2.pc(false);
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
        hw1 hw1Var = this.b;
        hw1Var.d6();
        if (hw1Var.D3 == null && hw1Var.E3 == null) {
            if (hw1Var.C3) {
                hw1Var.X1.getAdapter().U(null, 0, null, false, true);
                hw1Var.C3 = false;
                hw1Var.k0.P("", true);
            }
            t7 t7Var = hw1Var.k0;
            if (hw1Var.j8()) {
                i = 2131745524;
            } else {
                i = 2131745492;
            }
            t7Var.setSearchFieldHint(jh6.M0(i, null));
            hw1Var.h3.setVisibility(0);
            ImageView imageView = hw1Var.i3;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            hw1Var.D3 = null;
            hw1Var.E3 = null;
            return;
        }
        ImageView imageView2 = hw1Var.i3;
        if (imageView2 != null) {
            imageView2.callOnClick();
        }
    }

    @Override
    public final void h() {
        int i;
        int i2;
        int i3;
        ca7 ca7Var;
        TLRPC.Chat chat;
        hw1 hw1Var = this.b;
        hw1Var.H3 = false;
        hw1Var.gd();
        hw1Var.td();
        ImageView imageView = hw1Var.h3;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = hw1Var.i3;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (hw1Var.C3) {
            hw1Var.X1.getAdapter().U(null, 0, null, false, true);
            hw1Var.C3 = false;
        }
        hw1Var.X1.setReversed(false);
        hw1Var.X1.getAdapter().l0 = false;
        hw1Var.z5();
        hw1Var.D3 = null;
        hw1Var.E3 = null;
        hw1Var.J3 = null;
        t7 t7Var = hw1Var.k0;
        if (hw1Var.j8()) {
            i = 2131745524;
        } else {
            i = 2131745492;
        }
        t7Var.setSearchFieldHint(jh6.M0(i, null));
        hw1Var.k0.setSearchFieldCaption(null);
        hw1Var.Id.a(false, true);
        hw1Var.Jd.a(false, true);
        if (hw1Var.a0.K0() && TextUtils.isEmpty(hw1Var.a0.getSlowModeTimer()) && (((chat = hw1Var.e) == null || ve2.q(chat)) && !hw1Var.g8())) {
            t7 t7Var2 = hw1Var.j0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            r6 r6Var = hw1Var.g0;
            if (r6Var != null) {
                r6Var.e(0);
            }
            xs2 xs2Var = hw1Var.f0;
            if (xs2Var != null) {
                xs2Var.b(true);
            }
            t7 t7Var3 = hw1Var.p0;
            if (t7Var3 != null && hw1Var.na) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = hw1Var.q0;
            if (r6Var2 != null && hw1Var.oa) {
                r6Var2.e(8);
            }
            t7 t7Var4 = hw1Var.l0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
            t7 t7Var5 = hw1Var.m0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(8);
            }
        } else {
            t7 t7Var6 = hw1Var.j0;
            if (t7Var6 != null) {
                t7Var6.setVisibility(0);
            }
            r6 r6Var3 = hw1Var.q0;
            if (r6Var3 != null && hw1Var.oa) {
                r6Var3.e(0);
            }
            t7 t7Var7 = hw1Var.l0;
            if (t7Var7 != null) {
                t7Var7.setVisibility(0);
            }
            t7 t7Var8 = hw1Var.p0;
            if (t7Var8 != null && hw1Var.na) {
                t7Var8.setVisibility(0);
            }
            r6 r6Var4 = hw1Var.g0;
            if (r6Var4 != null) {
                r6Var4.e(8);
            }
            xs2 xs2Var2 = hw1Var.f0;
            if (xs2Var2 != null) {
                xs2Var2.b(false);
            }
        }
        if (hw1Var.F1 != null) {
            if (hw1Var.E1.a.getCurrentPosition() != 0) {
                hw1Var.E1.a.f(0, 0);
                hw1Var.H1 = true;
            } else {
                hw1Var.F1.h.clear();
            }
        }
        int i4 = hw1Var.g4;
        if (i4 == 3 || i4 == 8 || ((hw1Var.s4 == 0 && !rjc.B(hw1Var.f)) || ((ca7Var = hw1Var.m4) != null && ca7Var.N1() < 10))) {
            hw1Var.k0.setVisibility(8);
        }
        hw1Var.r0 = false;
        hw1Var.Gd();
        rx6 mediaDataController = hw1Var.getMediaDataController();
        mediaDataController.Z0.clear();
        mediaDataController.a1.clear();
        mediaDataController.b1.clear();
        if (hw1Var.d4 == 3) {
            i3 = ((e) hw1Var).currentAccount;
            pk5.a(i3).b(3).a();
        } else {
            i2 = ((e) hw1Var).currentAccount;
            pk5 a = pk5.a(i2);
            a.b.a();
            a.c.a();
        }
        pi7 pi7Var = hw1Var.b4;
        if (pi7Var != null) {
            pi7Var.f();
        }
        hw1Var.eb();
        hw1Var.Rc(false);
        hw1Var.jd(0, true);
        hw1Var.Jd(false);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 0.0f);
        ofFloat.addUpdateListener(new xv1(this, (byte) 2));
        ofFloat.setInterpolator(r63.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        hw1Var.Hd.a(false, true);
        hw1Var.sd();
        hw1Var.F3 = null;
        hw1Var.td();
        hw1Var.gd();
        ht1 ht1Var = hw1Var.D1;
        if (ht1Var != null) {
            ht1Var.d.N(new j62((byte) 2));
            ht1Var.h = 0L;
            hw1Var.D1.g(false);
        }
        ts1 ts1Var = hw1Var.E1;
        if (ts1Var != null) {
            ts1Var.b(false);
        }
        hw1Var.Lb(false);
    }

    @Override
    public final void i() {
        ts1 ts1Var;
        int i;
        hw1 hw1Var = this.b;
        boolean z = true;
        hw1Var.H3 = true;
        hw1Var.gd();
        hw1Var.td();
        if (((hw1Var.s4 != 0 && hw1Var.g4 != 3) || rjc.B(hw1Var.f)) && !hw1Var.ld) {
            hw1Var.Ca(null);
        }
        if (hw1Var.k5) {
            hw1Var.saveKeyboardPositionBeforeTransition();
            if (!hw1Var.sb) {
                Activity parentActivity = hw1Var.getParentActivity();
                i = ((e) hw1Var).classGuid;
                am.Y2(parentActivity, i);
            }
            am.g3(new jp1(this, (byte) 12), 500L);
            xl5 xl5Var = hw1Var.v2;
            if (xl5Var != null) {
                xl5Var.f(true);
            }
            xl5 xl5Var2 = hw1Var.x2;
            if (xl5Var2 != null) {
                xl5Var2.f(true);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
        ofFloat.addUpdateListener(new xv1(this, (byte) 1));
        ofFloat.setInterpolator(r63.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        ht1 ht1Var = hw1Var.D1;
        if (ht1Var != null) {
            if (hw1Var.sb || !ht1Var.a() || hw1Var.J3 != null) {
                z = false;
            }
            ht1Var.g(z);
        }
        if (hw1Var.J3 != null && (ts1Var = hw1Var.E1) != null) {
            int currentPosition = ts1Var.a.getCurrentPosition();
            byte b = hw1Var.G1;
            if (currentPosition != b) {
                hw1Var.E1.a.f(b, b);
            }
        }
    }

    @Override
    public final void j(bl4 bl4Var) {
        hw1 hw1Var = this.b;
        ht1 ht1Var = hw1Var.D1;
        if (ht1Var != null) {
            ht1Var.d.N(new j62((byte) 2));
            ht1Var.h = 0L;
        }
        hw1Var.F3 = null;
        hw1Var.td();
        hw1Var.gd();
        hw1Var.Lb(false);
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        ewb ewbVar;
        hw1 hw1Var = this.b;
        boolean z = false;
        hw1Var.qd(0, 0, -1);
        if (editTextBoldCursor != null) {
            str = editTextBoldCursor.getText().toString();
        } else {
            str = hw1Var.I3;
        }
        hw1Var.I3 = str;
        if (!TextUtils.isEmpty(str) && (hw1Var.I3.startsWith("$") || hw1Var.I3.startsWith("#"))) {
            hw1Var.e6();
            if (hw1Var.I3.contains("@")) {
                String str2 = hw1Var.I3;
                ewbVar = ((e) hw1Var).resourceProvider;
                hw1Var.presentFragment(new gk5(str2, ewbVar));
                return;
            }
            if (hw1Var.J3 == null) {
                hw1Var.J3 = hw1Var.I3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
                ofFloat.addUpdateListener(new xv1(this, (byte) 0));
                ofFloat.setInterpolator(r63.h);
                ofFloat.setDuration(320L);
                ofFloat.start();
                ht1 ht1Var = hw1Var.D1;
                if (ht1Var != null) {
                    if (!hw1Var.sb && ht1Var.a() && hw1Var.J3 == null) {
                        z = true;
                    }
                    ht1Var.g(z);
                }
            }
            hw1Var.J3 = hw1Var.I3;
            hw1Var.e5(true);
            i2 = ((e) hw1Var).currentAccount;
            pk5.a(i2).c(hw1Var.J3);
            hw1Var.I1.f.O(true);
            View currentView = hw1Var.F1.getCurrentView();
            if (hw1Var.d4 == 3) {
                i4 = ((e) hw1Var).currentAccount;
                pk5.a(i4).b(3).a();
            } else {
                i3 = ((e) hw1Var).currentAccount;
                pk5 a = pk5.a(i3);
                a.b.a();
                a.c.a();
            }
            if (currentView instanceof pw1) {
                ((pw1) currentView).a.ud(hw1Var.J3);
            }
            hw1Var.sd();
            hw1Var.s2.e(true, true);
            hw1Var.pc(true);
            z = true;
        } else {
            hw1Var.J3 = null;
            ts1 ts1Var = hw1Var.E1;
            if (ts1Var != null) {
                ts1Var.b(false);
                hw1Var.sd();
            }
            ts1 ts1Var2 = hw1Var.E1;
            if (ts1Var2 != null && ts1Var2.a.getCurrentPosition() != 0) {
                hw1Var.E1.a.f(0, 0);
            }
        }
        ts1 ts1Var3 = hw1Var.E1;
        if (ts1Var3 != null) {
            ts1Var3.b(z);
        }
        rx6 mediaDataController = hw1Var.getMediaDataController();
        String str3 = hw1Var.I3;
        long j = hw1Var.l6;
        long j2 = hw1Var.d7;
        i = ((e) hw1Var).classGuid;
        mediaDataController.a2(str3, j, j2, i, 0, hw1Var.s4, false, hw1Var.D3, hw1Var.E3, true, hw1Var.F3);
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        hw1 hw1Var = this.b;
        on0 on0Var = hw1Var.Jd;
        if (hw1Var.J3 == null) {
            hw1Var.pc(false);
        }
        hw1Var.d6();
        if (hw1Var.C3) {
            hw1Var.X1.getAdapter().U("@" + editTextBoldCursor.getText().toString(), 0, hw1Var.M6, true, true);
        } else if (hw1Var.D3 == null && hw1Var.E3 == null && hw1Var.i3 != null && TextUtils.equals(editTextBoldCursor.getText(), jh6.M0(2131745422, null))) {
            hw1Var.i3.callOnClick();
        }
        if (hw1Var.J3 != null) {
            if (editTextBoldCursor.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z != on0Var.f) {
                if (z) {
                    hw1Var.e6();
                }
                on0Var.a(z, true);
                rs1 rs1Var = hw1Var.F1;
                if (rs1Var != null) {
                    rs1Var.C(0);
                }
                if (z) {
                    hw1Var.pc(true);
                }
                hw1Var.Rc(false);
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
