package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class w4b extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        float f;
        int i;
        x4b x4bVar = (x4b) view;
        TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) becVar.H;
        tra traVar = x4bVar.d;
        af0 af0Var = x4bVar.c;
        rtb rtbVar = x4bVar.b;
        TextView textView = x4bVar.f;
        TextView textView2 = x4bVar.e;
        TextView textView3 = x4bVar.h;
        TextView textView4 = x4bVar.n;
        long n = uh3.n(starsSubscription.peer);
        x4bVar.r = !TextUtils.isEmpty(starsSubscription.title);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        int i3 = x4bVar.a;
        if (i2 < 0) {
            TLRPC.Chat M0 = yg7.s1(i3).M0(Long.valueOf(-n));
            oc0 oc0Var = new oc0((rtb) null);
            oc0Var.p(M0);
            af0Var.g(M0, oc0Var);
            if (M0 != null) {
                r = M0.title;
            } else {
                r = null;
            }
            z2 = false;
        } else {
            TLRPC.User X1 = yg7.s1(i3).X1(Long.valueOf(n));
            oc0 oc0Var2 = new oc0((rtb) null);
            oc0Var2.q(X1);
            af0Var.g(X1, oc0Var2);
            r = lhc.r(X1);
            z2 = !lhc.v(X1);
        }
        long currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
        traVar.l(z00.f(traVar, r, false, null, 0), false);
        if (!TextUtils.isEmpty(starsSubscription.title)) {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (starsSubscription.photo != null) {
                kr5 kr5Var = new kr5(14.0f, i3, textView2);
                kr5Var.a(4.0f);
                kr5Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(kr5Var, 0, 1, 33);
                kr5Var.b.d0(cr5.p(a4d.c(starsSubscription.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(z00.f(traVar, starsSubscription.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        } else {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        }
        if (x4bVar.r) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView.setTextSize(1, f);
        int i4 = 2131744633;
        if (!starsSubscription.canceled && !starsSubscription.bot_canceled) {
            long j2 = starsSubscription.until_date;
            if (j2 < j) {
                textView.setText(of6.a0(null, null, 2131744633, of6.u(j2, false)));
                textView3.setVisibility(8);
                np8.x(textView4, wtb.nk, rtbVar, null, 2131744615);
            } else {
                textView.setText(of6.a0(null, null, 2131744620, of6.u(j2, false)));
                textView3.setVisibility(0);
                textView3.setText(e5b.b1(false, "⭐️ " + Long.toString(starsSubscription.pricing.amount), 0.8f, null));
                uub.X(textView4, wtb.z6, rtbVar);
                int i5 = starsSubscription.pricing.period;
                if (i5 == 2592000) {
                    textView4.setText(of6.M0(2131744699, null));
                } else if (i5 == 60) {
                    textView4.setText("per minute");
                } else if (i5 == 300) {
                    textView4.setText("per 5 minutes");
                }
            }
        } else {
            long j3 = starsSubscription.until_date;
            if (j3 >= j) {
                i4 = 2131744627;
            }
            textView.setText(of6.a0(null, null, i4, of6.u(j3, false)));
            textView3.setVisibility(8);
            uub.X(textView4, wtb.nk, rtbVar);
            if (starsSubscription.bot_canceled) {
                if (z3) {
                    i = 2131744618;
                } else {
                    i = 2131744617;
                }
            } else {
                i = 2131744616;
            }
            textView4.setText(of6.M0(i, null));
        }
        x4bVar.s = z;
        x4bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new x4b(i, rtbVar, context);
    }

    @Override
    public final boolean e(bec becVar, bec becVar2) {
        Object obj = becVar.H;
        if (obj instanceof TL_stars.StarsSubscription) {
            Object obj2 = becVar2.H;
            if (obj2 instanceof TL_stars.StarsSubscription) {
                return TextUtils.equals(((TL_stars.StarsSubscription) obj).id, ((TL_stars.StarsSubscription) obj2).id);
            }
            return false;
        }
        return false;
    }
}
