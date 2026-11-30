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
public final class x02 implements uu0 {
    public ValueAnimator a;
    public final o22 b;
    public final String c;
    public final long d;
    public final s12 e;

    public x02(s12 s12Var, o22 o22Var, String str, long j) {
        this.e = s12Var;
        this.b = o22Var;
        this.c = str;
        this.d = j;
    }

    @Override
    public final wr0 A() {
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
        int i = this.e.G3;
        qu6 d0 = qu6.d0(i);
        long j = this.d;
        if (!d0.l(j) && !ef7.s1(i).T3.contains(Long.valueOf(j))) {
            return false;
        }
        return true;
    }

    @Override
    public final void i(boolean z) {
        int i;
        ImageView backButton = this.e.U2.getBackButton();
        if (z) {
            i = 2131231246;
        } else {
            i = 2131231275;
        }
        hl.M3(backButton, i);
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
        s12 s12Var = this.e;
        int i = s12Var.G3;
        e eVar = s12Var.Z1;
        boolean z = tLObject instanceof TLRPC.TL_payments_paymentFormStars;
        o22 o22Var = this.b;
        p pVar = null;
        if (z) {
            id idVar = new id(3, null, s12Var.getContext());
            idVar.q(150L);
            e1b.v(i, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new uc(idVar, (byte) 4), new ux1(o22Var, str, (byte) 3));
            hl.u1(o22Var);
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            ef7.s1(i).j4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, eVar);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            o22Var.J();
            hl.u1(o22Var);
            ox7 ox7Var = new ox7(eVar.getParentActivity());
            ox7Var.show();
            pVar.a1 = new ie(ox7Var, o22Var, str, (byte) 21);
            pVar.Z0 = s12Var.J0;
            ox7Var.c(pVar);
        }
    }

    @Override
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        int i3;
        float f;
        float f2;
        float f3;
        s12 s12Var = this.e;
        RadialProgressView radialProgressView = s12Var.z3;
        in inVar = s12Var.B3;
        k12 k12Var = s12Var.v2;
        o22 o22Var = this.b;
        if (k12Var == o22Var) {
            if (o22Var.Q || this.c != null) {
                inVar.setClickable(z2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (j != 0) {
                    spannableStringBuilder.append((CharSequence) "* ");
                    spannableStringBuilder.append((CharSequence) str);
                    spannableStringBuilder.setSpan(new hm(j, 1.4f, inVar.getPaint().getFontMetricsInt()), 0, 1, 33);
                    inVar.setText(spannableStringBuilder);
                } else {
                    inVar.setText(str);
                }
                inVar.setTextColor(i2);
                inVar.setEmojiColor(i2);
                boolean z5 = rv0.R0;
                if (fn2.h(i) >= 0.30000001192092896d) {
                    i3 = 301989888;
                } else {
                    i3 = 385875967;
                }
                inVar.setBackground(xrb.g0(i, i3));
                float f4 = 0.0f;
                float f5 = 1.0f;
                if (s12Var.A3 != z) {
                    s12Var.A3 = z;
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
                    duration.addUpdateListener(new dz1(this, (byte) 1));
                    this.a.addListener(new o02(this, z, (byte) 0));
                    this.a.start();
                }
                radialProgressView.setProgressColor(i2);
                if (s12Var.y3 != z3) {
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
                    scaleX.scaleY(f5).setDuration(250L).setListener(new o02(this, z3, (byte) 1)).start();
                }
            }
        }
    }

    @Override
    public final void s() {
        k12 k12Var = this.e.v2;
        o22 o22Var = this.b;
        if (k12Var == o22Var && !o22Var.K.c) {
            o22Var.J();
        }
    }

    @Override
    public final void t(boolean z) {
        int i;
        a8 a8Var = this.b.M;
        if (a8Var != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            a8Var.setVisibility(i);
        }
    }

    @Override
    public final void u(int i, final int i2, boolean z) {
        int i3;
        s12 s12Var = this.e;
        final int i4 = s12Var.D4.b;
        final sv0 sv0Var = new sv0();
        int i5 = 0;
        if (s12Var.U1) {
            i3 = i4;
        } else {
            i3 = 0;
        }
        sv0Var.c(sv0Var.a, i3, s12Var.J0);
        s12Var.U1 = z;
        if (z) {
            i5 = i2;
        }
        sv0Var.c(sv0Var.b, i5, s12Var.J0);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(v43.f);
        final o22 o22Var = this.b;
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int f = fn2.f(floatValue, i4, i2);
                s12 s12Var2 = x02.this.e;
                s12Var2.k4 = f;
                s12Var2.j4 = true;
                x10 x10Var = s12Var2.U2;
                if (x10Var != null) {
                    x10Var.updateColors();
                    x10Var.invalidate();
                }
                s12Var2.D4.a(f);
                mz1 mz1Var = s12Var2.s3;
                if (mz1Var != null) {
                    mz1Var.invalidate();
                }
                o22Var.setCustomActionBarBackground(f);
                s12Var2.v2.invalidate();
                s12Var2.o3.invalidate();
                sv0Var.b(x10Var, floatValue);
            }
        });
        duration.start();
    }

    @Override
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        s12 s12Var = this.e;
        if (isEmpty) {
            e eVar = s12Var.Z1;
            if (eVar instanceof cv1) {
                pr1 pr1Var = ((cv1) eVar).a0;
                pr1Var.setFieldText("@" + jfc.p(user) + " " + str);
            }
            s12Var.a(true);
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
        gk3 gk3Var = new gk3(bundle);
        ox7 ox7Var = new ox7(s12Var.getContext());
        gk3Var.E2 = new ot((Object) this, (Object) user, (Object) ox7Var, str, (byte) 5);
        ox7Var.show();
        ox7Var.c(gk3Var);
    }

    @Override
    public final void y(boolean z) {
        this.b.setAllowSwipes(z);
    }

    @Override
    public final void z() {
        s12 s12Var = this.e;
        if (s12Var.v2 != this.b) {
            return;
        }
        s12Var.w0(false);
        s12Var.getWindow().setSoftInputMode(48);
        s12Var.dismiss();
        hl.e3(new kc((byte) 10), 150L);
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
