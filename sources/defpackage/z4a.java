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
public final class z4a extends FrameLayout implements xsb {
    public ShapeDrawable E;
    public int F;
    public final i6a G;
    public final i6a H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final kk3 d;
    public final View e;
    public final y0a f;
    public final bz h;
    public w5a n;
    public float r;
    public ValueAnimator s;
    public n0a w;
    public boolean x;
    public boolean y;

    public z4a(i6a i6aVar, Context context, boolean z) {
        super(context);
        atb atbVar = i6aVar.a1;
        this.H = i6aVar;
        this.G = i6aVar;
        this.x = false;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            cub.h(etb.G8, atbVar, this);
        }
        int M = gl.M(18.0f);
        int i = etb.zf;
        Drawable b0 = etb.b0(M, etb.v0(i, atbVar));
        ytb M2 = cub.M(i);
        frameLayout.setBackground(b0);
        cub.j(frameLayout, b0, M2, null, atbVar);
        frameLayout.setClipToOutline(true);
        xi xiVar = fnc.a;
        frameLayout.setOutlineProvider(new dnc(0, gl.M(18.0f)));
        addView(frameLayout, vxe.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        y0a y0aVar = new y0a();
        this.f = y0aVar;
        y0aVar.c(0, false, false);
        int i2 = etb.Bf;
        y0aVar.a(etb.v0(i2, atbVar));
        imageView.setImageDrawable(y0aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final z4a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                z4a z4aVar = this.b;
                switch (b) {
                    case 0:
                        bz bzVar = z4aVar.h;
                        if (z4aVar.f.k == 1) {
                            bzVar.setText("");
                            z4aVar.G.v(null, true, false);
                            w5a w5aVar = z4aVar.n;
                            if (w5aVar != null) {
                                w5aVar.O1(null);
                                z4aVar.n.P1(true, true);
                                z4aVar.n.M1();
                            }
                            bzVar.clearAnimation();
                            bzVar.animate().translationX(0.0f).setInterpolator(q53.h).start();
                            z4aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        i6a i6aVar2 = z4aVar.G;
                        if (!i6aVar2.t()) {
                            i6aVar2.p();
                            z4aVar.h.requestFocus();
                            i6aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        bz bzVar2 = z4aVar.h;
                        bzVar2.setText("");
                        z4aVar.G.v(null, true, false);
                        w5a w5aVar2 = z4aVar.n;
                        if (w5aVar2 != null) {
                            w5aVar2.O1(null);
                            z4aVar.n.P1(true, true);
                        }
                        bzVar2.clearAnimation();
                        bzVar2.animate().translationX(0.0f).setInterpolator(q53.h).start();
                        z4aVar.b(false);
                        return;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, vxe.e(36, 36, 51));
        kk3 kk3Var = new kk3(this, context, z);
        this.d = kk3Var;
        frameLayout.addView(kk3Var, vxe.d(-1, -1.0f, 119, 36.0f, 0.0f, 0.0f, 0.0f));
        bz bzVar = new bz(this, context, atbVar, (byte) 3);
        this.h = bzVar;
        bzVar.addTextChangedListener(new uk6(this, (byte) 10));
        bzVar.setBackground(null);
        bzVar.setPadding(0, 0, gl.M(4.0f), 0);
        bzVar.setTextSize(1, 16.0f);
        bzVar.setHint(ue6.M0(2131745551, null));
        cub.D(bzVar, i2, atbVar);
        cub.X(bzVar, etb.G6, atbVar);
        bzVar.setImeOptions(268435459);
        cub.l(bzVar, 30, etb.Di, atbVar);
        bzVar.setCursorSize(gl.M(20.0f));
        bzVar.setGravity(19);
        bzVar.setCursorWidth(1.5f);
        bzVar.setMaxLines(1);
        bzVar.setSingleLine(true);
        bzVar.setLines(1);
        bzVar.setTranslationY(gl.M(-1.0f));
        kk3Var.addView(bzVar, vxe.d(-1, -1.0f, 119, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = m00.e(context, 2131231233);
            cub.x(this, e, i, atbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            kk3Var.addView(view, vxe.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) {
            public final z4a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                z4a z4aVar = this.b;
                switch (b) {
                    case 0:
                        bz bzVar2 = z4aVar.h;
                        if (z4aVar.f.k == 1) {
                            bzVar2.setText("");
                            z4aVar.G.v(null, true, false);
                            w5a w5aVar = z4aVar.n;
                            if (w5aVar != null) {
                                w5aVar.O1(null);
                                z4aVar.n.P1(true, true);
                                z4aVar.n.M1();
                            }
                            bzVar2.clearAnimation();
                            bzVar2.animate().translationX(0.0f).setInterpolator(q53.h).start();
                            z4aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        i6a i6aVar2 = z4aVar.G;
                        if (!i6aVar2.t()) {
                            i6aVar2.p();
                            z4aVar.h.requestFocus();
                            i6aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        bz bzVar22 = z4aVar.h;
                        bzVar22.setText("");
                        z4aVar.G.v(null, true, false);
                        w5a w5aVar2 = z4aVar.n;
                        if (w5aVar2 != null) {
                            w5aVar2.O1(null);
                            z4aVar.n.P1(true, true);
                        }
                        bzVar22.clearAnimation();
                        bzVar22.animate().translationX(0.0f).setInterpolator(q53.h).start();
                        z4aVar.b(false);
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i3 = etb.i6;
        rf0 f0 = etb.f0(etb.v0(i3, atbVar), 1, gl.M(15.0f));
        ytb M3 = cub.M(i3);
        imageView2.setBackground(f0);
        cub.j(imageView2, f0, null, M3, atbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final z4a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                z4a z4aVar = this.b;
                switch (b) {
                    case 0:
                        bz bzVar2 = z4aVar.h;
                        if (z4aVar.f.k == 1) {
                            bzVar2.setText("");
                            z4aVar.G.v(null, true, false);
                            w5a w5aVar = z4aVar.n;
                            if (w5aVar != null) {
                                w5aVar.O1(null);
                                z4aVar.n.P1(true, true);
                                z4aVar.n.M1();
                            }
                            bzVar2.clearAnimation();
                            bzVar2.animate().translationX(0.0f).setInterpolator(q53.h).start();
                            z4aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        i6a i6aVar2 = z4aVar.G;
                        if (!i6aVar2.t()) {
                            i6aVar2.p();
                            z4aVar.h.requestFocus();
                            i6aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        bz bzVar22 = z4aVar.h;
                        bzVar22.setText("");
                        z4aVar.G.v(null, true, false);
                        w5a w5aVar2 = z4aVar.n;
                        if (w5aVar2 != null) {
                            w5aVar2.O1(null);
                            z4aVar.n.P1(true, true);
                        }
                        bzVar22.clearAnimation();
                        bzVar22.animate().translationX(0.0f).setInterpolator(q53.h).start();
                        z4aVar.b(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, vxe.e(36, 36, 53));
        if (!rl5.d) {
            a();
        }
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z4a.a():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.E8));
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
        ofFloat.addUpdateListener(new x79(this, (byte) 22));
        this.s.setDuration(120L);
        this.s.setInterpolator(q53.h);
        this.s.start();
    }

    public final void c(boolean z) {
        n0a n0aVar = this.w;
        if (z) {
            if (n0aVar == null) {
                n0a n0aVar2 = new n0a(this, (byte) 11);
                this.w = n0aVar2;
                gl.e3(n0aVar2, 340L);
                return;
            }
            return;
        }
        if (n0aVar != null) {
            gl.r(n0aVar);
            this.w = null;
        }
        gl.Q3(this.c, false, true);
    }

    public final void d(boolean z) {
        ?? r6;
        w5a w5aVar;
        w5a w5aVar2;
        y0a y0aVar = this.f;
        byte b = y0aVar.k;
        bz bzVar = this.h;
        int i = 2;
        if (b == 2 && ((bzVar.length() != 0 || ((w5aVar2 = this.n) != null && w5aVar2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (bzVar.length() <= 0 && ((w5aVar = this.n) == null || w5aVar.w3 <= 0.5f || (!w5aVar.r3 && w5aVar.getSelectedCategory() == null))) {
            r6 = 0;
        } else {
            r6 = 1;
        }
        y0aVar.b(r6);
        ImageView imageView = this.b;
        imageView.setClickable(r6);
        String str = null;
        if (r6 != 0) {
            str = ue6.M0(2131754874, null);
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
        i6a i6aVar = this.H;
        bw8 bw8Var = i6aVar.h0;
        z4a z4aVar = i6aVar.g0;
        i5a i5aVar = i6aVar.V;
        if (i5aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = bw8Var.getX() + z4aVar.getX();
            float y2 = bw8Var.getY() + z4aVar.getY();
            r82 r82Var = (r82) i5aVar;
            k63 k63Var = (k63) r82Var.b;
            j63 j63Var = k63Var.a;
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            z89 delegate = ((a99) r82Var.c).getDelegate();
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
        if (rl5.b(this)) {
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
        atb atbVar = this.G.a1;
        try {
            y0a y0aVar = this.f;
            if (y0aVar != null) {
                y0aVar.a(etb.v0(etb.Bf, atbVar));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
        if (this.y && (frameLayout = this.a) != null) {
            int p1 = etb.p1(0.06f, etb.v0(etb.E8, atbVar));
            if (this.E != null) {
                Drawable background = frameLayout.getBackground();
                ShapeDrawable shapeDrawable = this.E;
                if (background == shapeDrawable) {
                    if (p1 != this.F) {
                        etb.A1(p1, shapeDrawable);
                        frameLayout.invalidate();
                    }
                    this.F = p1;
                }
            }
            ShapeDrawable b0 = etb.b0(gl.M(18.0f), p1);
            this.E = b0;
            frameLayout.setBackground(b0);
            this.F = p1;
        }
    }
}
