package defpackage;

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.p;
public final class z32 implements px0 {
    public ValueAnimator a;
    public final u52 b;
    public final String c;
    public final long d;
    public final a52 e;

    public z32(a52 a52Var, u52 u52Var, String str, long j) {
        this.e = a52Var;
        this.b = u52Var;
        this.c = str;
        this.d = j;
    }

    @Override
    public final tu0 A() {
        return null;
    }

    @Override
    public final void b() {
        z();
    }

    @Override
    public final String g(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override
    public final boolean h() {
        int i = this.e.Q2;
        x57 e0 = x57.e0(i);
        long j = this.d;
        if (!e0.m(j) && !pq7.v1(i).Y3.contains(Long.valueOf(j))) {
            return false;
        }
        return true;
    }

    @Override
    public final void i(boolean z) {
        int i;
        ImageView backButton = this.e.j2.getBackButton();
        int i2 = 2131231278;
        if (z) {
            i = 2131231249;
        } else {
            i = 2131231278;
        }
        cn.P3(backButton, i);
        if (z) {
            i2 = 0;
        }
        this.b.setHeaderBackIcon(i2);
    }

    @Override
    public final void j() {
        z();
    }

    @Override
    public final void k(boolean z) {
        this.b.setNeedCloseConfirmation(z);
    }

    @Override
    public final void m(int i) {
        this.b.setCustomBackground(i);
    }

    @Override
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        a52 a52Var = this.e;
        int i = a52Var.Q2;
        e eVar = a52Var.n1;
        boolean z = tLObject instanceof TLRPC.TL_payments_paymentFormStars;
        u52 u52Var = this.b;
        p pVar = null;
        if (z) {
            ef efVar = new ef(3, null, a52Var.getContext());
            efVar.r(150L);
            ygb.v(i, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new ge(efVar, (byte) 5), new ww1(u52Var, str, (byte) 5));
            cn.x1(u52Var);
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            pq7.v1(i).o4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, eVar);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            u52Var.V();
            cn.x1(u52Var);
            bb8 bb8Var = new bb8(eVar.getParentActivity());
            bb8Var.show();
            pVar.d1 = new eg(bb8Var, u52Var, str, (byte) 21);
            pVar.c1 = a52Var.a;
            bb8Var.c(pVar);
        }
    }

    @Override
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        int i3;
        float f;
        float f2;
        float f3;
        a52 a52Var = this.e;
        RadialProgressView radialProgressView = a52Var.J2;
        kp kpVar = a52Var.L2;
        o42 o42Var = a52Var.K1;
        u52 u52Var = this.b;
        if (o42Var == u52Var) {
            if (u52Var.f0 || this.c != null) {
                kpVar.setClickable(z2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (j != 0) {
                    spannableStringBuilder.append((CharSequence) "* ");
                    spannableStringBuilder.append((CharSequence) str);
                    spannableStringBuilder.setSpan(new co(j, 1.4f, kpVar.getPaint().getFontMetricsInt()), 0, 1, 33);
                    kpVar.setText(spannableStringBuilder);
                } else {
                    kpVar.setText(str);
                }
                kpVar.setTextColor(i2);
                kpVar.setEmojiColor(i2);
                boolean z5 = my0.U0;
                if (or2.h(i) >= 0.30000001192092896d) {
                    i3 = 301989888;
                } else {
                    i3 = 385875967;
                }
                kpVar.setBackground(l8c.e0(i, i3));
                float f4 = 0.0f;
                float f5 = 1.0f;
                if (a52Var.K2 != z) {
                    a52Var.K2 = z;
                    ValueAnimator valueAnimator = this.a;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (z) {
                        f3 = 0.0f;
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                        f3 = 1.0f;
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(f3, f2).setDuration(250L);
                    this.a = duration;
                    duration.addUpdateListener(new cv1(this, (byte) 3));
                    this.a.addListener(new p32(this, z, (byte) 0));
                    this.a.start();
                }
                radialProgressView.setProgressColor(i2);
                if (a52Var.I2 != z3) {
                    radialProgressView.animate().cancel();
                    if (z3) {
                        radialProgressView.setAlpha(0.0f);
                        radialProgressView.setVisibility(0);
                    }
                    ViewPropertyAnimator animate = radialProgressView.animate();
                    if (z3) {
                        f4 = 1.0f;
                    }
                    ViewPropertyAnimator alpha = animate.alpha(f4);
                    if (z3) {
                        f = 1.0f;
                    } else {
                        f = 0.1f;
                    }
                    ViewPropertyAnimator scaleX = alpha.scaleX(f);
                    if (!z3) {
                        f5 = 0.1f;
                    }
                    scaleX.scaleY(f5).setDuration(250L).setListener(new p32(this, z3, (byte) 1)).start();
                }
            }
        }
    }

    @Override
    public final void s() {
        o42 o42Var = this.e.K1;
        u52 u52Var = this.b;
        if (o42Var == u52Var && !u52Var.a0.c) {
            u52Var.V();
        }
    }

    @Override
    public final void t(boolean z) {
        int i;
        c8 c8Var = this.b.c0;
        if (c8Var != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            c8Var.setVisibility(i);
        }
    }

    @Override
    public final void u(int i, int i2, boolean z) {
        int i3;
        a52 a52Var = this.e;
        h8c h8cVar = a52Var.a;
        if (z) {
            i = -1;
        }
        u52 u52Var = this.b;
        u52Var.setCustomActionBarColorKey(i);
        if (a52Var.K1 != u52Var && a52Var.L1 != u52Var) {
            u52Var.setCustomActionBarBackground(i2);
            u52Var.setCustomActionBarColorsOverride(z);
            return;
        }
        int i4 = a52Var.M4.b;
        ny0 ny0Var = new ny0();
        int i5 = 0;
        if (a52Var.e1) {
            i3 = i4;
        } else {
            i3 = 0;
        }
        ny0Var.c(ny0Var.a, i3, h8cVar);
        a52Var.e1 = z;
        if (z) {
            i5 = i2;
        }
        ny0Var.c(ny0Var.b, i5, h8cVar);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(m93.f);
        duration.addUpdateListener(new o32(this, i4, i2, u52Var, z, ny0Var));
        duration.start();
    }

    @Override
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        a52 a52Var = this.e;
        if (isEmpty) {
            e eVar = a52Var.n1;
            if (eVar instanceof yx1) {
                lu1 lu1Var = ((yx1) eVar).e0;
                lu1Var.setFieldText("@" + uwc.p(user) + " " + str);
            }
            a52Var.V(true);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("dialogsType", 14);
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("allowGroups", arrayList.contains("groups"));
        bundle.putBoolean("allowLegacyGroups", arrayList.contains("groups"));
        bundle.putBoolean("allowMegagroups", arrayList.contains("groups"));
        bundle.putBoolean("allowUsers", arrayList.contains("users"));
        bundle.putBoolean("allowChannels", arrayList.contains("channels"));
        bundle.putBoolean("allowBots", arrayList.contains("bots"));
        gq3 gq3Var = new gq3(bundle);
        bb8 bb8Var = new bb8(a52Var.getContext());
        gq3Var.H2 = new ov((Object) this, (Object) user, (Object) bb8Var, str, (byte) 5);
        bb8Var.show();
        bb8Var.c(gq3Var);
    }

    @Override
    public final void y(boolean z) {
        this.b.setAllowSwipes(z);
    }

    @Override
    public final void z() {
        a52 a52Var = this.e;
        if (a52Var.K1 != this.b) {
            return;
        }
        a52Var.u(false, false);
        a52Var.dismiss();
        cn.h3(new wd((byte) 10), 150L);
    }

    @Override
    public final void a() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void d(TLRPC.Document document) {
    }

    @Override
    public final void e(String str) {
    }

    @Override
    public final void f(ArrayList arrayList) {
    }

    @Override
    public final void p(boolean z) {
    }

    @Override
    public final void r(int i) {
    }

    @Override
    public final void w(boolean z) {
    }

    @Override
    public final void x(int i) {
    }

    @Override
    public final void o(int i, boolean z) {
    }

    @Override
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }
}
