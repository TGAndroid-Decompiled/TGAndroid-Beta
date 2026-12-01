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
public final class y4a extends FrameLayout implements vsb {
    public ShapeDrawable E;
    public int F;
    public final h6a G;
    public final h6a H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final kk3 d;
    public final View e;
    public final x0a f;
    public final bz h;
    public v5a n;
    public float r;
    public ValueAnimator s;
    public w0a w;
    public boolean x;
    public boolean y;

    public y4a(h6a h6aVar, Context context, boolean z) {
        super(context);
        ysb ysbVar = h6aVar.a1;
        this.H = h6aVar;
        this.G = h6aVar;
        this.x = false;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            aub.h(ctb.G8, ysbVar, this);
        }
        int M = gl.M(18.0f);
        int i = ctb.zf;
        Drawable b0 = ctb.b0(M, ctb.v0(i, ysbVar));
        wtb M2 = aub.M(i);
        frameLayout.setBackground(b0);
        aub.j(frameLayout, b0, M2, null, ysbVar);
        frameLayout.setClipToOutline(true);
        xi xiVar = bnc.a;
        frameLayout.setOutlineProvider(new zmc(0, gl.M(18.0f)));
        addView(frameLayout, uxe.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        x0a x0aVar = new x0a();
        this.f = x0aVar;
        x0aVar.c(0, false, false);
        int i2 = ctb.Bf;
        x0aVar.a(ctb.v0(i2, ysbVar));
        imageView.setImageDrawable(x0aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final y4a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                y4a y4aVar = this.b;
                switch (b) {
                    case 0:
                        bz bzVar = y4aVar.h;
                        if (y4aVar.f.k == 1) {
                            bzVar.setText("");
                            y4aVar.G.v(null, true, false);
                            v5a v5aVar = y4aVar.n;
                            if (v5aVar != null) {
                                v5aVar.O1(null);
                                y4aVar.n.P1(true, true);
                                y4aVar.n.M1();
                            }
                            bzVar.clearAnimation();
                            bzVar.animate().translationX(0.0f).setInterpolator(q53.h).start();
                            y4aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        h6a h6aVar2 = y4aVar.G;
                        if (!h6aVar2.t()) {
                            h6aVar2.p();
                            y4aVar.h.requestFocus();
                            h6aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        bz bzVar2 = y4aVar.h;
                        bzVar2.setText("");
                        y4aVar.G.v(null, true, false);
                        v5a v5aVar2 = y4aVar.n;
                        if (v5aVar2 != null) {
                            v5aVar2.O1(null);
                            y4aVar.n.P1(true, true);
                        }
                        bzVar2.clearAnimation();
                        bzVar2.animate().translationX(0.0f).setInterpolator(q53.h).start();
                        y4aVar.b(false);
                        return;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, uxe.e(36, 36, 51));
        kk3 kk3Var = new kk3(this, context, z);
        this.d = kk3Var;
        frameLayout.addView(kk3Var, uxe.d(-1, -1.0f, 119, 36.0f, 0.0f, 0.0f, 0.0f));
        bz bzVar = new bz(this, context, ysbVar, (byte) 3);
        this.h = bzVar;
        bzVar.addTextChangedListener(new vk6(this, (byte) 10));
        bzVar.setBackground(null);
        bzVar.setPadding(0, 0, gl.M(4.0f), 0);
        bzVar.setTextSize(1, 16.0f);
        bzVar.setHint(ve6.M0(2131745556, null));
        aub.D(bzVar, i2, ysbVar);
        aub.X(bzVar, ctb.G6, ysbVar);
        bzVar.setImeOptions(268435459);
        aub.l(bzVar, 30, ctb.Di, ysbVar);
        bzVar.setCursorSize(gl.M(20.0f));
        bzVar.setGravity(19);
        bzVar.setCursorWidth(1.5f);
        bzVar.setMaxLines(1);
        bzVar.setSingleLine(true);
        bzVar.setLines(1);
        bzVar.setTranslationY(gl.M(-1.0f));
        kk3Var.addView(bzVar, uxe.d(-1, -1.0f, 119, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = m00.e(context, 2131231233);
            aub.x(this, e, i, ysbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            kk3Var.addView(view, uxe.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) {
            public final y4a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                y4a y4aVar = this.b;
                switch (b) {
                    case 0:
                        bz bzVar2 = y4aVar.h;
                        if (y4aVar.f.k == 1) {
                            bzVar2.setText("");
                            y4aVar.G.v(null, true, false);
                            v5a v5aVar = y4aVar.n;
                            if (v5aVar != null) {
                                v5aVar.O1(null);
                                y4aVar.n.P1(true, true);
                                y4aVar.n.M1();
                            }
                            bzVar2.clearAnimation();
                            bzVar2.animate().translationX(0.0f).setInterpolator(q53.h).start();
                            y4aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        h6a h6aVar2 = y4aVar.G;
                        if (!h6aVar2.t()) {
                            h6aVar2.p();
                            y4aVar.h.requestFocus();
                            h6aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        bz bzVar22 = y4aVar.h;
                        bzVar22.setText("");
                        y4aVar.G.v(null, true, false);
                        v5a v5aVar2 = y4aVar.n;
                        if (v5aVar2 != null) {
                            v5aVar2.O1(null);
                            y4aVar.n.P1(true, true);
                        }
                        bzVar22.clearAnimation();
                        bzVar22.animate().translationX(0.0f).setInterpolator(q53.h).start();
                        y4aVar.b(false);
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i3 = ctb.i6;
        rf0 f0 = ctb.f0(ctb.v0(i3, ysbVar), 1, gl.M(15.0f));
        wtb M3 = aub.M(i3);
        imageView2.setBackground(f0);
        aub.j(imageView2, f0, null, M3, ysbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final y4a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                y4a y4aVar = this.b;
                switch (b) {
                    case 0:
                        bz bzVar2 = y4aVar.h;
                        if (y4aVar.f.k == 1) {
                            bzVar2.setText("");
                            y4aVar.G.v(null, true, false);
                            v5a v5aVar = y4aVar.n;
                            if (v5aVar != null) {
                                v5aVar.O1(null);
                                y4aVar.n.P1(true, true);
                                y4aVar.n.M1();
                            }
                            bzVar2.clearAnimation();
                            bzVar2.animate().translationX(0.0f).setInterpolator(q53.h).start();
                            y4aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        h6a h6aVar2 = y4aVar.G;
                        if (!h6aVar2.t()) {
                            h6aVar2.p();
                            y4aVar.h.requestFocus();
                            h6aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        bz bzVar22 = y4aVar.h;
                        bzVar22.setText("");
                        y4aVar.G.v(null, true, false);
                        v5a v5aVar2 = y4aVar.n;
                        if (v5aVar2 != null) {
                            v5aVar2.O1(null);
                            y4aVar.n.P1(true, true);
                        }
                        bzVar22.clearAnimation();
                        bzVar22.animate().translationX(0.0f).setInterpolator(q53.h).start();
                        y4aVar.b(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, uxe.e(36, 36, 53));
        if (!sl5.d) {
            a();
        }
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y4a.a():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.E8));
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
        ofFloat.addUpdateListener(new w79(this, (byte) 22));
        this.s.setDuration(120L);
        this.s.setInterpolator(q53.h);
        this.s.start();
    }

    public final void c(boolean z) {
        w0a w0aVar = this.w;
        if (z) {
            if (w0aVar == null) {
                w0a w0aVar2 = new w0a(this, (byte) 9);
                this.w = w0aVar2;
                gl.e3(w0aVar2, 340L);
                return;
            }
            return;
        }
        if (w0aVar != null) {
            gl.r(w0aVar);
            this.w = null;
        }
        gl.Q3(this.c, false, true);
    }

    public final void d(boolean z) {
        ?? r6;
        v5a v5aVar;
        v5a v5aVar2;
        x0a x0aVar = this.f;
        byte b = x0aVar.k;
        bz bzVar = this.h;
        int i = 2;
        if (b == 2 && ((bzVar.length() != 0 || ((v5aVar2 = this.n) != null && v5aVar2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (bzVar.length() <= 0 && ((v5aVar = this.n) == null || v5aVar.w3 <= 0.5f || (!v5aVar.r3 && v5aVar.getSelectedCategory() == null))) {
            r6 = 0;
        } else {
            r6 = 1;
        }
        x0aVar.b(r6);
        ImageView imageView = this.b;
        imageView.setClickable(r6);
        String str = null;
        if (r6 != 0) {
            str = ve6.M0(2131754874, null);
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
        h6a h6aVar = this.H;
        aw8 aw8Var = h6aVar.h0;
        y4a y4aVar = h6aVar.g0;
        h5a h5aVar = h6aVar.V;
        if (h5aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = aw8Var.getX() + y4aVar.getX();
            float y2 = aw8Var.getY() + y4aVar.getY();
            r82 r82Var = (r82) h5aVar;
            k63 k63Var = (k63) r82Var.b;
            j63 j63Var = k63Var.a;
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            x89 delegate = ((y89) r82Var.c).getDelegate();
            float x2 = j63Var.getX() + x;
            if (k63Var.z == 1) {
                y = j63Var.getY() - gl.m;
            } else {
                y = j63Var.getY() + k63Var.c.getY();
            }
            delegate.q(canvas, rectF, 0.0f, x2, y + y2, 255, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void invalidate() {
        if (sl5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(52.0f), 1073741824));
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
        ysb ysbVar = this.G.a1;
        try {
            x0a x0aVar = this.f;
            if (x0aVar != null) {
                x0aVar.a(ctb.v0(ctb.Bf, ysbVar));
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
        if (this.y && (frameLayout = this.a) != null) {
            int p1 = ctb.p1(0.06f, ctb.v0(ctb.E8, ysbVar));
            if (this.E != null) {
                Drawable background = frameLayout.getBackground();
                ShapeDrawable shapeDrawable = this.E;
                if (background == shapeDrawable) {
                    if (p1 != this.F) {
                        ctb.A1(p1, shapeDrawable);
                        frameLayout.invalidate();
                    }
                    this.F = p1;
                }
            }
            ShapeDrawable b0 = ctb.b0(gl.M(18.0f), p1);
            this.E = b0;
            frameLayout.setBackground(b0);
            this.F = p1;
        }
    }
}
