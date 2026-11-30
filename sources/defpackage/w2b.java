package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class w2b extends LinearLayout implements hq7 {
    public long a;
    public final int b;
    public final ah2 c;
    public SpannableString d;
    public long e;
    public ValueAnimator f;

    public w2b(int i, trb trbVar, Context context) {
        super(context);
        this.e = -1L;
        this.b = i;
        this.a = wec.h(i).e();
        setOrientation(1);
        setGravity(21);
        TextView textView = new TextView(context);
        int i2 = xrb.G6;
        vsb.X(textView, i2, trbVar);
        ls2.q(13.0f, 1, 2131744804, textView, null);
        textView.setGravity(5);
        textView.setTypeface(hl.o());
        addView(textView, rwe.r(-2, -2, 5));
        ah2 ah2Var = new ah2(this, context, context.getResources().getDrawable(2131232778).mutate());
        this.c = ah2Var;
        ah2Var.n = true;
        ah2Var.getDrawable().r(false, true);
        ah2Var.setTypeface(hl.o());
        vsb.U(ah2Var, i2, trbVar);
        ah2Var.setTextSize(hl.M(13.0f));
        ah2Var.setGravity(5);
        ah2Var.setPadding(hl.M(19.0f), 0, 0, 0);
        addView(ah2Var, rwe.t(-2, 20, 5, 0, -2, 0, 0));
        a(false);
        setPadding(hl.M(15.0f), hl.M(4.0f), hl.M(15.0f), hl.M(4.0f));
    }

    public final void a(boolean z) {
        boolean z2;
        long j;
        boolean z3;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i = this.b;
        e1b v = e1b.v(i, false);
        ah2 ah2Var = this.c;
        ah2Var.a();
        if (this.a == wec.h(i).e()) {
            z3 = !v.e;
            j = v.m().amount;
        } else {
            TLRPC.TL_payments_starsRevenueStats h = kt0.g(i).h(this.a, false);
            if (h != null && h.status != null) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (h != null && (tL_starsRevenueStatus = h.status) != null) {
                j = tL_starsRevenueStatus.current_balance.amount;
            } else {
                j = 0;
            }
            z3 = z2;
        }
        long j2 = this.e;
        if (j > j2 && j2 != -1) {
            ValueAnimator valueAnimator = this.f;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.9f, 1.0f);
            this.f = ofFloat;
            ofFloat.addUpdateListener(new opa(this, (byte) 7));
            this.f.addListener(new gs9(this, (byte) 19));
            this.f.setDuration(320L);
            this.f.setInterpolator(new OvershootInterpolator());
            this.f.start();
        }
        if (z3) {
            if (this.d == null) {
                SpannableString spannableString = new SpannableString("x");
                this.d = spannableString;
                spannableString.setSpan(new gd6(hl.M(48.0f), ah2Var), 0, this.d.length(), 33);
            }
            ah2Var.c(this.d, z, true);
            this.e = -1L;
            return;
        }
        ah2Var.setText(xd6.E(j, ' '));
        this.e = j;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.z3) {
            a(true);
        } else if (i == lq7.D3 && ((Long) objArr[0]).longValue() == this.a) {
            a(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        int i = this.b;
        lq7.f(i).b(this, lq7.z3);
        lq7.f(i).b(this, lq7.D3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.b;
        lq7.f(i).n(this, lq7.z3);
        lq7.f(i).n(this, lq7.D3);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(a.getCurrentActionBarHeight(), 1073741824));
    }

    public void setDialogId(long j) {
        if (this.a != j) {
            this.a = j;
            a(true);
        }
    }
}
