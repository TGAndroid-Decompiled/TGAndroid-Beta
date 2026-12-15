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
public final class z8a extends FrameLayout implements oxb {
    public ShapeDrawable E;
    public int F;
    public final jaa G;
    public final jaa H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final zl3 d;
    public final View e;
    public final x4a f;
    public final a00 h;
    public w9a n;
    public float r;
    public ValueAnimator s;
    public fv9 w;
    public boolean x;
    public boolean y;

    public z8a(jaa jaaVar, Context context, boolean z) {
        super(context);
        rxb rxbVar = jaaVar.a1;
        this.H = jaaVar;
        this.G = jaaVar;
        this.x = false;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            xyb.h(vxb.A8, rxbVar, this);
        }
        int M = bm.M(18.0f);
        int i = vxb.tf;
        Drawable Y = vxb.Y(M, vxb.u0(i, rxbVar));
        tyb M2 = xyb.M(i);
        frameLayout.setBackground(Y);
        xyb.j(frameLayout, Y, M2, null, rxbVar);
        frameLayout.setClipToOutline(true);
        sj sjVar = zrc.a;
        frameLayout.setOutlineProvider(new xrc(0, bm.M(18.0f)));
        addView(frameLayout, x2f.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        x4a x4aVar = new x4a();
        this.f = x4aVar;
        x4aVar.c(0, false, false);
        int i2 = vxb.vf;
        x4aVar.a(vxb.u0(i2, rxbVar));
        imageView.setImageDrawable(x4aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final z8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                z8a z8aVar = this.b;
                switch (b) {
                    case 0:
                        a00 a00Var = z8aVar.h;
                        if (z8aVar.f.k == 1) {
                            a00Var.setText("");
                            z8aVar.G.v(null, true, false);
                            w9a w9aVar = z8aVar.n;
                            if (w9aVar != null) {
                                w9aVar.P1(null);
                                z8aVar.n.Q1(true, true);
                                z8aVar.n.N1();
                            }
                            a00Var.clearAnimation();
                            a00Var.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            z8aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        jaa jaaVar2 = z8aVar.G;
                        if (!jaaVar2.t()) {
                            jaaVar2.p();
                            z8aVar.h.requestFocus();
                            jaaVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        a00 a00Var2 = z8aVar.h;
                        a00Var2.setText("");
                        z8aVar.G.v(null, true, false);
                        w9a w9aVar2 = z8aVar.n;
                        if (w9aVar2 != null) {
                            w9aVar2.P1(null);
                            z8aVar.n.Q1(true, true);
                        }
                        a00Var2.clearAnimation();
                        a00Var2.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        z8aVar.b(false);
                        return;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, x2f.e(36, 36, 51));
        zl3 zl3Var = new zl3(this, context, z);
        this.d = zl3Var;
        frameLayout.addView(zl3Var, x2f.d(-1, -1.0f, 119, 36.0f, 0.0f, 0.0f, 0.0f));
        a00 a00Var = new a00(this, context, rxbVar, (byte) 3);
        this.h = a00Var;
        a00Var.addTextChangedListener(new nm6(this, (byte) 12));
        a00Var.setBackground(null);
        a00Var.setPadding(0, 0, bm.M(4.0f), 0);
        a00Var.setTextSize(1, 16.0f);
        a00Var.setHint(fi6.M0(2131745476, null));
        xyb.D(a00Var, i2, rxbVar);
        xyb.X(a00Var, vxb.A6, rxbVar);
        a00Var.setImeOptions(268435459);
        xyb.l(a00Var, 30, vxb.vi, rxbVar);
        a00Var.setCursorSize(bm.M(20.0f));
        a00Var.setGravity(19);
        a00Var.setCursorWidth(1.5f);
        a00Var.setMaxLines(1);
        a00Var.setSingleLine(true);
        a00Var.setLines(1);
        a00Var.setTranslationY(bm.M(-1.0f));
        zl3Var.addView(a00Var, x2f.d(-1, -1.0f, 119, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = o40.e(context, 2131231233);
            xyb.x(this, e, i, rxbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            zl3Var.addView(view, x2f.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) {
            public final z8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                z8a z8aVar = this.b;
                switch (b) {
                    case 0:
                        a00 a00Var2 = z8aVar.h;
                        if (z8aVar.f.k == 1) {
                            a00Var2.setText("");
                            z8aVar.G.v(null, true, false);
                            w9a w9aVar = z8aVar.n;
                            if (w9aVar != null) {
                                w9aVar.P1(null);
                                z8aVar.n.Q1(true, true);
                                z8aVar.n.N1();
                            }
                            a00Var2.clearAnimation();
                            a00Var2.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            z8aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        jaa jaaVar2 = z8aVar.G;
                        if (!jaaVar2.t()) {
                            jaaVar2.p();
                            z8aVar.h.requestFocus();
                            jaaVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        a00 a00Var22 = z8aVar.h;
                        a00Var22.setText("");
                        z8aVar.G.v(null, true, false);
                        w9a w9aVar2 = z8aVar.n;
                        if (w9aVar2 != null) {
                            w9aVar2.P1(null);
                            z8aVar.n.Q1(true, true);
                        }
                        a00Var22.clearAnimation();
                        a00Var22.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        z8aVar.b(false);
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i3 = vxb.c6;
        tv9 c0 = vxb.c0(vxb.u0(i3, rxbVar), 1, bm.M(15.0f));
        tyb M3 = xyb.M(i3);
        imageView2.setBackground(c0);
        xyb.j(imageView2, c0, null, M3, rxbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final z8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                z8a z8aVar = this.b;
                switch (b) {
                    case 0:
                        a00 a00Var2 = z8aVar.h;
                        if (z8aVar.f.k == 1) {
                            a00Var2.setText("");
                            z8aVar.G.v(null, true, false);
                            w9a w9aVar = z8aVar.n;
                            if (w9aVar != null) {
                                w9aVar.P1(null);
                                z8aVar.n.Q1(true, true);
                                z8aVar.n.N1();
                            }
                            a00Var2.clearAnimation();
                            a00Var2.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            z8aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        jaa jaaVar2 = z8aVar.G;
                        if (!jaaVar2.t()) {
                            jaaVar2.p();
                            z8aVar.h.requestFocus();
                            jaaVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        a00 a00Var22 = z8aVar.h;
                        a00Var22.setText("");
                        z8aVar.G.v(null, true, false);
                        w9a w9aVar2 = z8aVar.n;
                        if (w9aVar2 != null) {
                            w9aVar2.P1(null);
                            z8aVar.n.Q1(true, true);
                        }
                        a00Var22.clearAnimation();
                        a00Var22.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        z8aVar.b(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, x2f.e(36, 36, 53));
        if (!yo5.d) {
            a();
        }
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z8a.a():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.y8));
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
        ofFloat.addUpdateListener(new b29(this, (byte) 29));
        this.s.setDuration(120L);
        this.s.setInterpolator(f73.h);
        this.s.start();
    }

    public final void c(boolean z) {
        fv9 fv9Var = this.w;
        if (z) {
            if (fv9Var == null) {
                fv9 fv9Var2 = new fv9(this, (byte) 22);
                this.w = fv9Var2;
                bm.g3(fv9Var2, 340L);
                return;
            }
            return;
        }
        if (fv9Var != null) {
            bm.r(fv9Var);
            this.w = null;
        }
        bm.S3(this.c, false, true);
    }

    public final void d(boolean z) {
        ?? r6;
        w9a w9aVar;
        w9a w9aVar2;
        x4a x4aVar = this.f;
        byte b = x4aVar.k;
        a00 a00Var = this.h;
        int i = 2;
        if (b == 2 && ((a00Var.length() != 0 || ((w9aVar2 = this.n) != null && w9aVar2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (a00Var.length() <= 0 && ((w9aVar = this.n) == null || w9aVar.x3 <= 0.5f || (!w9aVar.s3 && w9aVar.getSelectedCategory() == null))) {
            r6 = 0;
        } else {
            r6 = 1;
        }
        x4aVar.b(r6);
        ImageView imageView = this.b;
        imageView.setClickable(r6);
        String str = null;
        if (r6 != 0) {
            str = fi6.M0(2131754874, null);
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
        jaa jaaVar = this.H;
        e09 e09Var = jaaVar.h0;
        z8a z8aVar = jaaVar.g0;
        i9a i9aVar = jaaVar.V;
        if (i9aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = e09Var.getX() + z8aVar.getX();
            float y2 = e09Var.getY() + z8aVar.getY();
            l92 l92Var = (l92) i9aVar;
            z73 z73Var = (z73) l92Var.b;
            y73 y73Var = z73Var.a;
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            fd9 delegate = ((gd9) l92Var.c).getDelegate();
            float x2 = y73Var.getX() + x;
            if (z73Var.z == 1) {
                y = y73Var.getY() - bm.m;
            } else {
                y = y73Var.getY() + z73Var.c.getY();
            }
            delegate.t(canvas, rectF, 0.0f, x2, y + y2, 255, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void invalidate() {
        if (yo5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(52.0f), 1073741824));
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
        rxb rxbVar = this.G.a1;
        try {
            x4a x4aVar = this.f;
            if (x4aVar != null) {
                x4aVar.a(vxb.u0(vxb.vf, rxbVar));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        if (this.y && (frameLayout = this.a) != null) {
            int p1 = vxb.p1(0.06f, vxb.u0(vxb.y8, rxbVar));
            if (this.E != null) {
                Drawable background = frameLayout.getBackground();
                ShapeDrawable shapeDrawable = this.E;
                if (background == shapeDrawable) {
                    if (p1 != this.F) {
                        vxb.A1(p1, shapeDrawable);
                        frameLayout.invalidate();
                    }
                    this.F = p1;
                }
            }
            ShapeDrawable Y = vxb.Y(bm.M(18.0f), p1);
            this.E = Y;
            frameLayout.setBackground(Y);
            this.F = p1;
        }
    }
}
