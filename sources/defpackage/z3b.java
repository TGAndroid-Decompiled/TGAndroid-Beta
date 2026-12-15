package defpackage;

import android.content.Context;
import android.text.Layout;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class z3b {
    public final TL_stars.TL_starGiftUnique a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final cyb g;
    public final de h;
    public final lo5 i;
    public final TextView j;
    public du0 k;
    public rf0 l;
    public TextView m;
    public FrameLayout n;
    public u11 o;
    public TLRPC.TL_textWithEntities p;
    public boolean q = true;
    public final HashMap r;
    public final HashSet s;
    public jk t;
    public xm5 u;

    public z3b(Context context, cyb cybVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, x3b x3bVar, int i, long j, String str, boolean z, vmc vmcVar) {
        TLObject M0;
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = tL_starGiftUnique;
        this.d = j;
        this.c = i;
        jk jkVar = x3bVar.a;
        this.t = jkVar;
        hashMap.put(jkVar, x3bVar);
        this.g = cybVar;
        this.e = str;
        boolean z2 = tL_starGiftUnique.resale_ton_only;
        this.f = !z2;
        if (j >= 0) {
            M0 = oj7.s1(i).X1(Long.valueOf(j));
        } else {
            M0 = oj7.s1(i).M0(Long.valueOf(-j));
        }
        LinearLayout i2 = ss9.i(context, 1);
        y3b y3bVar = new y3b(this, context);
        y3bVar.addView(i2, l3f.c(-2.0f, -1));
        if (!z2) {
            lo5 lo5Var = new lo5(context, cybVar);
            this.i = lo5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(ki6.M0(2131750228, null));
            arrayList.add(ki6.M0(2131750227, null));
            lo5Var.b(arrayList, new mg1(this, (byte) 6));
            i2.addView(lo5Var, l3f.t(-2, -2, 1, 18, 0, 18, 12));
        } else {
            this.i = null;
            TextView textView = new TextView(context);
            izb.X(textView, gyb.s6, cybVar);
            zu2.p(14.0f, 1, 2131750226, textView, null);
            textView.setGravity(17);
            i2.addView(textView, l3f.t(-2, -2, 17, 24, 4, 24, 4));
        }
        i2.addView(new v3b(context, tL_starGiftUnique, M0), l3f.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        izb.X(textView2, gyb.d5, cybVar);
        textView2.setTextSize(1, 16.0f);
        i2.addView(textView2, l3f.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            ptb ptbVar = new ptb(context, cybVar);
            v4b.U0(ptbVar, g7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
            v4b.U0(ptbVar, g7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
            v4b.U0(ptbVar, g7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                mj0.h();
                ptbVar.g(ki6.M0(2131749329, null), o40.j("~", mj0.f(tL_starGiftUnique.value_currency, mj0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, true)), null, null);
            }
            i2.addView(ptbVar, l3f.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cybVar, context);
        alertDialog$Builder.n(y3bVar);
        alertDialog$Builder.j("_", new yg(this, context, i, cybVar, vmcVar));
        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        boolean z2;
        x3b x3bVar;
        float f;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String a0;
        String K;
        boolean z7;
        String a02;
        xm5 xm5Var;
        int i;
        jk jkVar = this.t;
        du0 du0Var = this.k;
        jk jkVar2 = jk.b;
        if (du0Var != null && jkVar == jkVar2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            x3bVar = null;
        } else {
            x3bVar = (x3b) this.r.get(jkVar);
        }
        TextView textView = this.j;
        ViewPropertyAnimator animate = textView.animate();
        if (x3bVar == null && !z2) {
            f = 0.25f;
        } else {
            f = 1.0f;
        }
        animate.alpha(f).start();
        if (x3bVar == null && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        textView.setEnabled(z3);
        TextView textView2 = this.m;
        if (x3bVar == null && !z2) {
            z4 = false;
        } else {
            z4 = true;
        }
        textView2.setEnabled(z4);
        rf0 rf0Var = this.l;
        if (this.k != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (rf0Var.n != z5) {
            rf0Var.n = z5;
            rf0Var.b();
        }
        rf0 rf0Var2 = this.l;
        if (rf0Var2.e != jkVar) {
            rf0Var2.e = jkVar;
            rf0Var2.b();
        }
        lo5 lo5Var = this.i;
        if (lo5Var != null) {
            if (jkVar == jkVar2) {
                i = 1;
            } else {
                i = 0;
            }
            lo5Var.a(i, z);
        }
        if (jkVar == jkVar2 && (xm5Var = this.u) != null && xm5Var.W) {
            xm5Var.f(true);
        }
        rf0 rf0Var3 = this.l;
        jk jkVar3 = jk.a;
        if (rf0Var3 != null) {
            if (jkVar == jkVar3) {
                rf0Var3.setOnClickListener(new pra(this, (byte) 7));
            } else {
                rf0Var3.setOnClickListener(new f20((byte) 1));
            }
        }
        u11 u11Var = this.o;
        if (u11Var != null) {
            u11Var.a(false);
            this.o = null;
        }
        int i2 = this.c;
        String str = this.e;
        long j = this.d;
        if (z2) {
            String d = this.a.getResellAmount(jkVar2).d();
            if (j == ilc.h(i2).e()) {
                z7 = true;
            } else {
                z7 = false;
            }
            this.m.setText(m9b.W0(ki6.a0(null, null, 2131750231, d), true));
            if (z7) {
                a02 = ki6.a0(null, null, 2131750223, d, str);
            } else {
                a02 = ki6.a0(null, null, 2131750219, d, str, si3.s(j));
            }
            textView.setText(bm.V2(a02));
        } else if (x3bVar != null) {
            jk jkVar4 = x3bVar.a;
            ik ikVar = x3bVar.c;
            if (j == ilc.h(i2).e()) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (jkVar4 == jkVar3) {
                this.m.setText(m9b.U0(ki6.H(',', "Gift2BuyDoPrice2", (int) ikVar.a())));
                if (z6) {
                    K = ki6.K("Gift2BuyPriceSelfText", (int) ikVar.a(), ',', str);
                } else {
                    K = ki6.K("Gift2BuyPriceText", (int) ikVar.a(), ',', str, si3.s(j));
                }
                textView.setText(bm.V2(K));
            }
            if (jkVar4 == jkVar2) {
                this.m.setText(m9b.W0(ki6.a0(null, null, 2131750231, ikVar.d()), true));
                if (z6) {
                    a0 = ki6.a0(null, null, 2131750223, ikVar.d(), str);
                } else {
                    a0 = ki6.a0(null, null, 2131750219, ikVar.d(), str, si3.s(j));
                }
                textView.setText(bm.V2(a0));
            }
        } else {
            u11 h = this.h.h(-1, false, false);
            this.o = h;
            h.d();
            if (this.s.add(jkVar)) {
                g7b.u(i2, jkVar).E(this.a, this.d, this.p, this.q, new wo9(this, jkVar, (byte) 15));
            }
        }
    }

    public final void b() {
        de deVar = this.h;
        deVar.V0 = true;
        deVar.show();
        this.m = (TextView) deVar.d(-1);
        this.l = deVar.X0;
        this.n = deVar.W0;
        lo5 lo5Var = this.i;
        if (lo5Var != null && this.k == null) {
            lo5Var.setVisibility(8);
            this.t = jk.a;
        }
        if (this.n != null && this.f && this.k != null) {
            xm5 xm5Var = new xm5(this.b, 3);
            xm5Var.q(true);
            xm5Var.L = Layout.Alignment.ALIGN_NORMAL;
            xm5Var.d = 5000L;
            xm5Var.u(ki6.M0(2131750225, null));
            xm5Var.w();
            this.u = xm5Var;
            xm5Var.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
            this.n.addView(this.u, l3f.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
