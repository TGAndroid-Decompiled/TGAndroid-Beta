package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class xg1 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        Object obj = hdcVar.H;
        int i5 = 0;
        if (obj instanceof TL_payments.connectedBotStarRef) {
            yg1 yg1Var = (yg1) view;
            TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
            boolean z2 = hdcVar.s;
            atb atbVar = yg1Var.b;
            View view2 = yg1Var.e;
            ImageView imageView = yg1Var.f;
            TLRPC.User X1 = fg7.s1(yg1Var.a).X1(Long.valueOf(connectedbotstarref.bot_id));
            bc0 bc0Var = new bc0((atb) null);
            bc0Var.q(X1);
            yg1Var.c.g(X1, bc0Var);
            TextView textView = yg1Var.h;
            textView.setText(yw3.m(rgc.r(X1), textView.getPaint().getFontMetricsInt(), false, null, 0));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (connectedbotstarref.commission_permille > 0) {
                spannableStringBuilder.append((CharSequence) " d");
                jh4 jh4Var = new jh4();
                int i6 = etb.lk;
                jh4Var.f = etb.v0(i6, null);
                jh4Var.r = i6;
                jh4Var.s = null;
                jh4Var.n = true;
                jh4Var.w = bc.J0(connectedbotstarref.commission_permille);
                if (jh4Var.c != null) {
                    jh4Var.c = null;
                    jh4Var.a();
                }
                spannableStringBuilder.setSpan(jh4Var, 1, 2, 33);
            }
            int i7 = connectedbotstarref.duration_months;
            if (i7 == 0) {
                spannableStringBuilder.append((CharSequence) ue6.M0(2131748732, null));
            } else if (i7 >= 12 && i7 % 12 == 0) {
                spannableStringBuilder.append((CharSequence) ue6.G(i7 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder.append((CharSequence) ue6.G(i7, "Months", new Object[0]));
            }
            yg1Var.n.setText(spannableStringBuilder);
            ImageView imageView2 = yg1Var.r;
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            imageView2.setVisibility(i);
            yg1Var.d.setVisibility(0);
            imageView.setVisibility(0);
            view2.setVisibility(0);
            int M = gl.M(9.665f);
            if (connectedbotstarref.revoked) {
                i2 = etb.nk;
            } else {
                i2 = etb.lk;
            }
            ShapeDrawable K = etb.K(M, etb.v0(i2, atbVar));
            if (connectedbotstarref.revoked) {
                i3 = etb.nk;
            } else {
                i3 = etb.lk;
            }
            ytb M2 = cub.M(i3);
            view2.setBackground(K);
            cub.j(view2, K, M2, null, atbVar);
            if (connectedbotstarref.revoked) {
                i4 = 2131232214;
            } else {
                i4 = 2131232208;
            }
            imageView.setImageResource(i4);
            float f2 = 0.6f;
            if (connectedbotstarref.revoked) {
                f = 0.8f;
            } else {
                f = 0.6f;
            }
            imageView.setScaleX(f);
            if (connectedbotstarref.revoked) {
                f2 = 0.8f;
            }
            imageView.setScaleY(f2);
            yg1Var.s = z;
            yg1Var.setWillNotDraw(!z);
        } else if (obj instanceof TL_payments.starRefProgram) {
            yg1 yg1Var2 = (yg1) view;
            TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
            boolean z3 = hdcVar.s;
            TLRPC.User X12 = fg7.s1(yg1Var2.a).X1(Long.valueOf(starrefprogram.bot_id));
            bc0 bc0Var2 = new bc0((atb) null);
            bc0Var2.q(X12);
            yg1Var2.c.g(X12, bc0Var2);
            yg1Var2.h.setText(rgc.r(X12));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (starrefprogram.commission_permille > 0) {
                spannableStringBuilder2.append((CharSequence) " d");
                jh4 jh4Var2 = new jh4();
                int i8 = etb.lk;
                jh4Var2.f = etb.v0(i8, null);
                jh4Var2.r = i8;
                jh4Var2.s = null;
                jh4Var2.n = true;
                jh4Var2.w = bc.J0(starrefprogram.commission_permille);
                if (jh4Var2.c != null) {
                    jh4Var2.c = null;
                    jh4Var2.a();
                }
                spannableStringBuilder2.setSpan(jh4Var2, 1, 2, 33);
            }
            int i9 = starrefprogram.duration_months;
            if (i9 == 0) {
                spannableStringBuilder2.append((CharSequence) ue6.M0(2131748732, null));
            } else if (i9 >= 12 && i9 % 12 == 0) {
                spannableStringBuilder2.append((CharSequence) ue6.G(i9 / 12, "Years", new Object[0]));
            } else {
                spannableStringBuilder2.append((CharSequence) ue6.G(i9, "Months", new Object[0]));
            }
            yg1Var2.n.setText(spannableStringBuilder2);
            ImageView imageView3 = yg1Var2.r;
            if (!z3) {
                i5 = 8;
            }
            imageView3.setVisibility(i5);
            yg1Var2.d.setVisibility(8);
            yg1Var2.f.setVisibility(8);
            yg1Var2.e.setVisibility(8);
            yg1Var2.s = z;
            yg1Var2.setWillNotDraw(!z);
        }
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new yg1(i, atbVar, context);
    }
}
