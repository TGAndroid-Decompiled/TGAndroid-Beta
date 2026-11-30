package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.a;
public final class zo2 extends ep2 {
    public final byte h;
    public final gp2 n;

    public zo2(gp2 gp2Var, Context context, byte b) {
        super(gp2Var, context);
        int i;
        this.h = b;
        switch (b) {
            case 1:
                this.n = gp2Var;
                super(gp2Var, context);
                hcc hccVar = new hcc(context, gp2Var.a, 0, false, new uo2(gp2Var, (byte) 5), new vo2(gp2Var, (byte) 5), null, gp2Var.J0);
                this.d = hccVar;
                hccVar.u1();
                hcc hccVar2 = this.d;
                hccVar2.g3.r = false;
                hccVar2.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, gl.M(60.0f) + gl.n);
                this.d.j(new cp2(this, (byte) 1));
                this.c.addView(this.d, 0, que.c(-1.0f, -1));
                a aVar = new a(context, gp2Var.J0);
                this.a = aVar;
                aVar.setOccupyStatusBar(false);
                a aVar2 = this.a;
                int i2 = pqb.G6;
                nrb.l(aVar2, 5, i2, gp2Var.J0);
                nrb.l(this.a, 3, pqb.z8, gp2Var.J0);
                this.a.setBackButtonImage(2131231246);
                nrb.l(this.a, 1, pqb.y8, gp2Var.J0);
                this.a.setTitle(sc6.M0(2131751843, null));
                this.a.getTitleTextView().setTranslationX(-gl.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new tg2(this, (byte) 6));
                this.c.addView(this.a, que.e(-1, 56, 48));
                LinearLayout j = ck9.j(context, 0);
                j.setPadding(gl.M(7.0f), 0, gl.M(7.0f), gl.M(12.0f));
                d51 d51Var = new d51(gp2Var.J0, context, true);
                d51Var.e();
                int i3 = pqb.d6;
                d51Var.setColor(en2.f(0.125f, pqb.v0(i3, gp2Var.J0), pqb.v0(i2, gp2Var.J0)));
                d51Var.setText(sc6.M0(2131751857, null));
                d51Var.f();
                if (d51Var.getBackground() != null) {
                    Drawable background = d51Var.getBackground();
                    kqb kqbVar = gp2Var.J0;
                    d51Var.setBackground(background);
                    irb o = nrb.o(d51Var, true);
                    o.d = background;
                    o.e = null;
                    o.f = null;
                    if (background != null) {
                        hrb hrbVar = new hrb();
                        o.e = hrbVar;
                        hrbVar.c(i3, i2, 3, 0.125f, kqbVar);
                        hrbVar.g = nrb.t(background);
                    }
                }
                d51Var.setOnClickListener(new View.OnClickListener(this) {
                    public final zo2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        zo2 zo2Var = this.b;
                        switch (b2) {
                            case 0:
                                zo2Var.n.G1.f(false, true);
                                return;
                            default:
                                zo2Var.n.G1.f(true, true);
                                return;
                        }
                    }
                });
                j.addView(d51Var, que.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                d51 d51Var2 = new d51(gp2Var.J0, context, true);
                d51Var2.setText(sc6.M0(2131751859, null));
                d51Var2.f();
                d51Var2.setOnClickListener(new View.OnClickListener(this) {
                    public final zo2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        zo2 zo2Var = this.b;
                        switch (b2) {
                            case 0:
                                zo2Var.n.G1.f(false, true);
                                return;
                            default:
                                zo2Var.n.G1.f(true, true);
                                return;
                        }
                    }
                });
                j.addView(d51Var2, que.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                this.c.addView(j, que.f(-2.0f, -1, 80, 0, 0, 0, gl.n));
                a();
                return;
            default:
                this.n = gp2Var;
                gl.C2(this.b);
                hcc hccVar3 = new hcc(context, gp2Var.a, 0, false, new uo2(gp2Var, (byte) 3), new vo2(gp2Var, (byte) 2), null, gp2Var.J0);
                this.d = hccVar3;
                hccVar3.u1();
                hcc hccVar4 = this.d;
                hccVar4.g3.r = false;
                hccVar4.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, gl.M(60.0f) + gl.n);
                this.c.addView(gp2Var.A1, que.g());
                this.c.addView(this.d, 0, que.c(-1.0f, -1));
                this.c.addView(gp2Var.C1, que.g());
                a aVar3 = new a(context, gp2Var.J0);
                this.a = aVar3;
                aVar3.setOccupyStatusBar(false);
                nrb.l(this.a, 5, pqb.G6, gp2Var.J0);
                nrb.l(this.a, 3, pqb.z8, gp2Var.J0);
                a aVar4 = this.a;
                boolean z = gp2Var.H1;
                if (z) {
                    i = 2131231247;
                } else {
                    i = 2131231246;
                }
                aVar4.setBackButtonImage(i);
                nrb.l(this.a, 1, pqb.y8, gp2Var.J0);
                this.a.setTitle(sc6.M0(2131751945, null));
                this.a.getTitleTextView().setTranslationX(-gl.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new tg2(this, (byte) 4));
                this.c.addView(this.a, que.e(-1, 56, 48));
                this.c.addView(gp2Var.y1, que.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
                r6 u = this.a.u();
                u.setGlassMode(true);
                u.setTranslationX(-gl.M(7.0f));
                u.a(3, 2131232505);
                d51 d51Var3 = new d51(gp2Var.J0, getContext(), true);
                gp2Var.s1 = d51Var3;
                d51Var3.f();
                gp2Var.s1.setText(sc6.M0(2131747550, null));
                gp2Var.s1.setOnClickListener(new t81(this, (byte) 19));
                if (z) {
                    gp2Var.s1.setVisibility(8);
                }
                this.c.addView(gp2Var.s1, que.f(48.0f, -1, 80, gl.M(12.0f), 0, gl.M(12.0f), gl.M(12.0f) + gl.n));
                a();
                return;
        }
    }

    @Override
    public final float b() {
        switch (this.h) {
            case 0:
                return nne.a(this.n.m1.e) * super.b();
            default:
                return super.b();
        }
    }

    @Override
    public final void c() {
        switch (this.h) {
            case 0:
                super.c();
                this.n.y1.setTranslationY(Math.max(gl.M(8.0f) + gl.m, b() + gl.M(4.0f)));
                return;
            default:
                super.c();
                return;
        }
    }
}
