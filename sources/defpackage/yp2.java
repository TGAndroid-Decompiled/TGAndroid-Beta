package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.ui.ActionBar.a;
public final class yp2 extends bq2 {
    public final df0 h;
    public final rc0 n;
    public final dq2 r;

    public yp2(dq2 dq2Var, Context context) {
        super(dq2Var, context);
        this.r = dq2Var;
        scc sccVar = new scc(context, dq2Var.a, 0, false, new rp2(dq2Var, (byte) 4), new sp2(dq2Var, (byte) 3), new sp2(dq2Var, (byte) 4), dq2Var.J0);
        this.d = sccVar;
        sccVar.t1();
        scc sccVar2 = this.d;
        sccVar2.g3.r = false;
        sccVar2.setClipToPadding(false);
        this.d.setPadding(0, 0, 0, hm.L(60.0f) + hm.n);
        hm.B2(this.b);
        this.c.addView(dq2Var.z1, dve.g());
        this.c.addView(this.d, dve.g());
        this.c.addView(dq2Var.B1, dve.g());
        a aVar = new a(context, dq2Var.J0);
        this.a = aVar;
        aVar.setOccupyStatusBar(false);
        asb.l(this.a, 5, brb.G6, dq2Var.J0);
        asb.l(this.a, 3, brb.z8, dq2Var.J0);
        this.a.setBackButtonImage(2131231244);
        asb.l(this.a, 1, brb.y8, dq2Var.J0);
        this.a.setTitle(fh3.l(dq2Var.p1));
        this.a.getTitleTextView().setTranslationX(-hm.L(18.0f));
        this.a.setActionBarMenuOnItemClick(new qh2(this, (byte) 5));
        rc0 rc0Var = new rc0(dq2Var.p1);
        this.n = rc0Var;
        df0 df0Var = new df0(getContext());
        this.h = df0Var;
        df0Var.setRoundRadius(hm.L(9.0f));
        df0Var.g(dq2Var.p1, rc0Var);
        this.a.addView(df0Var, dve.b(27.33f, 27.33f, 83, 14.33f, 0.0f, 0.0f, 14.33f));
        this.c.addView(this.a, dve.e(-1, 56, 48));
        this.c.addView(dq2Var.x1, dve.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        r6 u = this.a.u();
        u.setGlassMode(true);
        u.setTranslationX(-hm.L(7.0f));
        u.a(3, 2131232503);
        if (de2.N(dq2Var.p1)) {
            u.a(2, 2131232121);
        }
        c61 c61Var = new c61(dq2Var.J0, getContext(), true);
        c61Var.f();
        if (de2.w(27, dq2Var.p1)) {
            do2 do2Var = new do2(2131231081, 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
            spannableStringBuilder.append((CharSequence) nd6.M0(2131751922, null));
            spannableStringBuilder.setSpan(do2Var, 0, 1, 33);
            c61Var.setText(spannableStringBuilder);
        } else {
            c61Var.setText(nd6.M0(2131747526, null));
        }
        dq2Var.r1 = c61Var;
        c61Var.setOnClickListener(new l81(this, (byte) 21));
        this.c.addView(c61Var, dve.f(48.0f, -1, 80, hm.L(12.0f), 0, hm.L(12.0f), hm.L(12.0f) + hm.n));
        a();
    }

    @Override
    public final float b() {
        return eoe.a(this.r.l1.e) * super.b();
    }

    @Override
    public final void c() {
        super.c();
        this.r.x1.setTranslationY(Math.max(hm.L(8.0f) + hm.m, b() + hm.L(4.0f)));
    }
}
