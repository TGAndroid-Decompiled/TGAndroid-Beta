package defpackage;

import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class y0b implements xkc {
    public final byte a;
    public final d3b b;
    public final d25[] c;

    public y0b(d3b d3bVar, d25[] d25VarArr, byte b) {
        this.a = b;
        this.b = d3bVar;
        this.c = d25VarArr;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        d25[] d25VarArr = this.c;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                d25 d25Var = d25VarArr[0];
                if (d25Var != null) {
                    d25Var.dismiss();
                }
                this.b.J1(l.longValue());
                return;
            default:
                Long l2 = (Long) obj;
                int i = (l2.longValue() > (-97L) ? 1 : (l2.longValue() == (-97L) ? 0 : -1));
                d3b d3bVar = this.b;
                if (i == 0) {
                    d25 d25Var2 = d25VarArr[0];
                    TL_stars.TL_starGiftUnique x1 = d3bVar.x1();
                    if (d3bVar.C2() != null && x1 != null && !TextUtils.isEmpty(x1.slug)) {
                        long e = djc.h(d3bVar.a).e();
                        TextView textView = new TextView(d3bVar.getContext());
                        textView.setTextSize(1, 13.0f);
                        int i2 = jwb.r5;
                        hxb.X(textView, i2, d3bVar.H0);
                        textView.setGravity(17);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new sg6(am.M(160.0f), textView), 0, spannableStringBuilder.length(), 33);
                        textView.setText(spannableStringBuilder);
                        TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr = new TL_stars.starGiftDepositPayload[1];
                        long[] jArr = new long[1];
                        Runnable[] runnableArr = new Runnable[1];
                        boolean[] zArr = new boolean[1];
                        TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
                        depositstargift.peer = li7.s1(d3bVar.a).j1(e);
                        depositstargift.slug = x1.slug;
                        ConnectionsManager.getInstance(d3bVar.a).sendRequestTyped(depositstargift, new sc((byte) 0), new l95(d3bVar, zArr, textView, stargiftdepositpayloadArr, runnableArr, jArr, (byte) 5));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, d3bVar.H0, d3bVar.getContext());
                        String M0 = jh6.M0(2131750060, null);
                        ce ceVar = alertDialog$Builder.a;
                        ceVar.S = M0;
                        ceVar.U = jh6.M0(2131750058, null);
                        TLRPC.User f = djc.h(d3bVar.a).f();
                        LinearLayout linearLayout = new LinearLayout(d3bVar.getContext());
                        linearLayout.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(d3bVar.getContext());
                        int M = am.M(20.0f);
                        int i3 = jwb.j5;
                        ShapeDrawable b0 = jwb.b0(M, jwb.r1(0.045f, jwb.w0(i3, d3bVar.H0)));
                        dxb K = hxb.K(0.045f, i3);
                        ewb ewbVar = d3bVar.H0;
                        frameLayout.setBackground(b0);
                        hxb.j(frameLayout, b0, K, null, ewbVar);
                        lf0 lf0Var = new lf0(d3bVar.getContext());
                        lf0Var.setRoundRadius(am.M(21.0f));
                        zc0 zc0Var = new zc0((ewb) null);
                        zc0Var.q(f);
                        lf0Var.g(f, zc0Var);
                        frameLayout.addView(lf0Var, b1f.d(42, 42.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(d3bVar.getContext());
                        ku2.s(textView2, 1, 16.0f);
                        hxb.X(textView2, i3, d3bVar.H0);
                        textView2.setSingleLine();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView2.setEllipsize(truncateAt);
                        textView2.setText(ay3.m(rjc.r(f), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        frameLayout.addView(textView2, b1f.d(-1, -2.0f, 51, 66.0f, 11.0f, 12.0f, 0.0f));
                        TextView textView3 = new TextView(d3bVar.getContext());
                        textView3.setTextSize(1, 14.0f);
                        hxb.X(textView3, i2, d3bVar.H0);
                        textView3.setSingleLine();
                        textView3.setEllipsize(truncateAt);
                        if (f != null) {
                            if (!TextUtils.isEmpty(f.phone)) {
                                qe8 g = qe8.g();
                                textView3.setText(g.f("+" + f.phone));
                            } else if (rjc.p(f) != null) {
                                textView3.setText("@" + rjc.p(f));
                            }
                        }
                        frameLayout.addView(textView3, b1f.d(-1, -2.0f, 51, 66.0f, 33.0f, 12.0f, 0.0f));
                        linearLayout.addView(frameLayout, b1f.k(20.0f, 0.0f, 20.0f, 16.0f, -1, 62));
                        TextView textView4 = new TextView(d3bVar.getContext());
                        textView4.setTextSize(1, 15.0f);
                        hxb.X(textView4, i3, d3bVar.H0);
                        gp9.q(textView4, 17, null, 2131750061);
                        linearLayout.addView(textView4, b1f.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(d3bVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        d3bVar.W0(linearLayout2, 2131232276, 14, i2, jh6.M0(2131748029, null), true);
                        d3bVar.W0(linearLayout2, 2131231835, 14, i2, jh6.M0(2131746334, null), false);
                        linearLayout.addView(linearLayout2, b1f.t(-2, -2, 1, 0, 7, 0, 3));
                        linearLayout.addView(textView, b1f.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        alertDialog$Builder.n(linearLayout);
                        ceVar.H = (byte) 20;
                        alertDialog$Builder.j(jh6.M0(2131750062, null), new yp1(d3bVar, e, stargiftdepositpayloadArr, jArr, d25Var2));
                        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                        ceVar.setOnDismissListener(new ag(zArr, runnableArr, (byte) 15));
                        ceVar.show();
                        return;
                    }
                    return;
                } else if (l2.longValue() != -99 && l2.longValue() != -98) {
                    long longValue = l2.longValue();
                    d25 d25Var3 = d25VarArr[0];
                    TL_stars.TL_starGiftUnique x12 = d3bVar.x1();
                    if (d3bVar.C2() != null && x12 != null && !TextUtils.isEmpty(x12.slug)) {
                        ce ceVar2 = new ce(3, d3bVar.H0, d3bVar.getContext());
                        ceVar2.r(300L);
                        TL_stars.depositStarGift depositstargift2 = new TL_stars.depositStarGift();
                        depositstargift2.peer = li7.s1(d3bVar.a).j1(longValue);
                        depositstargift2.slug = x12.slug;
                        ConnectionsManager.getInstance(d3bVar.a).sendRequestTyped(depositstargift2, new sc((byte) 0), new fo3(d3bVar, ceVar2, d25Var3, longValue));
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
