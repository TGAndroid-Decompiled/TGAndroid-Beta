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
public final class x2a extends FrameLayout implements tqb {
    public ShapeDrawable E;
    public int F;
    public final g4a G;
    public final g4a H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final mk3 d;
    public final View e;
    public final vy9 f;
    public final pz h;
    public u3a n;
    public float r;
    public ValueAnimator s;
    public xy9 w;
    public boolean x;
    public boolean y;

    public x2a(g4a g4aVar, Context context, boolean z) {
        super(context);
        wqb wqbVar = g4aVar.a1;
        this.H = g4aVar;
        this.G = g4aVar;
        this.x = false;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            asb.h(brb.G8, wqbVar, this);
        }
        int L = hm.L(18.0f);
        int i = brb.zf;
        Drawable b0 = brb.b0(L, brb.v0(i, wqbVar));
        wrb M = asb.M(i);
        frameLayout.setBackground(b0);
        asb.j(frameLayout, b0, M, null, wqbVar);
        frameLayout.setClipToOutline(true);
        yj yjVar = blc.a;
        frameLayout.setOutlineProvider(new zkc(0, hm.L(18.0f)));
        addView(frameLayout, dve.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        vy9 vy9Var = new vy9();
        this.f = vy9Var;
        vy9Var.c(0, false, false);
        int i2 = brb.Bf;
        vy9Var.a(brb.v0(i2, wqbVar));
        imageView.setImageDrawable(vy9Var);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final x2a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                x2a x2aVar = this.b;
                switch (b) {
                    case 0:
                        pz pzVar = x2aVar.h;
                        if (x2aVar.f.k == 1) {
                            pzVar.setText("");
                            x2aVar.G.v(null, true, false);
                            u3a u3aVar = x2aVar.n;
                            if (u3aVar != null) {
                                u3aVar.K1(null);
                                x2aVar.n.L1(true, true);
                                x2aVar.n.I1();
                            }
                            pzVar.clearAnimation();
                            pzVar.animate().translationX(0.0f).setInterpolator(r53.h).start();
                            x2aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        g4a g4aVar2 = x2aVar.G;
                        if (!g4aVar2.t()) {
                            g4aVar2.p();
                            x2aVar.h.requestFocus();
                            g4aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        pz pzVar2 = x2aVar.h;
                        pzVar2.setText("");
                        x2aVar.G.v(null, true, false);
                        u3a u3aVar2 = x2aVar.n;
                        if (u3aVar2 != null) {
                            u3aVar2.K1(null);
                            x2aVar.n.L1(true, true);
                        }
                        pzVar2.clearAnimation();
                        pzVar2.animate().translationX(0.0f).setInterpolator(r53.h).start();
                        x2aVar.b(false);
                        return;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, dve.e(36, 36, 51));
        mk3 mk3Var = new mk3(this, context, z);
        this.d = mk3Var;
        frameLayout.addView(mk3Var, dve.d(-1, -1.0f, 119, 36.0f, 0.0f, 0.0f, 0.0f));
        pz pzVar = new pz(this, context, wqbVar, (byte) 3);
        this.h = pzVar;
        pzVar.addTextChangedListener(new ti6(this, (byte) 11));
        pzVar.setBackground(null);
        pzVar.setPadding(0, 0, hm.L(4.0f), 0);
        pzVar.setTextSize(1, 16.0f);
        pzVar.setHint(nd6.M0(2131745532, null));
        asb.D(pzVar, i2, wqbVar);
        asb.X(pzVar, brb.G6, wqbVar);
        pzVar.setImeOptions(268435459);
        asb.l(pzVar, 30, brb.Di, wqbVar);
        pzVar.setCursorSize(hm.L(20.0f));
        pzVar.setGravity(19);
        pzVar.setCursorWidth(1.5f);
        pzVar.setMaxLines(1);
        pzVar.setSingleLine(true);
        pzVar.setLines(1);
        pzVar.setTranslationY(hm.L(-1.0f));
        mk3Var.addView(pzVar, dve.d(-1, -1.0f, 119, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = b10.e(context, 2131231231);
            asb.x(this, e, i, wqbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            mk3Var.addView(view, dve.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) {
            public final x2a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                x2a x2aVar = this.b;
                switch (b) {
                    case 0:
                        pz pzVar2 = x2aVar.h;
                        if (x2aVar.f.k == 1) {
                            pzVar2.setText("");
                            x2aVar.G.v(null, true, false);
                            u3a u3aVar = x2aVar.n;
                            if (u3aVar != null) {
                                u3aVar.K1(null);
                                x2aVar.n.L1(true, true);
                                x2aVar.n.I1();
                            }
                            pzVar2.clearAnimation();
                            pzVar2.animate().translationX(0.0f).setInterpolator(r53.h).start();
                            x2aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        g4a g4aVar2 = x2aVar.G;
                        if (!g4aVar2.t()) {
                            g4aVar2.p();
                            x2aVar.h.requestFocus();
                            g4aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        pz pzVar22 = x2aVar.h;
                        pzVar22.setText("");
                        x2aVar.G.v(null, true, false);
                        u3a u3aVar2 = x2aVar.n;
                        if (u3aVar2 != null) {
                            u3aVar2.K1(null);
                            x2aVar.n.L1(true, true);
                        }
                        pzVar22.clearAnimation();
                        pzVar22.animate().translationX(0.0f).setInterpolator(r53.h).start();
                        x2aVar.b(false);
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i3 = brb.i6;
        hg0 f0 = brb.f0(brb.v0(i3, wqbVar), 1, hm.L(15.0f));
        wrb M2 = asb.M(i3);
        imageView2.setBackground(f0);
        asb.j(imageView2, f0, null, M2, wqbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final x2a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                x2a x2aVar = this.b;
                switch (b) {
                    case 0:
                        pz pzVar2 = x2aVar.h;
                        if (x2aVar.f.k == 1) {
                            pzVar2.setText("");
                            x2aVar.G.v(null, true, false);
                            u3a u3aVar = x2aVar.n;
                            if (u3aVar != null) {
                                u3aVar.K1(null);
                                x2aVar.n.L1(true, true);
                                x2aVar.n.I1();
                            }
                            pzVar2.clearAnimation();
                            pzVar2.animate().translationX(0.0f).setInterpolator(r53.h).start();
                            x2aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        g4a g4aVar2 = x2aVar.G;
                        if (!g4aVar2.t()) {
                            g4aVar2.p();
                            x2aVar.h.requestFocus();
                            g4aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        pz pzVar22 = x2aVar.h;
                        pzVar22.setText("");
                        x2aVar.G.v(null, true, false);
                        u3a u3aVar2 = x2aVar.n;
                        if (u3aVar2 != null) {
                            u3aVar2.K1(null);
                            x2aVar.n.L1(true, true);
                        }
                        pzVar22.clearAnimation();
                        pzVar22.animate().translationX(0.0f).setInterpolator(r53.h).start();
                        x2aVar.b(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, dve.e(36, 36, 53));
        if (!lk5.d) {
            a();
        }
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x2a.a():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.E8));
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
        ofFloat.addUpdateListener(new o69(this, (byte) 20));
        this.s.setDuration(120L);
        this.s.setInterpolator(r53.h);
        this.s.start();
    }

    public final void c(boolean z) {
        xy9 xy9Var = this.w;
        if (z) {
            if (xy9Var == null) {
                xy9 xy9Var2 = new xy9(this, (byte) 8);
                this.w = xy9Var2;
                hm.d3(xy9Var2, 340L);
                return;
            }
            return;
        }
        if (xy9Var != null) {
            hm.r(xy9Var);
            this.w = null;
        }
        hm.P3(this.c, false, true);
    }

    public final void d(boolean z) {
        ?? r6;
        u3a u3aVar;
        u3a u3aVar2;
        vy9 vy9Var = this.f;
        byte b = vy9Var.k;
        pz pzVar = this.h;
        int i = 2;
        if (b == 2 && ((pzVar.length() != 0 || ((u3aVar2 = this.n) != null && u3aVar2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (pzVar.length() <= 0 && ((u3aVar = this.n) == null || u3aVar.w3 <= 0.5f || (!u3aVar.r3 && u3aVar.getSelectedCategory() == null))) {
            r6 = 0;
        } else {
            r6 = 1;
        }
        vy9Var.b(r6);
        ImageView imageView = this.b;
        imageView.setClickable(r6);
        String str = null;
        if (r6 != 0) {
            str = nd6.M0(2131754874, null);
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
        g4a g4aVar = this.H;
        xt8 xt8Var = g4aVar.h0;
        x2a x2aVar = g4aVar.g0;
        g3a g3aVar = g4aVar.V;
        if (g3aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = xt8Var.getX() + x2aVar.getX();
            float y2 = xt8Var.getY() + x2aVar.getY();
            t82 t82Var = (t82) g3aVar;
            l63 l63Var = (l63) t82Var.b;
            k63 k63Var = l63Var.a;
            RectF rectF = hm.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            w69 delegate = ((x69) t82Var.c).getDelegate();
            float x2 = k63Var.getX() + x;
            if (l63Var.z == 1) {
                y = k63Var.getY() - hm.m;
            } else {
                y = k63Var.getY() + l63Var.c.getY();
            }
            delegate.j(canvas, rectF, 0.0f, x2, y + y2, 255, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void invalidate() {
        if (lk5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(52.0f), 1073741824));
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
        wqb wqbVar = this.G.a1;
        try {
            vy9 vy9Var = this.f;
            if (vy9Var != null) {
                vy9Var.a(brb.v0(brb.Bf, wqbVar));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        if (this.y && (frameLayout = this.a) != null) {
            int p1 = brb.p1(0.06f, brb.v0(brb.E8, wqbVar));
            if (this.E != null) {
                Drawable background = frameLayout.getBackground();
                ShapeDrawable shapeDrawable = this.E;
                if (background == shapeDrawable) {
                    if (p1 != this.F) {
                        brb.A1(p1, shapeDrawable);
                        frameLayout.invalidate();
                    }
                    this.F = p1;
                }
            }
            ShapeDrawable b0 = brb.b0(hm.L(18.0f), p1);
            this.E = b0;
            frameLayout.setBackground(b0);
            this.F = p1;
        }
    }
}
