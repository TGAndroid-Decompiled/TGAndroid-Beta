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
public final class x4b extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        float f;
        int i;
        y4b y4bVar = (y4b) view;
        TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) cecVar.H;
        ura uraVar = y4bVar.d;
        bf0 bf0Var = y4bVar.c;
        stb stbVar = y4bVar.b;
        TextView textView = y4bVar.f;
        TextView textView2 = y4bVar.e;
        TextView textView3 = y4bVar.h;
        TextView textView4 = y4bVar.n;
        long n = vh3.n(starsSubscription.peer);
        y4bVar.r = !TextUtils.isEmpty(starsSubscription.title);
        int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        int i3 = y4bVar.a;
        if (i2 < 0) {
            TLRPC.Chat M0 = ah7.s1(i3).M0(Long.valueOf(-n));
            pc0 pc0Var = new pc0((stb) null);
            pc0Var.p(M0);
            bf0Var.g(M0, pc0Var);
            if (M0 != null) {
                r = M0.title;
            } else {
                r = null;
            }
            z2 = false;
        } else {
            TLRPC.User X1 = ah7.s1(i3).X1(Long.valueOf(n));
            pc0 pc0Var2 = new pc0((stb) null);
            pc0Var2.q(X1);
            bf0Var.g(X1, pc0Var2);
            r = mhc.r(X1);
            z2 = !mhc.v(X1);
        }
        long currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
        uraVar.l(a10.f(uraVar, r, false, null, 0), false);
        if (!TextUtils.isEmpty(starsSubscription.title)) {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (starsSubscription.photo != null) {
                mr5 mr5Var = new mr5(14.0f, i3, textView2);
                mr5Var.a(4.0f);
                mr5Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(mr5Var, 0, 1, 33);
                mr5Var.b.d0(er5.p(b4d.c(starsSubscription.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(a10.f(uraVar, starsSubscription.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        } else {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        }
        if (y4bVar.r) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView.setTextSize(1, f);
        int i4 = 2131744630;
        if (!starsSubscription.canceled && !starsSubscription.bot_canceled) {
            long j2 = starsSubscription.until_date;
            if (j2 < j) {
                textView.setText(qf6.a0(null, null, 2131744630, qf6.u(j2, false)));
                textView3.setVisibility(8);
                op8.x(textView4, wtb.nk, stbVar, null, 2131744612);
            } else {
                textView.setText(qf6.a0(null, null, 2131744617, qf6.u(j2, false)));
                textView3.setVisibility(0);
                textView3.setText(f5b.b1(false, "⭐️ " + Long.toString(starsSubscription.pricing.amount), 0.8f, null));
                uub.X(textView4, wtb.z6, stbVar);
                int i5 = starsSubscription.pricing.period;
                if (i5 == 2592000) {
                    textView4.setText(qf6.M0(2131744696, null));
                } else if (i5 == 60) {
                    textView4.setText("per minute");
                } else if (i5 == 300) {
                    textView4.setText("per 5 minutes");
                }
            }
        } else {
            long j3 = starsSubscription.until_date;
            if (j3 >= j) {
                i4 = 2131744624;
            }
            textView.setText(qf6.a0(null, null, i4, qf6.u(j3, false)));
            textView3.setVisibility(8);
            uub.X(textView4, wtb.nk, stbVar);
            if (starsSubscription.bot_canceled) {
                if (z3) {
                    i = 2131744615;
                } else {
                    i = 2131744614;
                }
            } else {
                i = 2131744613;
            }
            textView4.setText(qf6.M0(i, null));
        }
        y4bVar.s = z;
        y4bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new y4b(i, stbVar, context);
    }

    @Override
    public final boolean e(cec cecVar, cec cecVar2) {
        Object obj = cecVar.H;
        if (obj instanceof TL_stars.StarsSubscription) {
            Object obj2 = cecVar2.H;
            if (obj2 instanceof TL_stars.StarsSubscription) {
                return TextUtils.equals(((TL_stars.StarsSubscription) obj).id, ((TL_stars.StarsSubscription) obj2).id);
            }
            return false;
        }
        return false;
    }
}
