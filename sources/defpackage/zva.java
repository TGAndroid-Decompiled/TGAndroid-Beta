package defpackage;

import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class zva implements yjf {
    public final byte a;
    public final zxa b;
    public final i15[] c;

    public zva(zxa zxaVar, i15[] i15VarArr, byte b) {
        this.a = b;
        this.b = zxaVar;
        this.c = i15VarArr;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        i15[] i15VarArr = this.c;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                i15 i15Var = i15VarArr[0];
                if (i15Var != null) {
                    i15Var.dismiss();
                }
                this.b.N1(l.longValue());
                return;
            default:
                Long l2 = (Long) obj;
                int i = (l2.longValue() > (-97L) ? 1 : (l2.longValue() == (-97L) ? 0 : -1));
                zxa zxaVar = this.b;
                if (i == 0) {
                    i15 i15Var2 = i15VarArr[0];
                    nxc B1 = zxaVar.B1();
                    if (zxaVar.J2() != null && B1 != null && !TextUtils.isEmpty(B1.slug)) {
                        long e = zhf.h(zxaVar.a).e();
                        TextView textView = new TextView(zxaVar.getContext());
                        textView.setTextSize(1, 13.0f);
                        int i2 = ave.l5;
                        bwe.X(textView, i2, zxaVar.K0);
                        textView.setGravity(17);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new je6(pm.M(160.0f), textView), 0, spannableStringBuilder.length(), 33);
                        textView.setText(spannableStringBuilder);
                        drd[] drdVarArr = new drd[1];
                        long[] jArr = new long[1];
                        Runnable[] runnableArr = new Runnable[1];
                        boolean[] zArr = new boolean[1];
                        ?? tLMethod = new TLMethod();
                        tLMethod.peer = gg7.w1(zxaVar.a).n1(e);
                        tLMethod.slug = B1.slug;
                        ConnectionsManager.getInstance(zxaVar.a).sendRequestTyped(tLMethod, new mc((byte) 0), new a95(zxaVar, zArr, textView, drdVarArr, runnableArr, jArr, (byte) 5));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zxaVar.K0, zxaVar.getContext());
                        String M0 = rf6.M0(2131749985, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = rf6.M0(2131749983, null);
                        s8d f = zhf.h(zxaVar.a).f();
                        LinearLayout linearLayout = new LinearLayout(zxaVar.getContext());
                        linearLayout.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(zxaVar.getContext());
                        int M = pm.M(20.0f);
                        int i3 = ave.d5;
                        ShapeDrawable Z = ave.Z(M, ave.q1(0.045f, ave.u0(i3, zxaVar.K0)));
                        xve K = bwe.K(0.045f, i3);
                        wue wueVar = zxaVar.K0;
                        frameLayout.setBackground(Z);
                        bwe.j(frameLayout, Z, K, null, wueVar);
                        wf0 wf0Var = new wf0(zxaVar.getContext());
                        wf0Var.setRoundRadius(pm.M(21.0f));
                        nd0 nd0Var = new nd0((wue) null);
                        nd0Var.p(f);
                        wf0Var.g(f, nd0Var);
                        frameLayout.addView(wf0Var, g2i.d(42, 42.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(zxaVar.getContext());
                        os2.t(textView2, 1, 16.0f);
                        bwe.X(textView2, i3, zxaVar.K0);
                        textView2.setSingleLine();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView2.setEllipsize(truncateAt);
                        textView2.setText(wx3.m(iif.r(f), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        frameLayout.addView(textView2, g2i.d(-1, -2.0f, 51, 66.0f, 11.0f, 12.0f, 0.0f));
                        TextView textView3 = new TextView(zxaVar.getContext());
                        textView3.setTextSize(1, 14.0f);
                        bwe.X(textView3, i2, zxaVar.K0);
                        textView3.setSingleLine();
                        textView3.setEllipsize(truncateAt);
                        if (f != null) {
                            if (!TextUtils.isEmpty(f.phone)) {
                                oc8 g = oc8.g();
                                textView3.setText(g.f("+" + f.phone));
                            } else if (iif.p(f) != null) {
                                textView3.setText("@" + iif.p(f));
                            }
                        }
                        frameLayout.addView(textView3, g2i.d(-1, -2.0f, 51, 66.0f, 33.0f, 12.0f, 0.0f));
                        linearLayout.addView(frameLayout, g2i.k(20.0f, 0.0f, 20.0f, 16.0f, -1, 62));
                        TextView textView4 = new TextView(zxaVar.getContext());
                        textView4.setTextSize(1, 15.0f);
                        bwe.X(textView4, i3, zxaVar.K0);
                        dd8.o(textView4, 17, null, 2131749986);
                        linearLayout.addView(textView4, g2i.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(zxaVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        zxaVar.Y0(linearLayout2, 2131232281, 14, i2, rf6.M0(2131747903, null), true);
                        zxaVar.Y0(linearLayout2, 2131231840, 14, i2, rf6.M0(2131746207, null), false);
                        linearLayout.addView(linearLayout2, g2i.t(-2, -2, 1, 0, 7, 0, 3));
                        linearLayout.addView(textView, g2i.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        alertDialog$Builder.n(linearLayout);
                        bfVar.K = (byte) 20;
                        alertDialog$Builder.j(rf6.M0(2131749987, null), new jp1(zxaVar, e, drdVarArr, jArr, i15Var2));
                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                        bfVar.setOnDismissListener(new ah(zArr, runnableArr, (byte) 15));
                        bfVar.show();
                        return;
                    }
                    return;
                } else if (l2.longValue() != -99 && l2.longValue() != -98) {
                    long longValue = l2.longValue();
                    i15 i15Var3 = i15VarArr[0];
                    nxc B12 = zxaVar.B1();
                    if (zxaVar.J2() != null && B12 != null && !TextUtils.isEmpty(B12.slug)) {
                        bf bfVar2 = new bf(3, zxaVar.K0, zxaVar.getContext());
                        bfVar2.r(300L);
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.peer = gg7.w1(zxaVar.a).n1(longValue);
                        tLMethod2.slug = B12.slug;
                        ConnectionsManager.getInstance(zxaVar.a).sendRequestTyped(tLMethod2, new mc((byte) 0), new pn3(zxaVar, bfVar2, i15Var3, longValue));
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
