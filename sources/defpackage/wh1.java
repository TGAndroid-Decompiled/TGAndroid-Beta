package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class wh1 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        Object obj = d3fVar.H;
        int i5 = 0;
        if (obj instanceof qxb) {
            xh1 xh1Var = (xh1) view;
            qxb qxbVar = (qxb) obj;
            boolean z2 = d3fVar.s;
            wie wieVar = xh1Var.b;
            View view2 = xh1Var.e;
            ImageView imageView = xh1Var.f;
            qzc b2 = gj7.w1(xh1Var.a).b2(Long.valueOf(qxbVar.bot_id));
            sd0 sd0Var = new sd0((wie) null);
            sd0Var.p(b2);
            xh1Var.c.g(b2, sd0Var);
            TextView textView = xh1Var.h;
            textView.setText(nz3.m(n6f.r(b2), textView.getPaint().getFontMetricsInt(), false, null, 0));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (qxbVar.commission_permille > 0) {
                spannableStringBuilder.append((CharSequence) " d");
                fk4 fk4Var = new fk4();
                int i6 = aje.dk;
                fk4Var.f = aje.u0(i6, null);
                fk4Var.r = i6;
                fk4Var.s = null;
                fk4Var.n = true;
                fk4Var.w = dc.R0(qxbVar.commission_permille);
                if (fk4Var.c != null) {
                    fk4Var.c = null;
                    fk4Var.a();
                }
                spannableStringBuilder.setSpan(fk4Var, 1, 2, 33);
            }
            int i7 = qxbVar.duration_months;
            if (i7 == 0) {
                spannableStringBuilder.append((CharSequence) ki6.M0(2131748625, null));
            } else if (i7 >= 12 && i7 % 12 == 0) {
                spannableStringBuilder.append((CharSequence) ki6.G(i7 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder.append((CharSequence) ki6.G(i7, "Months", new Object[0]));
            }
            xh1Var.n.setText(spannableStringBuilder);
            ImageView imageView2 = xh1Var.r;
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            imageView2.setVisibility(i);
            xh1Var.d.setVisibility(0);
            imageView.setVisibility(0);
            view2.setVisibility(0);
            int M = nm.M(9.665f);
            if (qxbVar.revoked) {
                i2 = aje.fk;
            } else {
                i2 = aje.dk;
            }
            ShapeDrawable I = aje.I(M, aje.u0(i2, wieVar));
            if (qxbVar.revoked) {
                i3 = aje.fk;
            } else {
                i3 = aje.dk;
            }
            yje M2 = cke.M(i3);
            view2.setBackground(I);
            cke.j(view2, I, M2, null, wieVar);
            if (qxbVar.revoked) {
                i4 = 2131232221;
            } else {
                i4 = 2131232215;
            }
            imageView.setImageResource(i4);
            float f2 = 0.6f;
            if (qxbVar.revoked) {
                f = 0.8f;
            } else {
                f = 0.6f;
            }
            imageView.setScaleX(f);
            if (qxbVar.revoked) {
                f2 = 0.8f;
            }
            imageView.setScaleY(f2);
            xh1Var.s = z;
            xh1Var.setWillNotDraw(!z);
        } else if (obj instanceof kqc) {
            xh1 xh1Var2 = (xh1) view;
            kqc kqcVar = (kqc) obj;
            boolean z3 = d3fVar.s;
            qzc b22 = gj7.w1(xh1Var2.a).b2(Long.valueOf(kqcVar.bot_id));
            sd0 sd0Var2 = new sd0((wie) null);
            sd0Var2.p(b22);
            xh1Var2.c.g(b22, sd0Var2);
            xh1Var2.h.setText(n6f.r(b22));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (kqcVar.commission_permille > 0) {
                spannableStringBuilder2.append((CharSequence) " d");
                fk4 fk4Var2 = new fk4();
                int i8 = aje.dk;
                fk4Var2.f = aje.u0(i8, null);
                fk4Var2.r = i8;
                fk4Var2.s = null;
                fk4Var2.n = true;
                fk4Var2.w = dc.R0(kqcVar.commission_permille);
                if (fk4Var2.c != null) {
                    fk4Var2.c = null;
                    fk4Var2.a();
                }
                spannableStringBuilder2.setSpan(fk4Var2, 1, 2, 33);
            }
            int i9 = kqcVar.duration_months;
            if (i9 == 0) {
                spannableStringBuilder2.append((CharSequence) ki6.M0(2131748625, null));
            } else if (i9 >= 12 && i9 % 12 == 0) {
                spannableStringBuilder2.append((CharSequence) ki6.G(i9 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder2.append((CharSequence) ki6.G(i9, "Months", new Object[0]));
            }
            xh1Var2.n.setText(spannableStringBuilder2);
            ImageView imageView3 = xh1Var2.r;
            if (!z3) {
                i5 = 8;
            }
            imageView3.setVisibility(i5);
            xh1Var2.d.setVisibility(8);
            xh1Var2.f.setVisibility(8);
            xh1Var2.e.setVisibility(8);
            xh1Var2.s = z;
            xh1Var2.setWillNotDraw(!z);
        }
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new xh1(i, wieVar, context);
    }
}
