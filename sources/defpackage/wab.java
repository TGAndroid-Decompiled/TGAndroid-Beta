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
public final class wab extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        float f;
        int i;
        xab xabVar = (xab) view;
        TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) ykcVar.H;
        xxa xxaVar = xabVar.d;
        mf0 mf0Var = xabVar.c;
        k0c k0cVar = xabVar.b;
        TextView textView = xabVar.f;
        TextView textView2 = xabVar.e;
        TextView textView3 = xabVar.h;
        TextView textView4 = xabVar.n;
        long n = qi3.n(starsSubscription.peer);
        xabVar.r = !TextUtils.isEmpty(starsSubscription.title);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        int i3 = xabVar.a;
        if (i2 < 0) {
            TLRPC.Chat M0 = pk7.u1(i3).M0(Long.valueOf(-n));
            ad0 ad0Var = new ad0((k0c) null);
            ad0Var.p(M0);
            mf0Var.g(M0, ad0Var);
            if (M0 != null) {
                r = M0.title;
            } else {
                r = null;
            }
            z2 = false;
        } else {
            TLRPC.User Z1 = pk7.u1(i3).Z1(Long.valueOf(n));
            ad0 ad0Var2 = new ad0((k0c) null);
            ad0Var2.q(Z1);
            mf0Var.g(Z1, ad0Var2);
            r = moc.r(Z1);
            z2 = !moc.v(Z1);
        }
        long currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
        xxaVar.l(o40.f(xxaVar, r, false, null, 0), false);
        if (!TextUtils.isEmpty(starsSubscription.title)) {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (starsSubscription.photo != null) {
                nu5 nu5Var = new nu5(14.0f, i3, textView2);
                nu5Var.a(4.0f);
                nu5Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(nu5Var, 0, 1, 33);
                nu5Var.b.b0(gu5.p(vbd.c(starsSubscription.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(o40.f(xxaVar, starsSubscription.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        } else {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        }
        if (xabVar.r) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView.setTextSize(1, f);
        int i4 = 2131744471;
        if (!starsSubscription.canceled && !starsSubscription.bot_canceled) {
            long j2 = starsSubscription.until_date;
            if (j2 < j) {
                textView.setText(wi6.a0(null, null, 2131744471, wi6.u(j2, false)));
                textView3.setVisibility(8);
                vu8.y(textView4, p0c.fk, k0cVar, null, 2131744453);
            } else {
                textView.setText(wi6.a0(null, null, 2131744458, wi6.u(j2, false)));
                textView3.setVisibility(0);
                textView3.setText(fbb.c1(false, "⭐️ " + Long.toString(starsSubscription.pricing.amount), 0.8f, null));
                r1c.X(textView4, p0c.t6, k0cVar);
                int i5 = starsSubscription.pricing.period;
                if (i5 == 2592000) {
                    textView4.setText(wi6.M0(2131744537, null));
                } else if (i5 == 60) {
                    textView4.setText("per minute");
                } else if (i5 == 300) {
                    textView4.setText("per 5 minutes");
                }
            }
        } else {
            long j3 = starsSubscription.until_date;
            if (j3 >= j) {
                i4 = 2131744465;
            }
            textView.setText(wi6.a0(null, null, i4, wi6.u(j3, false)));
            textView3.setVisibility(8);
            r1c.X(textView4, p0c.fk, k0cVar);
            if (starsSubscription.bot_canceled) {
                if (z3) {
                    i = 2131744456;
                } else {
                    i = 2131744455;
                }
            } else {
                i = 2131744454;
            }
            textView4.setText(wi6.M0(i, null));
        }
        xabVar.s = z;
        xabVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new xab(i, k0cVar, context);
    }

    @Override
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        Object obj = ykcVar.H;
        if (obj instanceof TL_stars.StarsSubscription) {
            Object obj2 = ykcVar2.H;
            if (obj2 instanceof TL_stars.StarsSubscription) {
                return TextUtils.equals(((TL_stars.StarsSubscription) obj).id, ((TL_stars.StarsSubscription) obj2).id);
            }
            return false;
        }
        return false;
    }
}
