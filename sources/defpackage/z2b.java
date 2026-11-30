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
public final class z2b extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        float f;
        int i;
        a3b a3bVar = (a3b) view;
        TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) accVar.H;
        xpa xpaVar = a3bVar.d;
        de0 de0Var = a3bVar.c;
        trb trbVar = a3bVar.b;
        TextView textView = a3bVar.f;
        TextView textView2 = a3bVar.e;
        TextView textView3 = a3bVar.h;
        TextView textView4 = a3bVar.n;
        long n = ig3.n(starsSubscription.peer);
        a3bVar.r = !TextUtils.isEmpty(starsSubscription.title);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        int i3 = a3bVar.a;
        if (i2 < 0) {
            TLRPC.Chat M0 = ef7.s1(i3).M0(Long.valueOf(-n));
            rb0 rb0Var = new rb0((trb) null);
            rb0Var.p(M0);
            de0Var.g(M0, rb0Var);
            if (M0 != null) {
                r = M0.title;
            } else {
                r = null;
            }
            z2 = false;
        } else {
            TLRPC.User X1 = ef7.s1(i3).X1(Long.valueOf(n));
            rb0 rb0Var2 = new rb0((trb) null);
            rb0Var2.q(X1);
            de0Var.g(X1, rb0Var2);
            r = jfc.r(X1);
            z2 = !jfc.v(X1);
        }
        long currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
        xpaVar.l(b00.f(xpaVar, r, false, null, 0), false);
        if (!TextUtils.isEmpty(starsSubscription.title)) {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (starsSubscription.photo != null) {
                up5 up5Var = new up5(14.0f, i3, textView2);
                up5Var.a(4.0f);
                up5Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(up5Var, 0, 1, 33);
                up5Var.b.d0(mp5.p(y1d.c(starsSubscription.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(b00.f(xpaVar, starsSubscription.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        } else {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        }
        if (a3bVar.r) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView.setTextSize(1, f);
        int i4 = 2131744639;
        if (!starsSubscription.canceled && !starsSubscription.bot_canceled) {
            long j2 = starsSubscription.until_date;
            if (j2 < j) {
                textView.setText(xd6.a0(null, null, 2131744639, xd6.u(j2, false)));
                textView3.setVisibility(8);
                tn8.x(textView4, xrb.nk, trbVar, null, 2131744621);
            } else {
                textView.setText(xd6.a0(null, null, 2131744626, xd6.u(j2, false)));
                textView3.setVisibility(0);
                textView3.setText(h3b.a1(false, "⭐️ " + Long.toString(starsSubscription.pricing.amount), 0.8f, null));
                vsb.X(textView4, xrb.z6, trbVar);
                int i5 = starsSubscription.pricing.period;
                if (i5 == 2592000) {
                    textView4.setText(xd6.M0(2131744705, null));
                } else if (i5 == 60) {
                    textView4.setText("per minute");
                } else if (i5 == 300) {
                    textView4.setText("per 5 minutes");
                }
            }
        } else {
            long j3 = starsSubscription.until_date;
            if (j3 >= j) {
                i4 = 2131744633;
            }
            textView.setText(xd6.a0(null, null, i4, xd6.u(j3, false)));
            textView3.setVisibility(8);
            vsb.X(textView4, xrb.nk, trbVar);
            if (starsSubscription.bot_canceled) {
                if (z3) {
                    i = 2131744624;
                } else {
                    i = 2131744623;
                }
            } else {
                i = 2131744622;
            }
            textView4.setText(xd6.M0(i, null));
        }
        a3bVar.s = z;
        a3bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new a3b(i, trbVar, context);
    }

    @Override
    public final boolean e(acc accVar, acc accVar2) {
        Object obj = accVar.H;
        if (obj instanceof TL_stars.StarsSubscription) {
            Object obj2 = accVar2.H;
            if (obj2 instanceof TL_stars.StarsSubscription) {
                return TextUtils.equals(((TL_stars.StarsSubscription) obj).id, ((TL_stars.StarsSubscription) obj2).id);
            }
            return false;
        }
        return false;
    }
}
