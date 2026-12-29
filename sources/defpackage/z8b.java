package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.a;
public final class z8b extends LinearLayout implements ax7 {
    public long a;
    public final int b;
    public final mi2 c;
    public SpannableString d;
    public long e;
    public ValueAnimator f;

    public z8b(int i, ule uleVar, Context context) {
        super(context);
        this.e = -1L;
        this.b = i;
        this.a = t9f.h(i).e();
        setOrientation(1);
        setGravity(21);
        TextView textView = new TextView(context);
        int i2 = yle.A6;
        ane.X(textView, i2, uleVar);
        eu2.q(13.0f, 1, 2131744575, textView, null);
        textView.setGravity(5);
        textView.setTypeface(nm.o());
        addView(textView, euh.r(-2, -2, 5));
        mi2 mi2Var = new mi2(this, context, context.getResources().getDrawable(2131232791).mutate());
        this.c = mi2Var;
        mi2Var.n = true;
        mi2Var.getDrawable().r(false, true);
        mi2Var.setTypeface(nm.o());
        ane.U(mi2Var, i2, uleVar);
        mi2Var.setTextSize(nm.M(13.0f));
        mi2Var.setGravity(5);
        mi2Var.setPadding(nm.M(19.0f), 0, 0, 0);
        addView(mi2Var, euh.t(-2, 20, 5, 0, -2, 0, 0));
        a(false);
        setPadding(nm.M(15.0f), nm.M(4.0f), nm.M(15.0f), nm.M(4.0f));
    }

    public final void a(boolean z) {
        boolean z2;
        long j;
        boolean z3;
        htc htcVar;
        int i = this.b;
        h7b v = h7b.v(i, false);
        mi2 mi2Var = this.c;
        mi2Var.a();
        if (this.a == t9f.h(i).e()) {
            z3 = !v.e;
            j = v.m().amount;
        } else {
            yid h = bv0.g(i).h(this.a, false);
            if (h != null && h.status != null) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (h != null && (htcVar = h.status) != null) {
                j = htcVar.current_balance.amount;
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
            ofFloat.addUpdateListener(new f8a(this, (byte) 21));
            this.f.addListener(new eza(this, (byte) 2));
            this.f.setDuration(320L);
            this.f.setInterpolator(new OvershootInterpolator());
            this.f.start();
        }
        if (z3) {
            if (this.d == null) {
                SpannableString spannableString = new SpannableString("x");
                this.d = spannableString;
                spannableString.setSpan(new xh6(nm.M(48.0f), mi2Var), 0, this.d.length(), 33);
            }
            mi2Var.c(this.d, z, true);
            this.e = -1L;
            return;
        }
        mi2Var.setText(fj6.E(j, ' '));
        this.e = j;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.E3) {
            a(true);
        } else if (i == ex7.I3 && ((Long) objArr[0]).longValue() == this.a) {
            a(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        int i = this.b;
        ex7.f(i).b(this, ex7.E3);
        ex7.f(i).b(this, ex7.I3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.b;
        ex7.f(i).n(this, ex7.E3);
        ex7.f(i).n(this, ex7.I3);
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
