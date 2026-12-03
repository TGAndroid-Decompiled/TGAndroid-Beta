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
public final class vza {
    public final TL_stars.TL_starGiftUnique a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final stb g;
    public final qd h;
    public final vl5 i;
    public final TextView j;
    public tt0 k;
    public gf0 l;
    public TextView m;
    public FrameLayout n;
    public k11 o;
    public TLRPC.TL_textWithEntities p;
    public boolean q = true;
    public final HashMap r;
    public final HashSet s;
    public xj t;
    public gk5 u;

    public vza(Context context, stb stbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, tza tzaVar, int i, long j, String str, boolean z, jic jicVar) {
        TLObject M0;
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = tL_starGiftUnique;
        this.d = j;
        this.c = i;
        xj xjVar = tzaVar.a;
        this.t = xjVar;
        hashMap.put(xjVar, tzaVar);
        this.g = stbVar;
        this.e = str;
        boolean z2 = tL_starGiftUnique.resale_ton_only;
        this.f = !z2;
        if (j >= 0) {
            M0 = ah7.s1(i).X1(Long.valueOf(j));
        } else {
            M0 = ah7.s1(i).M0(Long.valueOf(-j));
        }
        LinearLayout i2 = ep9.i(context, 1);
        uza uzaVar = new uza(this, context);
        uzaVar.addView(i2, sye.c(-2.0f, -1));
        if (!z2) {
            vl5 vl5Var = new vl5(context, stbVar);
            this.i = vl5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(qf6.M0(2131750230, null));
            arrayList.add(qf6.M0(2131750229, null));
            vl5Var.b(arrayList, new bg1(this, (byte) 6));
            i2.addView(vl5Var, sye.t(-2, -2, 1, 18, 0, 18, 12));
        } else {
            this.i = null;
            TextView textView = new TextView(context);
            uub.X(textView, wtb.y6, stbVar);
            zt2.q(14.0f, 1, 2131750228, textView, null);
            textView.setGravity(17);
            i2.addView(textView, sye.t(-2, -2, 17, 24, 4, 24, 4));
        }
        i2.addView(new rza(context, tL_starGiftUnique, M0), sye.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        uub.X(textView2, wtb.j5, stbVar);
        textView2.setTextSize(1, 16.0f);
        i2.addView(textView2, sye.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            epb epbVar = new epb(context, stbVar);
            q0b.U0(epbVar, c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
            q0b.U0(epbVar, c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
            q0b.U0(epbVar, c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                bj0.h();
                epbVar.g(qf6.M0(2131749354, null), a10.i("~", bj0.f(tL_starGiftUnique.value_currency, bj0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, true)), null, null);
            }
            i2.addView(epbVar, sye.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        alertDialog$Builder.n(uzaVar);
        alertDialog$Builder.j("_", new mg(this, context, i, stbVar, jicVar));
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        boolean z2;
        tza tzaVar;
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
        gk5 gk5Var;
        int i;
        xj xjVar = this.t;
        tt0 tt0Var = this.k;
        xj xjVar2 = xj.b;
        if (tt0Var != null && xjVar == xjVar2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            tzaVar = null;
        } else {
            tzaVar = (tza) this.r.get(xjVar);
        }
        TextView textView = this.j;
        ViewPropertyAnimator animate = textView.animate();
        if (tzaVar == null && !z2) {
            f = 0.25f;
        } else {
            f = 1.0f;
        }
        animate.alpha(f).start();
        if (tzaVar == null && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        textView.setEnabled(z3);
        TextView textView2 = this.m;
        if (tzaVar == null && !z2) {
            z4 = false;
        } else {
            z4 = true;
        }
        textView2.setEnabled(z4);
        gf0 gf0Var = this.l;
        if (this.k != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (gf0Var.n != z5) {
            gf0Var.n = z5;
            gf0Var.b();
        }
        gf0 gf0Var2 = this.l;
        if (gf0Var2.e != xjVar) {
            gf0Var2.e = xjVar;
            gf0Var2.b();
        }
        vl5 vl5Var = this.i;
        if (vl5Var != null) {
            if (xjVar == xjVar2) {
                i = 1;
            } else {
                i = 0;
            }
            vl5Var.a(i, z);
        }
        if (xjVar == xjVar2 && (gk5Var = this.u) != null && gk5Var.W) {
            gk5Var.f(true);
        }
        gf0 gf0Var3 = this.l;
        xj xjVar3 = xj.a;
        if (gf0Var3 != null) {
            if (xjVar == xjVar3) {
                gf0Var3.setOnClickListener(new gya(this, (byte) 2));
            } else {
                gf0Var3.setOnClickListener(new w10((byte) 1));
            }
        }
        k11 k11Var = this.o;
        if (k11Var != null) {
            k11Var.a(false);
            this.o = null;
        }
        int i2 = this.c;
        String str = this.e;
        long j = this.d;
        if (z2) {
            String d = this.a.getResellAmount(xjVar2).d();
            if (j == ygc.h(i2).e()) {
                z8 = true;
            } else {
                z8 = false;
            }
            this.m.setText(f5b.V0(qf6.a0(null, null, 2131750233, d), true));
            if (z8) {
                a02 = qf6.a0(null, null, 2131750225, d, str);
            } else {
                a02 = qf6.a0(null, null, 2131750221, d, str, vh3.s(j));
            }
            textView.setText(pl.U2(a02));
        } else if (tzaVar != null) {
            xj xjVar4 = tzaVar.a;
            wj wjVar = tzaVar.c;
            if (j == ygc.h(i2).e()) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (xjVar4 == xjVar3) {
                boolean z9 = z6;
                this.m.setText(f5b.T0(qf6.H(',', "Gift2BuyDoPrice2", (int) wjVar.a())));
                z7 = z9;
                if (z9) {
                    K = qf6.K("Gift2BuyPriceSelfText", (int) wjVar.a(), ',', str);
                } else {
                    K = qf6.K("Gift2BuyPriceText", (int) wjVar.a(), ',', str, vh3.s(j));
                }
                textView.setText(pl.U2(K));
            } else {
                z7 = z6;
            }
            if (xjVar4 == xjVar2) {
                this.m.setText(f5b.V0(qf6.a0(null, null, 2131750233, wjVar.d()), true));
                if (z7) {
                    a0 = qf6.a0(null, null, 2131750225, wjVar.d(), str);
                } else {
                    a0 = qf6.a0(null, null, 2131750221, wjVar.d(), str, vh3.s(j));
                }
                textView.setText(pl.U2(a0));
            }
        } else {
            k11 g = this.h.g(-1, false, false);
            this.o = g;
            g.d();
            if (this.s.add(xjVar)) {
                c3b.u(i2, xjVar).E(this.a, this.d, this.p, this.q, new pw9(this, xjVar, (byte) 12));
            }
        }
    }

    public final void b() {
        qd qdVar = this.h;
        qdVar.Y0 = true;
        qdVar.show();
        this.m = (TextView) qdVar.c(-1);
        this.l = qdVar.a1;
        this.n = qdVar.Z0;
        vl5 vl5Var = this.i;
        if (vl5Var != null && this.k == null) {
            vl5Var.setVisibility(8);
            this.t = xj.a;
        }
        if (this.n != null && this.f && this.k != null) {
            gk5 gk5Var = new gk5(this.b, 3);
            gk5Var.q(true);
            gk5Var.L = Layout.Alignment.ALIGN_NORMAL;
            gk5Var.d = 5000L;
            gk5Var.u(qf6.M0(2131750227, null));
            gk5Var.w();
            this.u = gk5Var;
            gk5Var.setPadding(pl.M(7.33f), 0, pl.M(7.33f), 0);
            this.n.addView(this.u, sye.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
