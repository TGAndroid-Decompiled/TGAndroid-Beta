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
public final class xxa {
    public final TL_stars.TL_starGiftUnique a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final trb g;
    public final id h;
    public final ck5 i;
    public final TextView j;
    public us0 k;
    public ie0 l;
    public TextView m;
    public FrameLayout n;
    public m01 o;
    public TLRPC.TL_textWithEntities p;
    public boolean q = true;
    public final HashMap r;
    public final HashSet s;
    public pj t;
    public ni5 u;

    public xxa(Context context, trb trbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, vxa vxaVar, int i, long j, String str, boolean z, ggc ggcVar) {
        TLObject M0;
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = tL_starGiftUnique;
        this.d = j;
        this.c = i;
        pj pjVar = vxaVar.a;
        this.t = pjVar;
        hashMap.put(pjVar, vxaVar);
        this.g = trbVar;
        this.e = str;
        boolean z2 = tL_starGiftUnique.resale_ton_only;
        this.f = !z2;
        if (j >= 0) {
            M0 = ef7.s1(i).X1(Long.valueOf(j));
        } else {
            M0 = ef7.s1(i).M0(Long.valueOf(-j));
        }
        LinearLayout i2 = jl9.i(context, 1);
        wxa wxaVar = new wxa(this, context);
        wxaVar.addView(i2, rwe.c(-2.0f, -1));
        if (!z2) {
            ck5 ck5Var = new ck5(context, trbVar);
            this.i = ck5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(xd6.M0(2131750230, null));
            arrayList.add(xd6.M0(2131750229, null));
            ck5Var.b(arrayList, new bf1(this, (byte) 6));
            i2.addView(ck5Var, rwe.t(-2, -2, 1, 18, 0, 18, 12));
        } else {
            this.i = null;
            TextView textView = new TextView(context);
            vsb.X(textView, xrb.y6, trbVar);
            ls2.q(14.0f, 1, 2131750228, textView, null);
            textView.setGravity(17);
            i2.addView(textView, rwe.t(-2, -2, 17, 24, 4, 24, 4));
        }
        i2.addView(new txa(context, tL_starGiftUnique, M0), rwe.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        vsb.X(textView2, xrb.j5, trbVar);
        textView2.setTextSize(1, 16.0f);
        i2.addView(textView2, rwe.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            fnb fnbVar = new fnb(context, trbVar);
            sya.a1(fnbVar, e1b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
            sya.a1(fnbVar, e1b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
            sya.a1(fnbVar, e1b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                di0.h();
                fnbVar.g(xd6.M0(2131749354, null), b00.i("~", di0.f(tL_starGiftUnique.value_currency, di0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, true)), null, null);
            }
            i2.addView(fnbVar, rwe.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        alertDialog$Builder.n(wxaVar);
        alertDialog$Builder.j("_", new eg(this, context, i, trbVar, ggcVar));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        boolean z2;
        vxa vxaVar;
        float f;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        String a0;
        String K;
        boolean z8;
        String a02;
        ni5 ni5Var;
        int i;
        pj pjVar = this.t;
        us0 us0Var = this.k;
        pj pjVar2 = pj.b;
        if (us0Var != null && pjVar == pjVar2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            vxaVar = null;
        } else {
            vxaVar = (vxa) this.r.get(pjVar);
        }
        TextView textView = this.j;
        ViewPropertyAnimator animate = textView.animate();
        if (vxaVar == null && !z2) {
            f = 0.25f;
        } else {
            f = 1.0f;
        }
        animate.alpha(f).start();
        if (vxaVar == null && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        textView.setEnabled(z3);
        TextView textView2 = this.m;
        if (vxaVar == null && !z2) {
            z4 = false;
        } else {
            z4 = true;
        }
        textView2.setEnabled(z4);
        ie0 ie0Var = this.l;
        if (this.k != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (ie0Var.n != z5) {
            ie0Var.n = z5;
            ie0Var.b();
        }
        ie0 ie0Var2 = this.l;
        if (ie0Var2.e != pjVar) {
            ie0Var2.e = pjVar;
            ie0Var2.b();
        }
        ck5 ck5Var = this.i;
        if (ck5Var != null) {
            if (pjVar == pjVar2) {
                i = 1;
            } else {
                i = 0;
            }
            ck5Var.a(i, z);
        }
        if (pjVar == pjVar2 && (ni5Var = this.u) != null && ni5Var.W) {
            ni5Var.f(true);
        }
        ie0 ie0Var3 = this.l;
        pj pjVar3 = pj.a;
        if (ie0Var3 != null) {
            if (pjVar == pjVar3) {
                ie0Var3.setOnClickListener(new iwa(this, (byte) 2));
            } else {
                ie0Var3.setOnClickListener(new x00((byte) 1));
            }
        }
        m01 m01Var = this.o;
        if (m01Var != null) {
            m01Var.a(false);
            this.o = null;
        }
        int i2 = this.c;
        String str = this.e;
        long j = this.d;
        if (z2) {
            String d = this.a.getResellAmount(pjVar2).d();
            if (j == wec.h(i2).e()) {
                z8 = true;
            } else {
                z8 = false;
            }
            this.m.setText(h3b.U0(xd6.a0(null, null, 2131750233, d), true));
            if (z8) {
                a02 = xd6.a0(null, null, 2131750225, d, str);
            } else {
                a02 = xd6.a0(null, null, 2131750221, d, str, ig3.s(j));
            }
            textView.setText(hl.T2(a02));
        } else if (vxaVar != null) {
            pj pjVar4 = vxaVar.a;
            oj ojVar = vxaVar.c;
            if (j == wec.h(i2).e()) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (pjVar4 == pjVar3) {
                boolean z9 = z6;
                this.m.setText(h3b.S0(xd6.H(',', "Gift2BuyDoPrice2", (int) ojVar.a())));
                z7 = z9;
                if (z9) {
                    K = xd6.K("Gift2BuyPriceSelfText", (int) ojVar.a(), ',', str);
                } else {
                    K = xd6.K("Gift2BuyPriceText", (int) ojVar.a(), ',', str, ig3.s(j));
                }
                textView.setText(hl.T2(K));
            } else {
                z7 = z6;
            }
            if (pjVar4 == pjVar2) {
                this.m.setText(h3b.U0(xd6.a0(null, null, 2131750233, ojVar.d()), true));
                if (z7) {
                    a0 = xd6.a0(null, null, 2131750225, ojVar.d(), str);
                } else {
                    a0 = xd6.a0(null, null, 2131750221, ojVar.d(), str, ig3.s(j));
                }
                textView.setText(hl.T2(a0));
            }
        } else {
            m01 g = this.h.g(-1, false, false);
            this.o = g;
            g.d();
            if (this.s.add(pjVar)) {
                e1b.u(i2, pjVar).E(this.a, this.d, this.p, this.q, new wu9(this, pjVar, (byte) 12));
            }
        }
    }

    public final void b() {
        id idVar = this.h;
        idVar.Y0 = true;
        idVar.show();
        this.m = (TextView) idVar.c(-1);
        this.l = idVar.a1;
        this.n = idVar.Z0;
        ck5 ck5Var = this.i;
        if (ck5Var != null && this.k == null) {
            ck5Var.setVisibility(8);
            this.t = pj.a;
        }
        if (this.n != null && this.f && this.k != null) {
            ni5 ni5Var = new ni5(this.b, 3);
            ni5Var.q(true);
            ni5Var.L = Layout.Alignment.ALIGN_NORMAL;
            ni5Var.d = 5000L;
            ni5Var.u(xd6.M0(2131750227, null));
            ni5Var.w();
            this.u = ni5Var;
            ni5Var.setPadding(hl.M(7.33f), 0, hl.M(7.33f), 0);
            this.n.addView(this.u, rwe.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
