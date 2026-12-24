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
import org.telegram.tgnet.tl.TL_stars;
public class w85 extends FrameLayout implements e8c {
    public static final int[] A0 = {-2781403, -3635939};
    public final yg0 H;
    public FrameLayout.LayoutParams I;
    public final e29 J;
    public final e29 K;
    public final TextView L;
    public final TextView M;
    public final me N;
    public final wb O;
    public final TextView P;
    public final TextView Q;
    public uhb R;
    public boolean S;
    public float T;
    public z4c U;
    public z4c V;
    public final Rect W;
    public final int a;
    public boolean a0;
    public final h8c b;
    public boolean b0;
    public final rva c;
    public boolean c0;
    public final FrameLayout d;
    public boolean d0;
    public final t85 e;
    public final io e0;
    public final x85 f;
    public v75 f0;
    public TL_stars.StarGift g0;
    public final le0 h;
    public boolean h0;
    public boolean i0;
    public TL_stars.SavedStarGift j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final yg0 n;
    public boolean n0;
    public v75 o0;
    public TLRPC.Document p0;
    public TL_stars.SavedStarGift q0;
    public final FrameLayout.LayoutParams r;
    public fl2 r0;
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

    public w85(int i, h8c h8cVar, Context context) {
        super(context);
        int i2;
        int i3;
        this.T = -1.0f;
        this.W = new Rect();
        this.e0 = new io(this, 0L, 320L, m93.h);
        this.s0 = -1;
        this.z0 = l8c.I.o();
        this.a = i;
        this.b = h8cVar;
        anf.b(this, 0.04f, 1.5f);
        this.c = new rva(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        t85 t85Var = new t85(h8cVar, frameLayout, true);
        this.e = t85Var;
        frameLayout.setBackground(t85Var);
        addView(frameLayout, mgf.e(-1, -1, 119));
        x85 x85Var = new x85(context);
        this.f = x85Var;
        addView(x85Var, mgf.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        yg0 yg0Var = new yg0(context);
        this.H = yg0Var;
        yg0Var.getImageReceiver().L(0);
        FrameLayout.LayoutParams d = mgf.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.I = d;
        frameLayout.addView(yg0Var, d);
        e29 e29Var = new e29(3, h8cVar, context);
        this.J = e29Var;
        e29Var.setImageReceiver(yg0Var.getImageReceiver());
        frameLayout.addView(e29Var, mgf.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        e29 e29Var2 = new e29(4, h8cVar, context);
        this.K = e29Var2;
        e29Var2.setImageReceiver(yg0Var.getImageReceiver());
        frameLayout.addView(e29Var2, mgf.e(44, 44, 17));
        e29Var2.setAlpha(0.0f);
        e29Var2.setScaleX(0.3f);
        e29Var2.setScaleY(0.3f);
        e29Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.L = textView;
        int i4 = l8c.A6;
        n9c.X(textView, i4, h8cVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        TextView m = j19.m(frameLayout, textView, mgf.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.M = m;
        n9c.X(m, i4, h8cVar);
        m.setGravity(17);
        m.setTextSize(1, 12.0f);
        frameLayout.addView(m, mgf.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        me meVar = new me((byte) 24, context, this);
        this.N = meVar;
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(cn.o());
        textView2.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(meVar, mgf.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        wb wbVar = new wb(context, (byte) 13);
        this.O = wbVar;
        wbVar.setBackgroundColor(-16776961);
        meVar.addView(wbVar, mgf.c(0.0f, 0));
        meVar.addView(textView2, mgf.e(-2, 26, 17));
        if (l8c.I.o()) {
            i2 = 518759725;
        } else {
            i2 = 1088989954;
        }
        wbVar.setBackground(new b95(i2));
        TextView textView3 = new TextView(context);
        this.Q = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        if (l8c.I.o()) {
            i3 = -1333971;
        } else {
            i3 = -2722014;
        }
        textView3.setTextColor(i3);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, mgf.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new le0((h8c) null);
        yg0 yg0Var2 = new yg0(context);
        this.n = yg0Var2;
        yg0Var2.setRoundRadius(cn.M(20.0f));
        yg0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = mgf.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(yg0Var2, d2);
        this.s = mgf.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView l = rl4.l(context, 2131232216);
        l.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        l.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(l, mgf.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, mgf.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(2131231967);
        imageView.setPadding(0, cn.M(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, mgf.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(cn.o());
        textView4.setPadding(cn.M(5.0f), 0, cn.M(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, mgf.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        x85Var.setImportantForAccessibility(2);
    }

    private TL_stars.TL_starGiftUnique getUniqueStarGift() {
        TL_stars.SavedStarGift savedStarGift = this.j0;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift = savedStarGift.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                return (TL_stars.TL_starGiftUnique) starGift;
            }
            return null;
        }
        return null;
    }

    private void setRibbonColorKey(int i) {
        this.f.setColor(l8c.u0(i, this.b));
        this.s0 = i;
    }

    public final void a() {
        int i;
        int i2;
        boolean o = l8c.I.o();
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
        this.O.setBackground(new b95(i));
        this.P.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(l8c.Z(cn.M(10.0f), i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.uj));
        hashSet.add(Integer.valueOf(l8c.vj));
        hashSet.add(Integer.valueOf(l8c.dk));
        hashSet.add(Integer.valueOf(l8c.fk));
        hashSet.add(Integer.valueOf(l8c.X5));
    }

    public void b(defpackage.c76 r24, android.graphics.Canvas r25, float r26, float r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w85.b(c76, android.graphics.Canvas, float, float, float):void");
    }

    public final void c(boolean z, boolean z2) {
        if (this.r0 == null) {
            fl2 fl2Var = new fl2(21, null, getContext());
            this.r0 = fl2Var;
            fl2Var.b(-1, l8c.X5, l8c.e7);
            this.r0.setDrawUnchecked(false);
            this.d.addView(this.r0, mgf.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
        }
        this.n.setVisibility(8);
        this.r0.a(z, z2);
    }

    public final void d(boolean z, boolean z2) {
        int i;
        float f;
        TL_stars.SavedStarGift savedStarGift;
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
            scaleX.scaleY(f4).withEndAction(new u85(this, z, (byte) 1)).start();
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
        if (this.b0 || !this.d0 || this.m0 || (savedStarGift = this.j0) == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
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
        TL_stars.SavedStarGift savedStarGift;
        if (this.d0 == z) {
            return;
        }
        this.d0 = z;
        if (!z2) {
            this.e0.a(z);
        }
        invalidate();
        if (!this.b0 && z && !this.m0 && (savedStarGift = this.j0) != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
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
                f2 = cn.M(6.0f);
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator translationX = animate.translationX(f2);
            if (z) {
                f3 = cn.M(6.0f);
            }
            translationX.translationY(f3).setDuration(320L).setInterpolator(m93.h).start();
            return;
        }
        imageView.animate().cancel();
        if (z) {
            f = cn.M(6.0f);
        } else {
            f = 0.0f;
        }
        imageView.setTranslationX(f);
        if (z) {
            f3 = cn.M(6.0f);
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
        e29 e29Var = this.K;
        if (z2) {
            e29Var.setVisibility(0);
            ViewPropertyAnimator animate = e29Var.animate();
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
            scaleX.scaleY(f4).withEndAction(new u85(this, z, (byte) 0)).start();
            return;
        }
        if (!z) {
            i = 8;
        }
        e29Var.setVisibility(i);
        if (z) {
            f3 = 1.0f;
        }
        e29Var.setAlpha(f3);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        e29Var.setScaleX(f);
        if (z) {
            f4 = 1.0f;
        }
        e29Var.setScaleY(f4);
    }

    public TL_stars.StarGift getGift() {
        return this.g0;
    }

    public long getGiftId() {
        TL_stars.StarGift starGift = this.g0;
        if (starGift != null) {
            return starGift.id;
        }
        return 0L;
    }

    public v75 getPremiumTier() {
        return this.f0;
    }

    public TL_stars.SavedStarGift getSavedGift() {
        return this.j0;
    }

    public final void h(org.telegram.tgnet.tl.TL_stars.StarGift r31, boolean r32, boolean r33, boolean r34, boolean r35, boolean r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w85.h(org.telegram.tgnet.tl.TL_stars$StarGift, boolean, boolean, boolean, boolean, boolean):void");
    }

    public final boolean i(TL_stars.SavedStarGift savedStarGift, boolean z, boolean z2) {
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
        uhb uhbVar = this.R;
        if (uhbVar != null) {
            uhbVar.run();
            this.R = null;
        }
        j(savedStarGift.gift.getDocument(), savedStarGift);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) ygb.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        t85 t85Var = this.e;
        t85Var.d(stargiftattributebackdrop);
        t85Var.e((TL_stars.starGiftAttributePattern) ygb.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class));
        t85Var.g(null);
        this.L.setVisibility(8);
        this.M.setVisibility(8);
        yg0 yg0Var = this.H;
        yg0Var.setTranslationY(0.0f);
        e29 e29Var = this.J;
        e29Var.L = true;
        e29Var.M = false;
        e29Var.invalidate();
        if (stargiftattributebackdrop != null) {
            num = Integer.valueOf(l8c.q1(0.75f, stargiftattributebackdrop.center_color | (-16777216)));
        } else {
            num = null;
        }
        e29Var.setBlendWithColor(num);
        e29 e29Var2 = this.K;
        e29Var2.L = true;
        e29Var2.M = false;
        e29Var2.invalidate();
        if (stargiftattributebackdrop != null) {
            num2 = Integer.valueOf(l8c.q1(0.75f, stargiftattributebackdrop.center_color | (-16777216)));
        } else {
            num2 = null;
        }
        e29Var2.setBlendWithColor(num2);
        if (savedStarGift.gift.resale_ton_only) {
            i = 0;
        } else {
            i = 8;
        }
        ImageView imageView = this.x;
        imageView.setVisibility(i);
        FrameLayout frameLayout = this.w;
        if (stargiftattributebackdrop != null) {
            i2 = -16777216;
            frameLayout.setBackground(l8c.I(cn.M(20.0f), l8c.a(0.1f, -0.2f, stargiftattributebackdrop.center_color | (-16777216))));
        } else {
            i2 = -16777216;
            int M = cn.M(20.0f);
            int i4 = l8c.xi;
            h8c h8cVar = this.b;
            n9c.B(frameLayout, l8c.I(M, l8c.u0(i4, h8cVar)), n9c.M(i4), h8cVar);
        }
        FrameLayout.LayoutParams layoutParams = this.I;
        layoutParams.gravity = 17;
        yg0Var.setLayoutParams(layoutParams);
        float f5 = 0.4f;
        if (this.q0 == savedStarGift) {
            e29Var.setVisibility(0);
            ViewPropertyAnimator animate = e29Var.animate();
            if (savedStarGift.unsaved) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f3);
            if (savedStarGift.unsaved) {
                f4 = 1.0f;
            } else {
                f4 = 0.4f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f4);
            if (savedStarGift.unsaved) {
                f5 = 1.0f;
            }
            scaleX.scaleY(f5).setDuration(350L).setInterpolator(m93.h).withEndAction(new ln4(this, savedStarGift, (byte) 24)).start();
        } else {
            if (savedStarGift.unsaved) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            e29Var.setAlpha(f);
            if (savedStarGift.unsaved) {
                f2 = 1.0f;
            } else {
                f2 = 0.4f;
            }
            e29Var.setScaleX(f2);
            if (savedStarGift.unsaved) {
                f5 = 1.0f;
            }
            e29Var.setScaleY(f5);
            if (savedStarGift.unsaved) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            e29Var.setVisibility(i3);
        }
        boolean z5 = savedStarGift.gift instanceof TL_stars.TL_starGiftUnique;
        yg0 yg0Var2 = this.n;
        yg0Var2.setColorFilter(null);
        this.u0 = false;
        yg0Var2.setLayoutParams(this.r);
        int i5 = this.a;
        if (z5 && savedStarGift.name_hidden) {
            yg0Var2.setVisibility(8);
        } else if (savedStarGift.name_hidden) {
            yg0Var2.setVisibility(0);
            sr2 a = xib.a(44, "anonymous");
            int M2 = cn.M(16.0f);
            int M3 = cn.M(16.0f);
            a.e = M2;
            a.f = M3;
            yg0Var2.setImageDrawable(a);
        } else {
            long n = km3.n(savedStarGift.from_id);
            int i6 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            le0 le0Var = this.h;
            if (i6 > 0) {
                TLRPC.User a2 = pq7.v1(i5).a2(Long.valueOf(n));
                if (a2 != null) {
                    yg0Var2.setVisibility(0);
                    le0Var.q(a2);
                    yg0Var2.g(a2, le0Var);
                } else {
                    yg0Var2.setVisibility(8);
                }
            } else {
                TLRPC.Chat N0 = pq7.v1(i5).N0(Long.valueOf(-n));
                if (N0 != null) {
                    yg0Var2.setVisibility(0);
                    le0Var.p(N0);
                    yg0Var2.g(N0, le0Var);
                } else {
                    yg0Var2.setVisibility(8);
                }
            }
        }
        wb wbVar = this.O;
        me meVar = this.N;
        TextView textView = this.P;
        if (stargiftattributebackdrop != null && savedStarGift.gift.resell_amount != null) {
            textView.setVisibility(0);
            FrameLayout.LayoutParams layoutParams2 = this.I;
            layoutParams2.topMargin = 0;
            layoutParams2.bottomMargin = 0;
            textView.setPadding(cn.M(8.0f), 0, cn.M(10.0f), 0);
            textView.setTextSize(1, 12.0f);
            pr2[] pr2VarArr = new pr2[1];
            boolean p = z98.p(savedStarGift.gift);
            TL_stars.StarGift starGift = savedStarGift.gift;
            kl klVar = kl.b;
            if (p) {
                if (starGift == null) {
                    j = 0;
                } else {
                    j = starGift.getResellAmount(klVar).b;
                }
                textView.setText(djb.B1(djb.f1(true, "XTR " + ((Object) djb.P0(jl.j(j, klVar).q(), 1.0f, ',')), 1.2f, pr2VarArr), true));
            } else if (starGift.resale_ton_only && km3.n(starGift.owner_id) == hwc.h(i5).e()) {
                textView.setText(djb.B1(djb.f1(true, "XTR " + ((Object) djb.P0(savedStarGift.gift.getResellAmount(klVar).q(), 1.0f, ',')), 1.2f, pr2VarArr), true));
            } else {
                textView.setText(djb.c1("XTR ".concat(xo6.E(savedStarGift.gift.getResellStars(), ',')), 0.95f, pr2VarArr));
            }
            pr2 pr2Var = pr2VarArr[0];
            if (pr2Var != null) {
                pr2Var.r = 0.0f;
                pr2Var.s = cn.M(0.5f);
            }
            int s = l8c.s(stargiftattributebackdrop.center_color | i2, l8c.q1(0.55f, stargiftattributebackdrop.pattern_color | i2));
            this.x0 = (byte) 0;
            wbVar.setBackground(new b95(1895825407, s, true));
            textView.setTextColor(-1);
            imageView.setBackground(l8c.Z(cn.M(10.0f), s));
            imageView.setColorFilter(-1);
            ((FrameLayout.LayoutParams) meVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) meVar.getLayoutParams()).topMargin = cn.M(79.0f);
        } else {
            if (z) {
                textView.setVisibility(8);
                this.I.topMargin = cn.M(12.0f);
                this.I.bottomMargin = cn.M(12.0f);
                b = 0;
            } else {
                b = 0;
                textView.setVisibility(0);
                FrameLayout.LayoutParams layoutParams3 = this.I;
                layoutParams3.topMargin = 0;
                layoutParams3.bottomMargin = 0;
            }
            if (z5) {
                textView.setPadding(cn.M(8.0f), b, cn.M(8.0f), b);
                ax2.q(12.0f, 1, 2131749937, textView, null);
                b2 = b;
            } else {
                textView.setPadding(cn.M(8.0f), b, cn.M(10.0f), b);
                textView.setTextSize(1, 12.0f);
                TL_stars.StarGift starGift2 = savedStarGift.gift;
                long j2 = starGift2.stars;
                long j3 = savedStarGift.convert_stars;
                if (j3 <= 0) {
                    j3 = starGift2.convert_stars;
                }
                b2 = 0;
                textView.setText(djb.j1(false, "XTR ".concat(xo6.E(Math.max(j2, j3), ',')), 0.66f, null));
            }
            if (z5) {
                this.x0 = b2;
                textView.setTextColor(-1);
                wbVar.setBackground(new b95(1090519039));
                imageView.setBackground(l8c.Z(cn.M(10.0f), 1090519039));
                imageView.setColorFilter(-1);
            } else {
                this.x0 = (byte) 2;
                this.y0 = false;
                a();
            }
            ((FrameLayout.LayoutParams) meVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) meVar.getLayoutParams()).topMargin = cn.M(103.0f);
        }
        this.Q.setVisibility(8);
        this.q0 = savedStarGift;
        this.o0 = null;
        TL_stars.SavedStarGift savedStarGift2 = this.j0;
        this.f0 = null;
        this.g0 = null;
        this.i0 = false;
        this.j0 = savedStarGift;
        this.k0 = false;
        this.l0 = false;
        this.m0 = z2;
        this.U = null;
        this.V = null;
        if (savedStarGift.pinned_to_top && (!z5 || savedStarGift.name_hidden)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (savedStarGift2 == savedStarGift) {
            z4 = true;
        } else {
            z4 = false;
        }
        d(z3, z4);
        l();
        if (savedStarGift2 == savedStarGift) {
            return true;
        }
        return false;
    }

    public final void j(TLRPC.Document document, TLObject tLObject) {
        yg0 yg0Var = this.H;
        if (document == null) {
            yg0Var.c();
            this.p0 = null;
        } else if (this.p0 == document) {
        } else {
            this.p0 = document;
            TLRPC.PhotoSize y = ok4.y(document.thumbs, cn.M(100.0f), false, null, false);
            yg0Var.k(xz5.b(document), "80_80_nolimit_pcache", xz5.c(y, document), "80_80_nolimit_pcache", hw3.f(document, l8c.U6, 0.3f, null), tLObject);
        }
    }

    public final void k(boolean z, boolean z2, float f) {
        TL_stars.TL_starGiftUnique uniqueStarGift;
        String concat;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop;
        int i;
        ColorMatrixColorFilter colorMatrixColorFilter;
        boolean z3;
        if (this.T != f) {
            this.T = f;
            TL_stars.TL_starGiftUnique uniqueStarGift2 = getUniqueStarGift();
            if (uniqueStarGift2 == null) {
                stargiftattributebackdrop = null;
            } else {
                stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) ygb.i(uniqueStarGift2.attributes, TL_stars.starGiftAttributeBackdrop.class);
            }
            if (stargiftattributebackdrop == null) {
                i = -11184811;
            } else {
                i = stargiftattributebackdrop.pattern_color | (-16777216);
            }
            float f2 = 1.0f - f;
            if (f <= 0.0f) {
                colorMatrixColorFilter = null;
            } else {
                colorMatrixColorFilter = new ColorMatrixColorFilter(new float[]{f2, 0.0f, 0.0f, 0.0f, Color.red(i) * f, 0.0f, f2, 0.0f, 0.0f, Color.green(i) * f, 0.0f, 0.0f, f2, 0.0f, Color.blue(i) * f, 0.0f, 0.0f, 0.0f, 1.0f - (0.5686275f * f), 0.0f});
            }
            yg0 yg0Var = this.H;
            yg0Var.setColorFilter(colorMatrixColorFilter);
            ImageReceiver imageReceiver = yg0Var.getImageReceiver();
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            imageReceiver.y0 = z3;
            if (i2 > 0) {
                yg0Var.getImageReceiver().w0();
                vj9 x = yg0Var.getImageReceiver().x();
                if (x != null) {
                    x.J(0, false, false);
                }
            }
            yg0Var.invalidate();
        }
        if (this.S != z) {
            this.S = z;
            if (getUniqueStarGift() != null) {
                if (z) {
                    concat = xo6.M0(2131742543, null);
                } else {
                    concat = "#".concat(xo6.E(uniqueStarGift.num, ','));
                }
                x85 x85Var = this.f;
                if (z2) {
                    x85Var.getClass();
                    x85Var.b = concat;
                    x85Var.a.i(10, concat);
                    return;
                }
                x85Var.b(concat, true);
            }
        }
    }

    public final void l() {
        TL_stars.SavedStarGift savedStarGift = this.j0;
        x85 x85Var = this.f;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift = savedStarGift.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                x85Var.setVisibility(0);
                if (this.j0.gift.resell_amount != null) {
                    int i = l8c.X5;
                    h8c h8cVar = this.b;
                    int s = l8c.s(l8c.u0(i, h8cVar), l8c.q1(0.04f, l8c.u0(l8c.A6, h8cVar)));
                    setRibbonColorKey(l8c.dk);
                    x85Var.setStrokeColor(s);
                    this.t0 = true;
                    x85Var.setBackdrop(null);
                    x85Var.b(xo6.M0(2131749967, null), false);
                    return;
                }
                setRibbonColorKey(l8c.uj);
                x85Var.setStrokeColor(0);
                this.t0 = false;
                x85Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) ygb.i(this.j0.gift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                x85Var.b("#".concat(xo6.E(this.j0.gift.num, ',')), true);
                return;
            } else if (starGift.limited) {
                x85Var.setVisibility(0);
                setRibbonColorKey(l8c.uj);
                x85Var.setStrokeColor(0);
                this.t0 = false;
                x85Var.setBackdrop(null);
                x85Var.b(xo6.a0(null, null, 2131750014, cn.p0(this.j0.gift.availability_total, 0)), true);
                return;
            } else {
                x85Var.setBackdrop(null);
                x85Var.setVisibility(8);
                return;
            }
        }
        TL_stars.StarGift starGift2 = this.g0;
        if (starGift2 != null) {
            if (!this.l0 && !this.n0) {
                if (this.k0 && starGift2.availability_resale > 0) {
                    x85Var.setVisibility(0);
                    setRibbonColorKey(l8c.dk);
                    x85Var.setStrokeColor(0);
                    this.t0 = false;
                    x85Var.setBackdrop(null);
                    x85Var.b(xo6.M0(2131749908, null), false);
                    return;
                } else if (this.i0) {
                    x85Var.setVisibility(0);
                    setRibbonColorKey(l8c.uj);
                    x85Var.setStrokeColor(0);
                    this.t0 = false;
                    x85Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) ygb.i(this.g0.attributes, TL_stars.starGiftAttributeBackdrop.class));
                    x85Var.b(xo6.a0(null, null, 2131750014, cn.p0(this.g0.availability_issued, 0)), true);
                    return;
                } else {
                    boolean z = starGift2.limited;
                    if (z && starGift2.availability_remains <= 0) {
                        x85Var.setVisibility(0);
                        setRibbonColorKey(l8c.vj);
                        x85Var.setStrokeColor(0);
                        this.t0 = false;
                        x85Var.setBackdrop(null);
                        x85Var.b(xo6.M0(2131749843, null), true);
                        return;
                    } else if (starGift2.auction) {
                        x85Var.setVisibility(0);
                        x85Var.setBackdrop(null);
                        this.s0 = -1;
                        x85Var.a(-2650077, -4227818);
                        x85Var.setStrokeColor(0);
                        this.t0 = false;
                        if (this.g0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                            x85Var.b(xo6.M0(2131750012, null), true);
                            return;
                        } else {
                            x85Var.b(xo6.M0(2131750013, null), true);
                            return;
                        }
                    } else if (starGift2.is_new) {
                        x85Var.setVisibility(0);
                        setRibbonColorKey(l8c.uj);
                        x85Var.setStrokeColor(0);
                        this.t0 = false;
                        x85Var.setBackdrop(null);
                        x85Var.b(xo6.M0(2131749973, null), true);
                        return;
                    } else if (starGift2.require_premium) {
                        x85Var.setVisibility(0);
                        x85Var.setBackdrop(null);
                        this.s0 = -1;
                        x85Var.a(-2650077, -4227818);
                        x85Var.setStrokeColor(0);
                        this.t0 = false;
                        x85Var.b(xo6.M0(2131750011, null), true);
                        return;
                    } else if (z) {
                        x85Var.setVisibility(0);
                        setRibbonColorKey(l8c.uj);
                        x85Var.setStrokeColor(0);
                        this.t0 = false;
                        x85Var.setBackdrop(null);
                        x85Var.b(xo6.M0(2131750010, null), true);
                        return;
                    } else {
                        x85Var.setBackdrop(null);
                        x85Var.setStrokeColor(0);
                        this.t0 = false;
                        x85Var.setVisibility(8);
                        return;
                    }
                }
            }
            x85Var.setVisibility(0);
            setRibbonColorKey(l8c.uj);
            x85Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) ygb.i(this.g0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            x85Var.setStrokeColor(0);
            this.t0 = false;
            x85Var.b("#".concat(xo6.E(this.g0.num, ',')), true);
            return;
        }
        v75 v75Var = this.f0;
        if (v75Var != null) {
            if (v75Var.b() > 0) {
                x85Var.setVisibility(0);
                x85Var.setBackdrop(null);
                this.s0 = -1;
                x85Var.a(-2535425, -8229377);
                x85Var.setStrokeColor(0);
                this.t0 = false;
                String a0 = xo6.a0(null, null, 2131749350, Integer.valueOf(this.f0.b()));
                x85Var.b = a0;
                x85Var.a.h(12, a0, true);
                return;
            }
            x85Var.setVisibility(8);
            x85Var.setBackdrop(null);
            x85Var.setStrokeColor(0);
            this.t0 = false;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w85.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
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
        x85 x85Var = this.f;
        x85Var.setColor(i);
        x85Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        x85 x85Var = this.f;
        x85Var.setVisibility(0);
        setRibbonColorKey(l8c.uj);
        x85Var.setStrokeColor(0);
        this.t0 = false;
        x85Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) ygb.i(this.g0.attributes, TL_stars.starGiftAttributeBackdrop.class));
        x85Var.b(xo6.a0(null, null, 2131750014, cn.p0(i, 0)), true);
    }

    @Override
    public final void updateColors() {
        int u0;
        yg0 yg0Var;
        int u02;
        int i;
        try {
            boolean o = l8c.I.o();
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
            x85 x85Var = this.f;
            h8c h8cVar = this.b;
            if (x85Var != null) {
                int i2 = this.s0;
                if (i2 >= 0) {
                    z85 z85Var = x85Var.a;
                    ((Paint) z85Var.b).setColor(l8c.u0(i2, h8cVar));
                    z85Var.invalidateSelf();
                }
                if (this.t0) {
                    x85Var.setStrokeColor(l8c.s(l8c.u0(l8c.X5, h8cVar), l8c.q1(0.04f, l8c.u0(l8c.A6, h8cVar))));
                }
                x85Var.invalidate();
            }
            if (this.u0 && (yg0Var = this.n) != null && (u02 = l8c.u0(l8c.fk, h8cVar)) != this.v0) {
                this.v0 = u02;
                yg0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            t85 t85Var = this.e;
            if (t85Var != null) {
                int[] iArr = this.w0;
                if (iArr != null && t85Var.m == iArr && (iArr[0] != (u0 = l8c.u0(l8c.vj, h8cVar)) || iArr[1] != u0)) {
                    iArr[1] = u0;
                    iArr[0] = u0;
                    t85Var.n = null;
                }
                t85Var.invalidateSelf();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
