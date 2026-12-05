package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class x6a extends FrameLayout implements evb {
    public ShapeDrawable E;
    public int F;
    public final g8a G;
    public final g8a H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final dl3 d;
    public final View e;
    public final u2a f;
    public final pz h;
    public u7a n;
    public float r;
    public ValueAnimator s;
    public ax9 w;
    public boolean x;
    public boolean y;

    public x6a(g8a g8aVar, Context context, boolean z) {
        super(context);
        hvb hvbVar = g8aVar.a1;
        this.H = g8aVar;
        this.G = g8aVar;
        this.x = false;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            jwb.h(lvb.G8, hvbVar, this);
        }
        int M = pl.M(18.0f);
        int i = lvb.zf;
        Drawable b0 = lvb.b0(M, lvb.v0(i, hvbVar));
        fwb M2 = jwb.M(i);
        frameLayout.setBackground(b0);
        jwb.j(frameLayout, b0, M2, null, hvbVar);
        frameLayout.setClipToOutline(true);
        gj gjVar = ppc.a;
        frameLayout.setOutlineProvider(new npc(0, pl.M(18.0f)));
        addView(frameLayout, j0f.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        u2a u2aVar = new u2a();
        this.f = u2aVar;
        u2aVar.c(0, false, false);
        int i2 = lvb.Bf;
        u2aVar.a(lvb.v0(i2, hvbVar));
        imageView.setImageDrawable(u2aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final x6a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                x6a x6aVar = this.b;
                switch (b) {
                    case 0:
                        pz pzVar = x6aVar.h;
                        if (x6aVar.f.k == 1) {
                            pzVar.setText("");
                            x6aVar.G.v(null, true, false);
                            u7a u7aVar = x6aVar.n;
                            if (u7aVar != null) {
                                u7aVar.O1(null);
                                x6aVar.n.P1(true, true);
                                x6aVar.n.M1();
                            }
                            pzVar.clearAnimation();
                            pzVar.animate().translationX(0.0f).setInterpolator(j63.h).start();
                            x6aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        g8a g8aVar2 = x6aVar.G;
                        if (!g8aVar2.t()) {
                            g8aVar2.p();
                            x6aVar.h.requestFocus();
                            g8aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        pz pzVar2 = x6aVar.h;
                        pzVar2.setText("");
                        x6aVar.G.v(null, true, false);
                        u7a u7aVar2 = x6aVar.n;
                        if (u7aVar2 != null) {
                            u7aVar2.O1(null);
                            x6aVar.n.P1(true, true);
                        }
                        pzVar2.clearAnimation();
                        pzVar2.animate().translationX(0.0f).setInterpolator(j63.h).start();
                        x6aVar.b(false);
                        return;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, j0f.e(36, 36, 51));
        dl3 dl3Var = new dl3(this, context, z);
        this.d = dl3Var;
        frameLayout.addView(dl3Var, j0f.d(-1, -1.0f, 119, 36.0f, 0.0f, 0.0f, 0.0f));
        pz pzVar = new pz(this, context, hvbVar, (byte) 3);
        this.h = pzVar;
        pzVar.addTextChangedListener(new am6(this, (byte) 10));
        pzVar.setBackground(null);
        pzVar.setPadding(0, 0, pl.M(4.0f), 0);
        pzVar.setTextSize(1, 16.0f);
        pzVar.setHint(ag6.M0(2131745508, null));
        jwb.D(pzVar, i2, hvbVar);
        jwb.X(pzVar, lvb.G6, hvbVar);
        pzVar.setImeOptions(268435459);
        jwb.l(pzVar, 30, lvb.Di, hvbVar);
        pzVar.setCursorSize(pl.M(20.0f));
        pzVar.setGravity(19);
        pzVar.setCursorWidth(1.5f);
        pzVar.setMaxLines(1);
        pzVar.setSingleLine(true);
        pzVar.setLines(1);
        pzVar.setTranslationY(pl.M(-1.0f));
        dl3Var.addView(pzVar, j0f.d(-1, -1.0f, 119, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = a10.e(context, 2131231233);
            jwb.x(this, e, i, hvbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            dl3Var.addView(view, j0f.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) {
            public final x6a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                x6a x6aVar = this.b;
                switch (b) {
                    case 0:
                        pz pzVar2 = x6aVar.h;
                        if (x6aVar.f.k == 1) {
                            pzVar2.setText("");
                            x6aVar.G.v(null, true, false);
                            u7a u7aVar = x6aVar.n;
                            if (u7aVar != null) {
                                u7aVar.O1(null);
                                x6aVar.n.P1(true, true);
                                x6aVar.n.M1();
                            }
                            pzVar2.clearAnimation();
                            pzVar2.animate().translationX(0.0f).setInterpolator(j63.h).start();
                            x6aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        g8a g8aVar2 = x6aVar.G;
                        if (!g8aVar2.t()) {
                            g8aVar2.p();
                            x6aVar.h.requestFocus();
                            g8aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        pz pzVar22 = x6aVar.h;
                        pzVar22.setText("");
                        x6aVar.G.v(null, true, false);
                        u7a u7aVar2 = x6aVar.n;
                        if (u7aVar2 != null) {
                            u7aVar2.O1(null);
                            x6aVar.n.P1(true, true);
                        }
                        pzVar22.clearAnimation();
                        pzVar22.animate().translationX(0.0f).setInterpolator(j63.h).start();
                        x6aVar.b(false);
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new e7(this));
        int i3 = lvb.i6;
        fg0 f0 = lvb.f0(lvb.v0(i3, hvbVar), 1, pl.M(15.0f));
        fwb M3 = jwb.M(i3);
        imageView2.setBackground(f0);
        jwb.j(imageView2, f0, null, M3, hvbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final x6a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                x6a x6aVar = this.b;
                switch (b) {
                    case 0:
                        pz pzVar2 = x6aVar.h;
                        if (x6aVar.f.k == 1) {
                            pzVar2.setText("");
                            x6aVar.G.v(null, true, false);
                            u7a u7aVar = x6aVar.n;
                            if (u7aVar != null) {
                                u7aVar.O1(null);
                                x6aVar.n.P1(true, true);
                                x6aVar.n.M1();
                            }
                            pzVar2.clearAnimation();
                            pzVar2.animate().translationX(0.0f).setInterpolator(j63.h).start();
                            x6aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        g8a g8aVar2 = x6aVar.G;
                        if (!g8aVar2.t()) {
                            g8aVar2.p();
                            x6aVar.h.requestFocus();
                            g8aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        pz pzVar22 = x6aVar.h;
                        pzVar22.setText("");
                        x6aVar.G.v(null, true, false);
                        u7a u7aVar2 = x6aVar.n;
                        if (u7aVar2 != null) {
                            u7aVar2.O1(null);
                            x6aVar.n.P1(true, true);
                        }
                        pzVar22.clearAnimation();
                        pzVar22.animate().translationX(0.0f).setInterpolator(j63.h).start();
                        x6aVar.b(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, j0f.e(36, 36, 53));
        if (!um5.d) {
            a();
        }
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x6a.a():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.E8));
    }

    public final void b(boolean z) {
        float f;
        if (z == this.x) {
            return;
        }
        this.x = z;
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.r;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new e49(this, (byte) 26));
        this.s.setDuration(120L);
        this.s.setInterpolator(j63.h);
        this.s.start();
    }

    public final void c(boolean z) {
        ax9 ax9Var = this.w;
        if (z) {
            if (ax9Var == null) {
                ax9 ax9Var2 = new ax9(this, (byte) 15);
                this.w = ax9Var2;
                pl.f3(ax9Var2, 340L);
                return;
            }
            return;
        }
        if (ax9Var != null) {
            pl.r(ax9Var);
            this.w = null;
        }
        pl.R3(this.c, false, true);
    }

    public final void d(boolean z) {
        ?? r6;
        u7a u7aVar;
        u7a u7aVar2;
        u2a u2aVar = this.f;
        byte b = u2aVar.k;
        pz pzVar = this.h;
        int i = 2;
        if (b == 2 && ((pzVar.length() != 0 || ((u7aVar2 = this.n) != null && u7aVar2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (pzVar.length() <= 0 && ((u7aVar = this.n) == null || u7aVar.w3 <= 0.5f || (!u7aVar.r3 && u7aVar.getSelectedCategory() == null))) {
            r6 = 0;
        } else {
            r6 = 1;
        }
        u2aVar.b(r6);
        ImageView imageView = this.b;
        imageView.setClickable(r6);
        String str = null;
        if (r6 != 0) {
            str = ag6.M0(2131754874, null);
        }
        imageView.setContentDescription(str);
        if (r6 != 0) {
            i = 1;
        }
        imageView.setImportantForAccessibility(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float y;
        g8a g8aVar = this.H;
        yx8 yx8Var = g8aVar.h0;
        x6a x6aVar = g8aVar.g0;
        g7a g7aVar = g8aVar.V;
        if (g7aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = yx8Var.getX() + x6aVar.getX();
            float y2 = yx8Var.getY() + x6aVar.getY();
            e92 e92Var = (e92) g7aVar;
            d73 d73Var = (d73) e92Var.b;
            c73 c73Var = d73Var.a;
            RectF rectF = pl.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            ya9 delegate = ((za9) e92Var.c).getDelegate();
            float x2 = c73Var.getX() + x;
            if (d73Var.z == 1) {
                y = c73Var.getY() - pl.m;
            } else {
                y = c73Var.getY() + d73Var.c.getY();
            }
            delegate.q(canvas, rectF, 0.0f, x2, y + y2, 255, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void invalidate() {
        if (um5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(52.0f), 1073741824));
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            if (this.H.V != null) {
                invalidate();
            }
        }
    }

    @Override
    public final void updateColors() {
        FrameLayout frameLayout;
        hvb hvbVar = this.G.a1;
        try {
            u2a u2aVar = this.f;
            if (u2aVar != null) {
                u2aVar.a(lvb.v0(lvb.Bf, hvbVar));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
        if (this.y && (frameLayout = this.a) != null) {
            int p1 = lvb.p1(0.06f, lvb.v0(lvb.E8, hvbVar));
            if (this.E != null) {
                Drawable background = frameLayout.getBackground();
                ShapeDrawable shapeDrawable = this.E;
                if (background == shapeDrawable) {
                    if (p1 != this.F) {
                        lvb.A1(p1, shapeDrawable);
                        frameLayout.invalidate();
                    }
                    this.F = p1;
                }
            }
            ShapeDrawable b0 = lvb.b0(pl.M(18.0f), p1);
            this.E = b0;
            frameLayout.setBackground(b0);
            this.F = p1;
        }
    }
}
