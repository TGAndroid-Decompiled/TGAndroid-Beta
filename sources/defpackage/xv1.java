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
        if (!gw1Var2.Id.f) {
            if (gw1Var2.J3 != null && gw1Var2.E1 != null) {
                View currentView = gw1Var2.F1.getCurrentView();
                if (currentView instanceof pw1) {
                    gw1Var = ((pw1) currentView).a;
                } else {
                    gw1Var = gw1Var2;
                }
                if (!gw1Var.Gd.f) {
                    gw1Var.mc(true);
                    return false;
                }
                int currentPosition = gw1Var2.E1.a.getCurrentPosition();
                byte b = gw1Var2.G1;
                if (currentPosition != b) {
                    gw1Var2.E1.a.f(b, b);
                    return false;
                }
            } else if (gw1Var2.Gd.f) {
                gw1Var2.mc(false);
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
        gw1Var.b6();
        if (gw1Var.D3 == null && gw1Var.E3 == null) {
            if (gw1Var.C3) {
                gw1Var.X1.getAdapter().U(null, 0, null, false, true);
                gw1Var.C3 = false;
                gw1Var.k0.P("", true);
            }
            t7 t7Var = gw1Var.k0;
            if (gw1Var.f8()) {
                i = 2131745508;
            } else {
                i = 2131745476;
            }
            t7Var.setSearchFieldHint(ki6.M0(i, null));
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
        db7 db7Var;
        TLRPC.Chat chat;
        gw1 gw1Var = this.b;
        gw1Var.H3 = false;
        gw1Var.ed();
        gw1Var.rd();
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
        gw1Var.x5();
        gw1Var.D3 = null;
        gw1Var.E3 = null;
        gw1Var.J3 = null;
        t7 t7Var = gw1Var.k0;
        if (gw1Var.f8()) {
            i = 2131745508;
        } else {
            i = 2131745476;
        }
        t7Var.setSearchFieldHint(ki6.M0(i, null));
        gw1Var.k0.setSearchFieldCaption(null);
        gw1Var.Hd.a(false, true);
        gw1Var.Id.a(false, true);
        if (gw1Var.a0.K0() && TextUtils.isEmpty(gw1Var.a0.getSlowModeTimer()) && (((chat = gw1Var.e) == null || bf2.q(chat)) && !gw1Var.c8())) {
            t7 t7Var2 = gw1Var.j0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            r6 r6Var = gw1Var.g0;
            if (r6Var != null) {
                r6Var.e(0);
            }
            jt2 jt2Var = gw1Var.f0;
            if (jt2Var != null) {
                jt2Var.b(true);
            }
            t7 t7Var3 = gw1Var.p0;
            if (t7Var3 != null && gw1Var.ma) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = gw1Var.q0;
            if (r6Var2 != null && gw1Var.na) {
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
            if (r6Var3 != null && gw1Var.na) {
                r6Var3.e(0);
            }
            t7 t7Var7 = gw1Var.l0;
            if (t7Var7 != null) {
                t7Var7.setVisibility(0);
            }
            t7 t7Var8 = gw1Var.p0;
            if (t7Var8 != null && gw1Var.ma) {
                t7Var8.setVisibility(0);
            }
            r6 r6Var4 = gw1Var.g0;
            if (r6Var4 != null) {
                r6Var4.e(8);
            }
            jt2 jt2Var2 = gw1Var.f0;
            if (jt2Var2 != null) {
                jt2Var2.b(false);
            }
        }
        if (gw1Var.F1 != null) {
            if (gw1Var.E1.a.getCurrentPosition() != 0) {
                gw1Var.E1.a.f(0, 0);
                gw1Var.H1 = true;
            } else {
                gw1Var.F1.h.clear();
            }
        }
        int i4 = gw1Var.g4;
        if (i4 == 3 || i4 == 8 || ((gw1Var.s4 == 0 && !wlc.B(gw1Var.f)) || ((db7Var = gw1Var.m4) != null && db7Var.N1() < 10))) {
            gw1Var.k0.setVisibility(8);
        }
        gw1Var.r0 = false;
        gw1Var.Ed();
        sy6 mediaDataController = gw1Var.getMediaDataController();
        mediaDataController.Z0.clear();
        mediaDataController.a1.clear();
        mediaDataController.b1.clear();
        if (gw1Var.d4 == 3) {
            i3 = ((e) gw1Var).currentAccount;
            pl5.a(i3).b(3).a();
        } else {
            i2 = ((e) gw1Var).currentAccount;
            pl5 a = pl5.a(i2);
            a.b.a();
            a.c.a();
        }
        sj7 sj7Var = gw1Var.b4;
        if (sj7Var != null) {
            sj7Var.f();
        }
        gw1Var.ab();
        gw1Var.Oc(false);
        gw1Var.hd(0, true);
        gw1Var.Hd(false);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 0.0f);
        ofFloat.addUpdateListener(new wv1(this, (byte) 2));
        ofFloat.setInterpolator(f73.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        gw1Var.Gd.a(false, true);
        gw1Var.qd();
        gw1Var.F3 = null;
        gw1Var.rd();
        gw1Var.ed();
        ht1 ht1Var = gw1Var.D1;
        if (ht1Var != null) {
            ht1Var.d.O(new j62((byte) 2));
            ht1Var.h = 0L;
            gw1Var.D1.g(false);
        }
        ts1 ts1Var = gw1Var.E1;
        if (ts1Var != null) {
            ts1Var.b(false);
        }
        gw1Var.Hb(false);
    }

    @Override
    public final void i() {
        ts1 ts1Var;
        int i;
        gw1 gw1Var = this.b;
        boolean z = true;
        gw1Var.H3 = true;
        gw1Var.ed();
        gw1Var.rd();
        if (((gw1Var.s4 != 0 && gw1Var.g4 != 3) || wlc.B(gw1Var.f)) && !gw1Var.kd) {
            gw1Var.ya(null);
        }
        if (gw1Var.k5) {
            gw1Var.saveKeyboardPositionBeforeTransition();
            if (!gw1Var.rb) {
                Activity parentActivity = gw1Var.getParentActivity();
                i = ((e) gw1Var).classGuid;
                bm.Y2(parentActivity, i);
            }
            bm.g3(new hp1(this, (byte) 12), 500L);
            xm5 xm5Var = gw1Var.v2;
            if (xm5Var != null) {
                xm5Var.f(true);
            }
            xm5 xm5Var2 = gw1Var.x2;
            if (xm5Var2 != null) {
                xm5Var2.f(true);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
        ofFloat.addUpdateListener(new wv1(this, (byte) 1));
        ofFloat.setInterpolator(f73.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        ht1 ht1Var = gw1Var.D1;
        if (ht1Var != null) {
            if (gw1Var.rb || !ht1Var.a() || gw1Var.J3 != null) {
                z = false;
            }
            ht1Var.g(z);
        }
        if (gw1Var.J3 != null && (ts1Var = gw1Var.E1) != null) {
            int currentPosition = ts1Var.a.getCurrentPosition();
            byte b = gw1Var.G1;
            if (currentPosition != b) {
                gw1Var.E1.a.f(b, b);
            }
        }
    }

    @Override
    public final void j(ql4 ql4Var) {
        gw1 gw1Var = this.b;
        ht1 ht1Var = gw1Var.D1;
        if (ht1Var != null) {
            ht1Var.d.O(new j62((byte) 2));
            ht1Var.h = 0L;
        }
        gw1Var.F3 = null;
        gw1Var.rd();
        gw1Var.ed();
        gw1Var.Hb(false);
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        cyb cybVar;
        gw1 gw1Var = this.b;
        boolean z = false;
        gw1Var.od(0, 0, -1);
        if (editTextBoldCursor != null) {
            str = editTextBoldCursor.getText().toString();
        } else {
            str = gw1Var.I3;
        }
        gw1Var.I3 = str;
        if (!TextUtils.isEmpty(str) && (gw1Var.I3.startsWith("$") || gw1Var.I3.startsWith("#"))) {
            gw1Var.c6();
            if (gw1Var.I3.contains("@")) {
                String str2 = gw1Var.I3;
                cybVar = ((e) gw1Var).resourceProvider;
                gw1Var.presentFragment(new gl5(str2, cybVar));
                return;
            }
            if (gw1Var.J3 == null) {
                gw1Var.J3 = gw1Var.I3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
                ofFloat.addUpdateListener(new wv1(this, (byte) 0));
                ofFloat.setInterpolator(f73.h);
                ofFloat.setDuration(320L);
                ofFloat.start();
                ht1 ht1Var = gw1Var.D1;
                if (ht1Var != null) {
                    if (!gw1Var.rb && ht1Var.a() && gw1Var.J3 == null) {
                        z = true;
                    }
                    ht1Var.g(z);
                }
            }
            gw1Var.J3 = gw1Var.I3;
            gw1Var.c5(true);
            i2 = ((e) gw1Var).currentAccount;
            pl5.a(i2).c(gw1Var.J3);
            gw1Var.I1.f.O(true);
            View currentView = gw1Var.F1.getCurrentView();
            if (gw1Var.d4 == 3) {
                i4 = ((e) gw1Var).currentAccount;
                pl5.a(i4).b(3).a();
            } else {
                i3 = ((e) gw1Var).currentAccount;
                pl5 a = pl5.a(i3);
                a.b.a();
                a.c.a();
            }
            if (currentView instanceof pw1) {
                ((pw1) currentView).a.sd(gw1Var.J3);
            }
            gw1Var.qd();
            gw1Var.s2.e(true, true);
            gw1Var.mc(true);
            z = true;
        } else {
            gw1Var.J3 = null;
            ts1 ts1Var = gw1Var.E1;
            if (ts1Var != null) {
                ts1Var.b(false);
                gw1Var.qd();
            }
            ts1 ts1Var2 = gw1Var.E1;
            if (ts1Var2 != null && ts1Var2.a.getCurrentPosition() != 0) {
                gw1Var.E1.a.f(0, 0);
            }
        }
        ts1 ts1Var3 = gw1Var.E1;
        if (ts1Var3 != null) {
            ts1Var3.b(z);
        }
        sy6 mediaDataController = gw1Var.getMediaDataController();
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
        on0 on0Var = gw1Var.Id;
        if (gw1Var.J3 == null) {
            gw1Var.mc(false);
        }
        gw1Var.b6();
        if (gw1Var.C3) {
            gw1Var.X1.getAdapter().U("@" + editTextBoldCursor.getText().toString(), 0, gw1Var.M6, true, true);
        } else if (gw1Var.D3 == null && gw1Var.E3 == null && gw1Var.i3 != null && TextUtils.equals(editTextBoldCursor.getText(), ki6.M0(2131745406, null))) {
            gw1Var.i3.callOnClick();
        }
        if (gw1Var.J3 != null) {
            if (editTextBoldCursor.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z != on0Var.f) {
                if (z) {
                    gw1Var.c6();
                }
                on0Var.a(z, true);
                rs1 rs1Var = gw1Var.F1;
                if (rs1Var != null) {
                    rs1Var.E(0);
                }
                if (z) {
                    gw1Var.mc(true);
                }
                gw1Var.Oc(false);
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
