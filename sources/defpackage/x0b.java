package defpackage;

import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class x0b implements d8f {
    public final byte a;
    public final c3b b;
    public final z35[] c;

    public x0b(c3b c3bVar, z35[] z35VarArr, byte b) {
        this.a = b;
        this.b = c3bVar;
        this.c = z35VarArr;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        z35[] z35VarArr = this.c;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                z35 z35Var = z35VarArr[0];
                if (z35Var != null) {
                    z35Var.dismiss();
                }
                this.b.M1(l.longValue());
                return;
            default:
                Long l2 = (Long) obj;
                int i = (l2.longValue() > (-97L) ? 1 : (l2.longValue() == (-97L) ? 0 : -1));
                c3b c3bVar = this.b;
                if (i == 0) {
                    z35 z35Var2 = z35VarArr[0];
                    TL_stars.TL_starGiftUnique A1 = c3bVar.A1();
                    if (c3bVar.I2() != null && A1 != null && !TextUtils.isEmpty(A1.slug)) {
                        long e = b6f.h(c3bVar.a).e();
                        TextView textView = new TextView(c3bVar.getContext());
                        textView.setTextSize(1, 13.0f);
                        int i2 = aje.l5;
                        cke.X(textView, i2, c3bVar.K0);
                        textView.setGravity(17);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new th6(nm.M(160.0f), textView), 0, spannableStringBuilder.length(), 33);
                        textView.setText(spannableStringBuilder);
                        rfd[] rfdVarArr = new rfd[1];
                        long[] jArr = new long[1];
                        Runnable[] runnableArr = new Runnable[1];
                        boolean[] zArr = new boolean[1];
                        ?? tLMethod = new TLMethod();
                        tLMethod.peer = gj7.w1(c3bVar.a).n1(e);
                        tLMethod.slug = A1.slug;
                        ConnectionsManager.getInstance(c3bVar.a).sendRequestTyped(tLMethod, new lc((byte) 0), new pb5(c3bVar, zArr, textView, rfdVarArr, runnableArr, jArr, (byte) 5));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, c3bVar.K0, c3bVar.getContext());
                        String M0 = ki6.M0(2131749985, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = ki6.M0(2131749983, null);
                        qzc f = b6f.h(c3bVar.a).f();
                        LinearLayout linearLayout = new LinearLayout(c3bVar.getContext());
                        linearLayout.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(c3bVar.getContext());
                        int M = nm.M(20.0f);
                        int i3 = aje.d5;
                        ShapeDrawable Z = aje.Z(M, aje.q1(0.045f, aje.u0(i3, c3bVar.K0)));
                        yje K = cke.K(0.045f, i3);
                        wie wieVar = c3bVar.K0;
                        frameLayout.setBackground(Z);
                        cke.j(frameLayout, Z, K, null, wieVar);
                        cg0 cg0Var = new cg0(c3bVar.getContext());
                        cg0Var.setRoundRadius(nm.M(21.0f));
                        sd0 sd0Var = new sd0((wie) null);
                        sd0Var.p(f);
                        cg0Var.g(f, sd0Var);
                        frameLayout.addView(cg0Var, nqh.d(42, 42.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(c3bVar.getContext());
                        du2.t(textView2, 1, 16.0f);
                        cke.X(textView2, i3, c3bVar.K0);
                        textView2.setSingleLine();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView2.setEllipsize(truncateAt);
                        textView2.setText(nz3.m(n6f.r(f), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        frameLayout.addView(textView2, nqh.d(-1, -2.0f, 51, 66.0f, 11.0f, 12.0f, 0.0f));
                        TextView textView3 = new TextView(c3bVar.getContext());
                        textView3.setTextSize(1, 14.0f);
                        cke.X(textView3, i2, c3bVar.K0);
                        textView3.setSingleLine();
                        textView3.setEllipsize(truncateAt);
                        if (f != null) {
                            if (!TextUtils.isEmpty(f.phone)) {
                                sf8 g = sf8.g();
                                textView3.setText(g.f("+" + f.phone));
                            } else if (n6f.p(f) != null) {
                                textView3.setText("@" + n6f.p(f));
                            }
                        }
                        frameLayout.addView(textView3, nqh.d(-1, -2.0f, 51, 66.0f, 33.0f, 12.0f, 0.0f));
                        linearLayout.addView(frameLayout, nqh.k(20.0f, 0.0f, 20.0f, 16.0f, -1, 62));
                        TextView textView4 = new TextView(c3bVar.getContext());
                        textView4.setTextSize(1, 15.0f);
                        cke.X(textView4, i3, c3bVar.K0);
                        g59.p(textView4, 17, null, 2131749986);
                        linearLayout.addView(textView4, nqh.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(c3bVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        c3bVar.Y0(linearLayout2, 2131232281, 14, i2, ki6.M0(2131747936, null), true);
                        c3bVar.Y0(linearLayout2, 2131231840, 14, i2, ki6.M0(2131746240, null), false);
                        linearLayout.addView(linearLayout2, nqh.t(-2, -2, 1, 0, 7, 0, 3));
                        linearLayout.addView(textView, nqh.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        alertDialog$Builder.n(linearLayout);
                        zeVar.K = (byte) 20;
                        alertDialog$Builder.j(ki6.M0(2131749987, null), new aq1(c3bVar, e, rfdVarArr, jArr, z35Var2));
                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                        zeVar.setOnDismissListener(new yg(zArr, runnableArr, (byte) 15));
                        zeVar.show();
                        return;
                    }
                    return;
                } else if (l2.longValue() != -99 && l2.longValue() != -98) {
                    long longValue = l2.longValue();
                    z35 z35Var3 = z35VarArr[0];
                    TL_stars.TL_starGiftUnique A12 = c3bVar.A1();
                    if (c3bVar.I2() != null && A12 != null && !TextUtils.isEmpty(A12.slug)) {
                        ze zeVar2 = new ze(3, c3bVar.K0, c3bVar.getContext());
                        zeVar2.r(300L);
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.peer = gj7.w1(c3bVar.a).n1(longValue);
                        tLMethod2.slug = A12.slug;
                        ConnectionsManager.getInstance(c3bVar.a).sendRequestTyped(tLMethod2, new lc((byte) 0), new ep3(c3bVar, zeVar2, z35Var3, longValue));
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
