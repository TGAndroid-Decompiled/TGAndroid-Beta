package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.a;
public final class xp2 extends bq2 {
    public final byte h;
    public final dq2 n;

    public xp2(dq2 dq2Var, Context context, byte b) {
        super(dq2Var, context);
        int i;
        this.h = b;
        switch (b) {
            case 1:
                this.n = dq2Var;
                super(dq2Var, context);
                scc sccVar = new scc(context, dq2Var.a, 0, false, new rp2(dq2Var, (byte) 5), new sp2(dq2Var, (byte) 5), null, dq2Var.J0);
                this.d = sccVar;
                sccVar.t1();
                scc sccVar2 = this.d;
                sccVar2.g3.r = false;
                sccVar2.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, hm.L(60.0f) + hm.n);
                this.d.j(new wp2(this, (byte) 2));
                this.c.addView(this.d, 0, dve.c(-1.0f, -1));
                a aVar = new a(context, dq2Var.J0);
                this.a = aVar;
                aVar.setOccupyStatusBar(false);
                a aVar2 = this.a;
                int i2 = brb.G6;
                asb.l(aVar2, 5, i2, dq2Var.J0);
                asb.l(this.a, 3, brb.z8, dq2Var.J0);
                this.a.setBackButtonImage(2131231244);
                asb.l(this.a, 1, brb.y8, dq2Var.J0);
                this.a.setTitle(nd6.M0(2131751819, null));
                this.a.getTitleTextView().setTranslationX(-hm.L(18.0f));
                this.a.setActionBarMenuOnItemClick(new qh2(this, (byte) 6));
                this.c.addView(this.a, dve.e(-1, 56, 48));
                LinearLayout j = mk9.j(context, 0);
                j.setPadding(hm.L(7.0f), 0, hm.L(7.0f), hm.L(12.0f));
                c61 c61Var = new c61(dq2Var.J0, context, true);
                c61Var.e();
                int i3 = brb.d6;
                c61Var.setColor(co2.f(0.125f, brb.v0(i3, dq2Var.J0), brb.v0(i2, dq2Var.J0)));
                c61Var.setText(nd6.M0(2131751833, null));
                c61Var.f();
                if (c61Var.getBackground() != null) {
                    Drawable background = c61Var.getBackground();
                    wqb wqbVar = dq2Var.J0;
                    c61Var.setBackground(background);
                    vrb o = asb.o(c61Var, true);
                    o.d = background;
                    o.e = null;
                    o.f = null;
                    if (background != null) {
                        urb urbVar = new urb();
                        o.e = urbVar;
                        urbVar.c(i3, i2, 3, 0.125f, wqbVar);
                        urbVar.g = asb.t(background);
                    }
                }
                c61Var.setOnClickListener(new View.OnClickListener(this) {
                    public final xp2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        xp2 xp2Var = this.b;
                        switch (b2) {
                            case 0:
                                xp2Var.n.G1.f(false, true);
                                return;
                            default:
                                xp2Var.n.G1.f(true, true);
                                return;
                        }
                    }
                });
                j.addView(c61Var, dve.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                c61 c61Var2 = new c61(dq2Var.J0, context, true);
                c61Var2.setText(nd6.M0(2131751835, null));
                c61Var2.f();
                c61Var2.setOnClickListener(new View.OnClickListener(this) {
                    public final xp2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        xp2 xp2Var = this.b;
                        switch (b2) {
                            case 0:
                                xp2Var.n.G1.f(false, true);
                                return;
                            default:
                                xp2Var.n.G1.f(true, true);
                                return;
                        }
                    }
                });
                j.addView(c61Var2, dve.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                this.c.addView(j, dve.f(-2.0f, -1, 80, 0, 0, 0, hm.n));
                a();
                return;
            default:
                this.n = dq2Var;
                hm.B2(this.b);
                scc sccVar3 = new scc(context, dq2Var.a, 0, false, new rp2(dq2Var, (byte) 3), new sp2(dq2Var, (byte) 2), null, dq2Var.J0);
                this.d = sccVar3;
                sccVar3.t1();
                scc sccVar4 = this.d;
                sccVar4.g3.r = false;
                sccVar4.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, hm.L(60.0f) + hm.n);
                this.c.addView(dq2Var.A1, dve.g());
                this.c.addView(this.d, 0, dve.c(-1.0f, -1));
                this.c.addView(dq2Var.C1, dve.g());
                a aVar3 = new a(context, dq2Var.J0);
                this.a = aVar3;
                aVar3.setOccupyStatusBar(false);
                asb.l(this.a, 5, brb.G6, dq2Var.J0);
                asb.l(this.a, 3, brb.z8, dq2Var.J0);
                a aVar4 = this.a;
                boolean z = dq2Var.H1;
                if (z) {
                    i = 2131231245;
                } else {
                    i = 2131231244;
                }
                aVar4.setBackButtonImage(i);
                asb.l(this.a, 1, brb.y8, dq2Var.J0);
                this.a.setTitle(nd6.M0(2131751921, null));
                this.a.getTitleTextView().setTranslationX(-hm.L(18.0f));
                this.a.setActionBarMenuOnItemClick(new qh2(this, (byte) 4));
                this.c.addView(this.a, dve.e(-1, 56, 48));
                this.c.addView(dq2Var.y1, dve.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
                r6 u = this.a.u();
                u.setGlassMode(true);
                u.setTranslationX(-hm.L(7.0f));
                u.a(3, 2131232503);
                c61 c61Var3 = new c61(dq2Var.J0, getContext(), true);
                dq2Var.s1 = c61Var3;
                c61Var3.f();
                dq2Var.s1.setText(nd6.M0(2131747526, null));
                dq2Var.s1.setOnClickListener(new l81(this, (byte) 20));
                if (z) {
                    dq2Var.s1.setVisibility(8);
                }
                this.c.addView(dq2Var.s1, dve.f(48.0f, -1, 80, hm.L(12.0f), 0, hm.L(12.0f), hm.L(12.0f) + hm.n));
                a();
                return;
        }
    }

    @Override
    public final float b() {
        switch (this.h) {
            case 0:
                return eoe.a(this.n.m1.e) * super.b();
            default:
                return super.b();
        }
    }

    @Override
    public final void c() {
        switch (this.h) {
            case 0:
                super.c();
                this.n.y1.setTranslationY(Math.max(hm.L(8.0f) + hm.m, b() + hm.L(4.0f)));
                return;
            default:
                super.c();
                return;
        }
    }
}
