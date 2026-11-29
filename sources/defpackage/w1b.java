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
public final class w1b extends LinearLayout implements kp7 {
    public long a;
    public final int b;
    public final yh2 c;
    public SpannableString d;
    public long e;
    public ValueAnimator f;

    public w1b(int i, wqb wqbVar, Context context) {
        super(context);
        this.e = -1L;
        this.b = i;
        this.a = aec.h(i).e();
        setOrientation(1);
        setGravity(21);
        TextView textView = new TextView(context);
        int i2 = brb.G6;
        asb.X(textView, i2, wqbVar);
        ht2.r(13.0f, 1, 2131744780, textView, null);
        textView.setGravity(5);
        textView.setTypeface(hm.o());
        addView(textView, dve.r(-2, -2, 5));
        yh2 yh2Var = new yh2(this, context, context.getResources().getDrawable(2131232776).mutate());
        this.c = yh2Var;
        yh2Var.n = true;
        yh2Var.getDrawable().r(false, true);
        yh2Var.setTypeface(hm.o());
        asb.U(yh2Var, i2, wqbVar);
        yh2Var.setTextSize(hm.L(13.0f));
        yh2Var.setGravity(5);
        yh2Var.setPadding(hm.L(19.0f), 0, 0, 0);
        addView(yh2Var, dve.t(-2, 20, 5, 0, -2, 0, 0));
        a(false);
        setPadding(hm.L(15.0f), hm.L(4.0f), hm.L(15.0f), hm.L(4.0f));
    }

    public final void a(boolean z) {
        boolean z2;
        long j;
        boolean z3;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i = this.b;
        e0b v = e0b.v(i, false);
        yh2 yh2Var = this.c;
        yh2Var.a();
        if (this.a == aec.h(i).e()) {
            z3 = !v.e;
            j = v.m().amount;
        } else {
            TLRPC.TL_payments_starsRevenueStats h = ku0.g(i).h(this.a, false);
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
            ofFloat.addUpdateListener(new pia(this, (byte) 9));
            this.f.addListener(new z89(this, (byte) 21));
            this.f.setDuration(320L);
            this.f.setInterpolator(new OvershootInterpolator());
            this.f.start();
        }
        if (z3) {
            if (this.d == null) {
                SpannableString spannableString = new SpannableString("x");
                this.d = spannableString;
                spannableString.setSpan(new xc6(hm.L(48.0f), yh2Var), 0, this.d.length(), 33);
            }
            yh2Var.c(this.d, z, true);
            this.e = -1L;
            return;
        }
        yh2Var.setText(nd6.E(j, ' '));
        this.e = j;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.z3) {
            a(true);
        } else if (i == op7.D3 && ((Long) objArr[0]).longValue() == this.a) {
            a(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        int i = this.b;
        op7.f(i).b(this, op7.z3);
        op7.f(i).b(this, op7.D3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.b;
        op7.f(i).n(this, op7.z3);
        op7.f(i).n(this, op7.D3);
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
