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
public final class z1b extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        float f;
        int i;
        a2b a2bVar = (a2b) view;
        TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) ebcVar.H;
        yoa yoaVar = a2bVar.d;
        df0 df0Var = a2bVar.c;
        wqb wqbVar = a2bVar.b;
        TextView textView = a2bVar.f;
        TextView textView2 = a2bVar.e;
        TextView textView3 = a2bVar.h;
        TextView textView4 = a2bVar.n;
        long n = fh3.n(starsSubscription.peer);
        a2bVar.r = !TextUtils.isEmpty(starsSubscription.title);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        int i3 = a2bVar.a;
        if (i2 < 0) {
            TLRPC.Chat N0 = ye7.t1(i3).N0(Long.valueOf(-n));
            rc0 rc0Var = new rc0((wqb) null);
            rc0Var.p(N0);
            df0Var.g(N0, rc0Var);
            if (N0 != null) {
                r = N0.title;
            } else {
                r = null;
            }
            z2 = false;
        } else {
            TLRPC.User Y1 = ye7.t1(i3).Y1(Long.valueOf(n));
            rc0 rc0Var2 = new rc0((wqb) null);
            rc0Var2.q(Y1);
            df0Var.g(Y1, rc0Var2);
            r = nec.r(Y1);
            z2 = !nec.v(Y1);
        }
        long currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
        yoaVar.l(b10.f(yoaVar, r, false, null, 0), false);
        if (!TextUtils.isEmpty(starsSubscription.title)) {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (starsSubscription.photo != null) {
                mp5 mp5Var = new mp5(14.0f, i3, textView2);
                mp5Var.a(4.0f);
                mp5Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(mp5Var, 0, 1, 33);
                mp5Var.b.d0(ep5.p(r0d.c(starsSubscription.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(b10.f(yoaVar, starsSubscription.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        } else {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        }
        if (a2bVar.r) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView.setTextSize(1, f);
        int i4 = 2131744615;
        if (!starsSubscription.canceled && !starsSubscription.bot_canceled) {
            long j2 = starsSubscription.until_date;
            if (j2 < j) {
                textView.setText(nd6.a0(null, null, 2131744615, nd6.u(j2, false)));
                textView3.setVisibility(8);
                um8.x(textView4, brb.nk, wqbVar, null, 2131744597);
            } else {
                textView.setText(nd6.a0(null, null, 2131744602, nd6.u(j2, false)));
                textView3.setVisibility(0);
                textView3.setText(h2b.b1(false, "⭐️ " + Long.toString(starsSubscription.pricing.amount), 0.8f, null));
                asb.X(textView4, brb.z6, wqbVar);
                int i5 = starsSubscription.pricing.period;
                if (i5 == 2592000) {
                    textView4.setText(nd6.M0(2131744681, null));
                } else if (i5 == 60) {
                    textView4.setText("per minute");
                } else if (i5 == 300) {
                    textView4.setText("per 5 minutes");
                }
            }
        } else {
            long j3 = starsSubscription.until_date;
            if (j3 >= j) {
                i4 = 2131744609;
            }
            textView.setText(nd6.a0(null, null, i4, nd6.u(j3, false)));
            textView3.setVisibility(8);
            asb.X(textView4, brb.nk, wqbVar);
            if (starsSubscription.bot_canceled) {
                if (z3) {
                    i = 2131744600;
                } else {
                    i = 2131744599;
                }
            } else {
                i = 2131744598;
            }
            textView4.setText(nd6.M0(i, null));
        }
        a2bVar.s = z;
        a2bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new a2b(i, wqbVar, context);
    }

    @Override
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        Object obj = ebcVar.H;
        if (obj instanceof TL_stars.StarsSubscription) {
            Object obj2 = ebcVar2.H;
            if (obj2 instanceof TL_stars.StarsSubscription) {
                return TextUtils.equals(((TL_stars.StarsSubscription) obj).id, ((TL_stars.StarsSubscription) obj2).id);
            }
            return false;
        }
        return false;
    }
}
