package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class x15 extends FrameLayout implements tue {
    public static final int[] A0 = {-2781403, -3635939};
    public final wf0 H;
    public FrameLayout.LayoutParams I;
    public final lq8 J;
    public final lq8 K;
    public final TextView L;
    public final TextView M;
    public final ke N;
    public final wb O;
    public final TextView P;
    public final TextView Q;
    public h1b R;
    public boolean S;
    public float T;
    public ore U;
    public ore V;
    public final Rect W;
    public final int a;
    public boolean a0;
    public final wue b;
    public boolean b0;
    public final jga c;
    public boolean c0;
    public final FrameLayout d;
    public boolean d0;
    public final u15 e;
    public final un e0;
    public final y15 f;
    public y05 f0;
    public fwc g0;
    public final nd0 h;
    public boolean h0;
    public boolean i0;
    public etc j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final wf0 n;
    public boolean n0;
    public y05 o0;
    public TLRPC.Document p0;
    public etc q0;
    public final FrameLayout.LayoutParams r;
    public xg2 r0;
    public final FrameLayout.LayoutParams s;
    public int s0;
    public boolean t0;
    public boolean u0;
    public int v0;
    public final FrameLayout w;
    public int[] w0;
    public final ImageView x;
    public byte x0;
    public final TextView y;
    public boolean y0;
    public boolean z0;

    public x15(int i, wue wueVar, Context context) {
        super(context);
        int i2;
        int i3;
        this.T = -1.0f;
        this.W = new Rect();
        this.e0 = new un(this, 0L, 320L, t43.h);
        this.s0 = -1;
        this.z0 = ave.I.o();
        this.a = i;
        this.b = wueVar;
        u8i.b(this, 0.04f, 1.5f);
        this.c = new jga(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        u15 u15Var = new u15(wueVar, frameLayout, true);
        this.e = u15Var;
        frameLayout.setBackground(u15Var);
        addView(frameLayout, g2i.e(-1, -1, 119));
        y15 y15Var = new y15(context);
        this.f = y15Var;
        addView(y15Var, g2i.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        wf0 wf0Var = new wf0(context);
        this.H = wf0Var;
        wf0Var.getImageReceiver().L(0);
        FrameLayout.LayoutParams d = g2i.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.I = d;
        frameLayout.addView(wf0Var, d);
        lq8 lq8Var = new lq8(3, wueVar, context);
        this.J = lq8Var;
        lq8Var.setImageReceiver(wf0Var.getImageReceiver());
        frameLayout.addView(lq8Var, g2i.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        lq8 lq8Var2 = new lq8(4, wueVar, context);
        this.K = lq8Var2;
        lq8Var2.setImageReceiver(wf0Var.getImageReceiver());
        frameLayout.addView(lq8Var2, g2i.e(44, 44, 17));
        lq8Var2.setAlpha(0.0f);
        lq8Var2.setScaleX(0.3f);
        lq8Var2.setScaleY(0.3f);
        lq8Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.L = textView;
        int i4 = ave.A6;
        bwe.X(textView, i4, wueVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        TextView m = qp8.m(frameLayout, textView, g2i.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.M = m;
        bwe.X(m, i4, wueVar);
        m.setGravity(17);
        m.setTextSize(1, 12.0f);
        frameLayout.addView(m, g2i.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        ke keVar = new ke((byte) 25, context, this);
        this.N = keVar;
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(pm.o());
        textView2.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(keVar, g2i.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        wb wbVar = new wb(context, (byte) 14);
        this.O = wbVar;
        wbVar.setBackgroundColor(-16776961);
        keVar.addView(wbVar, g2i.c(0.0f, 0));
        keVar.addView(textView2, g2i.e(-2, 26, 17));
        if (ave.I.o()) {
            i2 = 518759725;
        } else {
            i2 = 1088989954;
        }
        wbVar.setBackground(new c25(i2));
        TextView textView3 = new TextView(context);
        this.Q = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        if (ave.I.o()) {
            i3 = -1333971;
        } else {
            i3 = -2722014;
        }
        textView3.setTextColor(i3);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, g2i.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new nd0((wue) null);
        wf0 wf0Var2 = new wf0(context);
        this.n = wf0Var2;
        wf0Var2.setRoundRadius(pm.M(20.0f));
        wf0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = g2i.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(wf0Var2, d2);
        this.s = g2i.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView m2 = of4.m(context, 2131232216);
        m2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        m2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(m2, g2i.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, g2i.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(2131231967);
        imageView.setPadding(0, pm.M(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, g2i.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(pm.o());
        textView4.setPadding(pm.M(5.0f), 0, pm.M(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, g2i.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        y15Var.setImportantForAccessibility(2);
    }

    private nxc getUniqueStarGift() {
        etc etcVar = this.j0;
        if (etcVar != null) {
            fwc fwcVar = etcVar.gift;
            if (fwcVar instanceof nxc) {
                return (nxc) fwcVar;
            }
            return null;
        }
        return null;
    }

    private void setRibbonColorKey(int i) {
        this.f.setColor(ave.u0(i, this.b));
        this.s0 = i;
    }

    public final void a() {
        int i;
        int i2;
        boolean o = ave.I.o();
        this.z0 = o;
        if (this.y0) {
            i = 1090519039;
        } else if (o) {
            i = 518759725;
        } else {
            i = 1088989954;
        }
        if (o) {
            i2 = -1333971;
        } else if (this.x0 == 2) {
            i2 = -4229632;
        } else {
            i2 = -2722014;
        }
        this.O.setBackground(new c25(i));
        this.P.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(ave.Z(pm.M(10.0f), i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.uj));
        hashSet.add(Integer.valueOf(ave.vj));
        hashSet.add(Integer.valueOf(ave.dk));
        hashSet.add(Integer.valueOf(ave.fk));
        hashSet.add(Integer.valueOf(ave.X5));
    }

    public void b(defpackage.sx5 r24, android.graphics.Canvas r25, float r26, float r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x15.b(sx5, android.graphics.Canvas, float, float, float):void");
    }

    public final void c(boolean z, boolean z2) {
        if (this.r0 == null) {
            xg2 xg2Var = new xg2(21, null, getContext());
            this.r0 = xg2Var;
            xg2Var.b(-1, ave.X5, ave.e7);
            this.r0.setDrawUnchecked(false);
            this.d.addView(this.r0, g2i.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
        }
        this.n.setVisibility(8);
        this.r0.a(z, z2);
    }

    public final void d(boolean z, boolean z2) {
        int i;
        float f;
        etc etcVar;
        float f2;
        if (this.b0 == z) {
            return;
        }
        this.b0 = z;
        boolean z3 = true;
        float f3 = 0.0f;
        float f4 = 0.3f;
        FrameLayout frameLayout = this.w;
        if (z2) {
            frameLayout.setVisibility(0);
            ViewPropertyAnimator animate = frameLayout.animate();
            if (z) {
                f3 = 1.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f3);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.3f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f2);
            if (z) {
                f4 = 1.0f;
            }
            scaleX.scaleY(f4).withEndAction(new v15(this, z, (byte) 1)).start();
        } else {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            frameLayout.setVisibility(i);
            if (z) {
                f3 = 1.0f;
            }
            frameLayout.setAlpha(f3);
            if (z) {
                f = 1.0f;
            } else {
                f = 0.3f;
            }
            frameLayout.setScaleX(f);
            if (z) {
                f4 = 1.0f;
            }
            frameLayout.setScaleY(f4);
        }
        if (this.b0 || !this.d0 || this.m0 || (etcVar = this.j0) == null || !(etcVar.gift instanceof nxc)) {
            z3 = false;
        }
        g(z3, z2);
        l();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        float e = this.e0.e(this.d0);
        if (e > 0.0f) {
            this.c.a(canvas, e);
        }
        canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(boolean z, boolean z2) {
        boolean z3;
        etc etcVar;
        if (this.d0 == z) {
            return;
        }
        this.d0 = z;
        if (!z2) {
            this.e0.a(z);
        }
        invalidate();
        if (!this.b0 && z && !this.m0 && (etcVar = this.j0) != null && (etcVar.gift instanceof nxc)) {
            z3 = true;
        } else {
            z3 = false;
        }
        g(z3, z2);
    }

    public final void f(boolean z, boolean z2) {
        float f;
        float f2;
        this.e.f(z, z2);
        float f3 = 0.0f;
        ImageView imageView = this.x;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (z) {
                f2 = pm.M(6.0f);
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator translationX = animate.translationX(f2);
            if (z) {
                f3 = pm.M(6.0f);
            }
            translationX.translationY(f3).setDuration(320L).setInterpolator(t43.h).start();
            return;
        }
        imageView.animate().cancel();
        if (z) {
            f = pm.M(6.0f);
        } else {
            f = 0.0f;
        }
        imageView.setTranslationX(f);
        if (z) {
            f3 = pm.M(6.0f);
        }
        imageView.setTranslationY(f3);
    }

    public final void g(boolean z, boolean z2) {
        float f;
        float f2;
        if (this.c0 == z) {
            return;
        }
        this.c0 = z;
        float f3 = 0.0f;
        int i = 0;
        float f4 = 0.3f;
        lq8 lq8Var = this.K;
        if (z2) {
            lq8Var.setVisibility(0);
            ViewPropertyAnimator animate = lq8Var.animate();
            if (z) {
                f3 = 1.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f3);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.3f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f2);
            if (z) {
                f4 = 1.0f;
            }
            scaleX.scaleY(f4).withEndAction(new v15(this, z, (byte) 0)).start();
            return;
        }
        if (!z) {
            i = 8;
        }
        lq8Var.setVisibility(i);
        if (z) {
            f3 = 1.0f;
        }
        lq8Var.setAlpha(f3);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        lq8Var.setScaleX(f);
        if (z) {
            f4 = 1.0f;
        }
        lq8Var.setScaleY(f4);
    }

    public fwc getGift() {
        return this.g0;
    }

    public long getGiftId() {
        fwc fwcVar = this.g0;
        if (fwcVar != null) {
            return fwcVar.id;
        }
        return 0L;
    }

    public y05 getPremiumTier() {
        return this.f0;
    }

    public etc getSavedGift() {
        return this.j0;
    }

    public final void h(defpackage.fwc r31, boolean r32, boolean r33, boolean r34, boolean r35, boolean r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x15.h(fwc, boolean, boolean, boolean, boolean, boolean):void");
    }

    public final boolean i(etc etcVar, boolean z, boolean z2) {
        Integer num;
        Integer num2;
        int i;
        int i2;
        float f;
        float f2;
        int i3;
        byte b;
        byte b2;
        boolean z3;
        boolean z4;
        long j;
        float f3;
        float f4;
        h1b h1bVar = this.R;
        if (h1bVar != null) {
            h1bVar.run();
            this.R = null;
        }
        j(roe.b(etcVar.gift), etcVar);
        twc twcVar = (twc) l0b.i(etcVar.gift.attributes, twc.class);
        u15 u15Var = this.e;
        u15Var.d(twcVar);
        u15Var.e((zwc) l0b.i(etcVar.gift.attributes, zwc.class));
        u15Var.g(null);
        this.L.setVisibility(8);
        this.M.setVisibility(8);
        wf0 wf0Var = this.H;
        wf0Var.setTranslationY(0.0f);
        lq8 lq8Var = this.J;
        lq8Var.L = true;
        lq8Var.M = false;
        lq8Var.invalidate();
        if (twcVar != null) {
            num = Integer.valueOf(ave.q1(0.75f, twcVar.center_color | (-16777216)));
        } else {
            num = null;
        }
        lq8Var.setBlendWithColor(num);
        lq8 lq8Var2 = this.K;
        lq8Var2.L = true;
        lq8Var2.M = false;
        lq8Var2.invalidate();
        if (twcVar != null) {
            num2 = Integer.valueOf(ave.q1(0.75f, twcVar.center_color | (-16777216)));
        } else {
            num2 = null;
        }
        lq8Var2.setBlendWithColor(num2);
        if (etcVar.gift.resale_ton_only) {
            i = 0;
        } else {
            i = 8;
        }
        ImageView imageView = this.x;
        imageView.setVisibility(i);
        FrameLayout frameLayout = this.w;
        if (twcVar != null) {
            i2 = -16777216;
            frameLayout.setBackground(ave.I(pm.M(20.0f), ave.a(0.1f, -0.2f, twcVar.center_color | (-16777216))));
        } else {
            i2 = -16777216;
            int M = pm.M(20.0f);
            int i4 = ave.xi;
            wue wueVar = this.b;
            bwe.B(frameLayout, ave.I(M, ave.u0(i4, wueVar)), bwe.M(i4), wueVar);
        }
        FrameLayout.LayoutParams layoutParams = this.I;
        layoutParams.gravity = 17;
        wf0Var.setLayoutParams(layoutParams);
        float f5 = 0.4f;
        if (this.q0 == etcVar) {
            lq8Var.setVisibility(0);
            ViewPropertyAnimator animate = lq8Var.animate();
            if (etcVar.unsaved) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f3);
            if (etcVar.unsaved) {
                f4 = 1.0f;
            } else {
                f4 = 0.4f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f4);
            if (etcVar.unsaved) {
                f5 = 1.0f;
            }
            scaleX.scaleY(f5).setDuration(350L).setInterpolator(t43.h).withEndAction(new hh4(this, etcVar, (byte) 24)).start();
        } else {
            if (etcVar.unsaved) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            lq8Var.setAlpha(f);
            if (etcVar.unsaved) {
                f2 = 1.0f;
            } else {
                f2 = 0.4f;
            }
            lq8Var.setScaleX(f2);
            if (etcVar.unsaved) {
                f5 = 1.0f;
            }
            lq8Var.setScaleY(f5);
            if (etcVar.unsaved) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            lq8Var.setVisibility(i3);
        }
        boolean z5 = etcVar.gift instanceof nxc;
        wf0 wf0Var2 = this.n;
        wf0Var2.setColorFilter(null);
        this.u0 = false;
        wf0Var2.setLayoutParams(this.r);
        int i5 = this.a;
        if (z5 && etcVar.name_hidden) {
            wf0Var2.setVisibility(8);
        } else if (etcVar.name_hidden) {
            wf0Var2.setVisibility(0);
            in2 a = h2b.a(44, "anonymous");
            int M2 = pm.M(16.0f);
            int M3 = pm.M(16.0f);
            a.e = M2;
            a.f = M3;
            wf0Var2.setImageDrawable(a);
        } else {
            long n = nth.n(etcVar.from_id);
            int i6 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            nd0 nd0Var = this.h;
            if (i6 > 0) {
                s8d b22 = gg7.w1(i5).b2(Long.valueOf(n));
                if (b22 != null) {
                    wf0Var2.setVisibility(0);
                    nd0Var.p(b22);
                    wf0Var2.g(b22, nd0Var);
                } else {
                    wf0Var2.setVisibility(8);
                }
            } else {
                iqb O0 = gg7.w1(i5).O0(Long.valueOf(-n));
                if (O0 != null) {
                    wf0Var2.setVisibility(0);
                    nd0Var.o(O0);
                    wf0Var2.g(O0, nd0Var);
                } else {
                    wf0Var2.setVisibility(8);
                }
            }
        }
        wb wbVar = this.O;
        ke keVar = this.N;
        TextView textView = this.P;
        if (twcVar != null && etcVar.gift.resell_amount != null) {
            textView.setVisibility(0);
            FrameLayout.LayoutParams layoutParams2 = this.I;
            layoutParams2.topMargin = 0;
            layoutParams2.bottomMargin = 0;
            textView.setPadding(pm.M(8.0f), 0, pm.M(10.0f), 0);
            textView.setTextSize(1, 12.0f);
            fn2[] fn2VarArr = new fn2[1];
            boolean p = mz7.p(etcVar.gift);
            fwc fwcVar = etcVar.gift;
            xk xkVar = xk.b;
            if (p) {
                if (fwcVar == null) {
                    j = 0;
                } else {
                    j = roe.c(fwcVar, xkVar).b;
                }
                textView.setText(n2b.B1(n2b.f1(true, "XTR " + ((Object) n2b.P0(wk.j(j, xkVar).q(), 1.0f, ',')), 1.2f, fn2VarArr), true));
            } else if (fwcVar.resale_ton_only && nth.n(fwcVar.owner_id) == zhf.h(i5).e()) {
                textView.setText(n2b.B1(n2b.f1(true, "XTR " + ((Object) n2b.P0(roe.c(etcVar.gift, xkVar).q(), 1.0f, ',')), 1.2f, fn2VarArr), true));
            } else {
                textView.setText(n2b.d1("XTR ".concat(rf6.E(roe.c(etcVar.gift, xk.a).a(), ',')), 0.95f, fn2VarArr));
            }
            fn2 fn2Var = fn2VarArr[0];
            if (fn2Var != null) {
                fn2Var.r = 0.0f;
                fn2Var.s = pm.M(0.5f);
            }
            int s = ave.s(twcVar.center_color | i2, ave.q1(0.55f, twcVar.pattern_color | i2));
            this.x0 = (byte) 0;
            wbVar.setBackground(new c25(1895825407, s, true));
            textView.setTextColor(-1);
            imageView.setBackground(ave.Z(pm.M(10.0f), s));
            imageView.setColorFilter(-1);
            ((FrameLayout.LayoutParams) keVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) keVar.getLayoutParams()).topMargin = pm.M(79.0f);
        } else {
            if (z) {
                textView.setVisibility(8);
                this.I.topMargin = pm.M(12.0f);
                this.I.bottomMargin = pm.M(12.0f);
                b = 0;
            } else {
                b = 0;
                textView.setVisibility(0);
                FrameLayout.LayoutParams layoutParams3 = this.I;
                layoutParams3.topMargin = 0;
                layoutParams3.bottomMargin = 0;
            }
            if (z5) {
                textView.setPadding(pm.M(8.0f), b, pm.M(8.0f), b);
                os2.q(12.0f, 1, 2131749936, textView, null);
                b2 = b;
            } else {
                textView.setPadding(pm.M(8.0f), b, pm.M(10.0f), b);
                textView.setTextSize(1, 12.0f);
                fwc fwcVar2 = etcVar.gift;
                long j2 = fwcVar2.stars;
                long j3 = etcVar.convert_stars;
                if (j3 <= 0) {
                    j3 = fwcVar2.convert_stars;
                }
                b2 = 0;
                textView.setText(n2b.j1(false, "XTR ".concat(rf6.E(Math.max(j2, j3), ',')), 0.66f, null));
            }
            if (z5) {
                this.x0 = b2;
                textView.setTextColor(-1);
                wbVar.setBackground(new c25(1090519039));
                imageView.setBackground(ave.Z(pm.M(10.0f), 1090519039));
                imageView.setColorFilter(-1);
            } else {
                this.x0 = (byte) 2;
                this.y0 = false;
                a();
            }
            ((FrameLayout.LayoutParams) keVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) keVar.getLayoutParams()).topMargin = pm.M(103.0f);
        }
        this.Q.setVisibility(8);
        this.q0 = etcVar;
        this.o0 = null;
        etc etcVar2 = this.j0;
        this.f0 = null;
        this.g0 = null;
        this.i0 = false;
        this.j0 = etcVar;
        this.k0 = false;
        this.l0 = false;
        this.m0 = z2;
        this.U = null;
        this.V = null;
        if (etcVar.pinned_to_top && (!z5 || etcVar.name_hidden)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (etcVar2 == etcVar) {
            z4 = true;
        } else {
            z4 = false;
        }
        d(z3, z4);
        l();
        if (etcVar2 == etcVar) {
            return true;
        }
        return false;
    }

    public final void j(TLRPC.Document document, TLObject tLObject) {
        wf0 wf0Var = this.H;
        if (document == null) {
            wf0Var.c();
            this.p0 = null;
        } else if (this.p0 == document) {
        } else {
            this.p0 = document;
            TLRPC.PhotoSize y = le4.y(document.thumbs, pm.M(100.0f), false, null, false);
            wf0Var.k(tq5.c(document), "80_80_nolimit_pcache", tq5.d(y, document), "80_80_nolimit_pcache", lr3.f(document, ave.U6, 0.3f, null), tLObject);
        }
    }

    public final void k(boolean z, boolean z2, float f) {
        nxc uniqueStarGift;
        String concat;
        twc twcVar;
        int i;
        ColorMatrixColorFilter colorMatrixColorFilter;
        boolean z3;
        if (this.T != f) {
            this.T = f;
            nxc uniqueStarGift2 = getUniqueStarGift();
            if (uniqueStarGift2 == null) {
                twcVar = null;
            } else {
                twcVar = (twc) l0b.i(uniqueStarGift2.attributes, twc.class);
            }
            if (twcVar == null) {
                i = -11184811;
            } else {
                i = twcVar.pattern_color | (-16777216);
            }
            float f2 = 1.0f - f;
            if (f <= 0.0f) {
                colorMatrixColorFilter = null;
            } else {
                colorMatrixColorFilter = new ColorMatrixColorFilter(new float[]{f2, 0.0f, 0.0f, 0.0f, Color.red(i) * f, 0.0f, f2, 0.0f, 0.0f, Color.green(i) * f, 0.0f, 0.0f, f2, 0.0f, Color.blue(i) * f, 0.0f, 0.0f, 0.0f, 1.0f - (0.5686275f * f), 0.0f});
            }
            wf0 wf0Var = this.H;
            wf0Var.setColorFilter(colorMatrixColorFilter);
            ImageReceiver imageReceiver = wf0Var.getImageReceiver();
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            imageReceiver.y0 = z3;
            if (i2 > 0) {
                wf0Var.getImageReceiver().v0();
                a79 x = wf0Var.getImageReceiver().x();
                if (x != null) {
                    x.J(0, false, false);
                }
            }
            wf0Var.invalidate();
        }
        if (this.S != z) {
            this.S = z;
            if (getUniqueStarGift() != null) {
                if (z) {
                    concat = rf6.M0(2131742509, null);
                } else {
                    concat = "#".concat(rf6.E(uniqueStarGift.num, ','));
                }
                y15 y15Var = this.f;
                if (z2) {
                    y15Var.getClass();
                    y15Var.b = concat;
                    y15Var.a.i(10, concat);
                    return;
                }
                y15Var.b(concat, true);
            }
        }
    }

    public final void l() {
        etc etcVar = this.j0;
        y15 y15Var = this.f;
        if (etcVar != null) {
            fwc fwcVar = etcVar.gift;
            if (fwcVar instanceof nxc) {
                y15Var.setVisibility(0);
                if (this.j0.gift.resell_amount != null) {
                    int i = ave.X5;
                    wue wueVar = this.b;
                    int s = ave.s(ave.u0(i, wueVar), ave.q1(0.04f, ave.u0(ave.A6, wueVar)));
                    setRibbonColorKey(ave.dk);
                    y15Var.setStrokeColor(s);
                    this.t0 = true;
                    y15Var.setBackdrop(null);
                    y15Var.b(rf6.M0(2131749966, null), false);
                    return;
                }
                setRibbonColorKey(ave.uj);
                y15Var.setStrokeColor(0);
                this.t0 = false;
                y15Var.setBackdrop((twc) l0b.i(this.j0.gift.attributes, twc.class));
                y15Var.b("#".concat(rf6.E(this.j0.gift.num, ',')), true);
                return;
            } else if (fwcVar.limited) {
                y15Var.setVisibility(0);
                setRibbonColorKey(ave.uj);
                y15Var.setStrokeColor(0);
                this.t0 = false;
                y15Var.setBackdrop(null);
                y15Var.b(rf6.a0(null, null, 2131750013, pm.p0(this.j0.gift.availability_total, 0)), true);
                return;
            } else {
                y15Var.setBackdrop(null);
                y15Var.setVisibility(8);
                return;
            }
        }
        fwc fwcVar2 = this.g0;
        if (fwcVar2 != null) {
            if (!this.l0 && !this.n0) {
                if (this.k0 && fwcVar2.availability_resale > 0) {
                    y15Var.setVisibility(0);
                    setRibbonColorKey(ave.dk);
                    y15Var.setStrokeColor(0);
                    this.t0 = false;
                    y15Var.setBackdrop(null);
                    y15Var.b(rf6.M0(2131749907, null), false);
                    return;
                } else if (this.i0) {
                    y15Var.setVisibility(0);
                    setRibbonColorKey(ave.uj);
                    y15Var.setStrokeColor(0);
                    this.t0 = false;
                    y15Var.setBackdrop((twc) l0b.i(this.g0.attributes, twc.class));
                    y15Var.b(rf6.a0(null, null, 2131750013, pm.p0(this.g0.availability_issued, 0)), true);
                    return;
                } else {
                    boolean z = fwcVar2.limited;
                    if (z && fwcVar2.availability_remains <= 0) {
                        y15Var.setVisibility(0);
                        setRibbonColorKey(ave.vj);
                        y15Var.setStrokeColor(0);
                        this.t0 = false;
                        y15Var.setBackdrop(null);
                        y15Var.b(rf6.M0(2131749842, null), true);
                        return;
                    } else if (fwcVar2.auction) {
                        y15Var.setVisibility(0);
                        y15Var.setBackdrop(null);
                        this.s0 = -1;
                        y15Var.a(-2650077, -4227818);
                        y15Var.setStrokeColor(0);
                        this.t0 = false;
                        if (this.g0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                            y15Var.b(rf6.M0(2131750011, null), true);
                            return;
                        } else {
                            y15Var.b(rf6.M0(2131750012, null), true);
                            return;
                        }
                    } else if (fwcVar2.is_new) {
                        y15Var.setVisibility(0);
                        setRibbonColorKey(ave.uj);
                        y15Var.setStrokeColor(0);
                        this.t0 = false;
                        y15Var.setBackdrop(null);
                        y15Var.b(rf6.M0(2131749972, null), true);
                        return;
                    } else if (fwcVar2.require_premium) {
                        y15Var.setVisibility(0);
                        y15Var.setBackdrop(null);
                        this.s0 = -1;
                        y15Var.a(-2650077, -4227818);
                        y15Var.setStrokeColor(0);
                        this.t0 = false;
                        y15Var.b(rf6.M0(2131750010, null), true);
                        return;
                    } else if (z) {
                        y15Var.setVisibility(0);
                        setRibbonColorKey(ave.uj);
                        y15Var.setStrokeColor(0);
                        this.t0 = false;
                        y15Var.setBackdrop(null);
                        y15Var.b(rf6.M0(2131750009, null), true);
                        return;
                    } else {
                        y15Var.setBackdrop(null);
                        y15Var.setStrokeColor(0);
                        this.t0 = false;
                        y15Var.setVisibility(8);
                        return;
                    }
                }
            }
            y15Var.setVisibility(0);
            setRibbonColorKey(ave.uj);
            y15Var.setBackdrop((twc) l0b.i(this.g0.attributes, twc.class));
            y15Var.setStrokeColor(0);
            this.t0 = false;
            y15Var.b("#".concat(rf6.E(this.g0.num, ',')), true);
            return;
        }
        y05 y05Var = this.f0;
        if (y05Var != null) {
            if (y05Var.b() > 0) {
                y15Var.setVisibility(0);
                y15Var.setBackdrop(null);
                this.s0 = -1;
                y15Var.a(-2535425, -8229377);
                y15Var.setStrokeColor(0);
                this.t0 = false;
                String a0 = rf6.a0(null, null, 2131749353, Integer.valueOf(this.f0.b()));
                y15Var.b = a0;
                y15Var.a.h(12, a0, true);
                return;
            }
            y15Var.setVisibility(8);
            y15Var.setBackdrop(null);
            y15Var.setStrokeColor(0);
            this.t0 = false;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x15.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
    }

    public void setImageLayer(int i) {
        this.H.setLayerNum(i);
    }

    public void setImageSize(int i) {
        FrameLayout.LayoutParams layoutParams = this.I;
        layoutParams.width = i;
        layoutParams.height = i;
    }

    public void setLiftedOnGlass(boolean z) {
        this.a0 = z;
    }

    public void setRibbonColor(int i) {
        this.s0 = -1;
        y15 y15Var = this.f;
        y15Var.setColor(i);
        y15Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        y15 y15Var = this.f;
        y15Var.setVisibility(0);
        setRibbonColorKey(ave.uj);
        y15Var.setStrokeColor(0);
        this.t0 = false;
        y15Var.setBackdrop((twc) l0b.i(this.g0.attributes, twc.class));
        y15Var.b(rf6.a0(null, null, 2131750013, pm.p0(i, 0)), true);
    }

    @Override
    public final void updateColors() {
        int u0;
        wf0 wf0Var;
        int u02;
        int i;
        try {
            boolean o = ave.I.o();
            if (o != this.z0) {
                this.z0 = o;
                if (this.x0 != 0 && this.O != null && this.P != null && this.x != null) {
                    a();
                }
                TextView textView = this.Q;
                if (textView != null) {
                    if (o) {
                        i = -1333971;
                    } else {
                        i = -2722014;
                    }
                    textView.setTextColor(i);
                }
            }
            y15 y15Var = this.f;
            wue wueVar = this.b;
            if (y15Var != null) {
                int i2 = this.s0;
                if (i2 >= 0) {
                    a25 a25Var = y15Var.a;
                    ((Paint) a25Var.b).setColor(ave.u0(i2, wueVar));
                    a25Var.invalidateSelf();
                }
                if (this.t0) {
                    y15Var.setStrokeColor(ave.s(ave.u0(ave.X5, wueVar), ave.q1(0.04f, ave.u0(ave.A6, wueVar))));
                }
                y15Var.invalidate();
            }
            if (this.u0 && (wf0Var = this.n) != null && (u02 = ave.u0(ave.fk, wueVar)) != this.v0) {
                this.v0 = u02;
                wf0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            u15 u15Var = this.e;
            if (u15Var != null) {
                int[] iArr = this.w0;
                if (iArr != null && u15Var.m == iArr && (iArr[0] != (u0 = ave.u0(ave.vj, wueVar)) || iArr[1] != u0)) {
                    iArr[1] = u0;
                    iArr[0] = u0;
                    u15Var.n = null;
                }
                u15Var.invalidateSelf();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
