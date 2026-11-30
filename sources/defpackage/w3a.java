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
public final class w3a extends FrameLayout implements qrb {
    public ShapeDrawable E;
    public int F;
    public final f5a G;
    public final f5a H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final rj3 d;
    public final View e;
    public final uz9 f;
    public final py h;
    public t4a n;
    public float r;
    public ValueAnimator s;
    public q0a w;
    public boolean x;
    public boolean y;

    public w3a(f5a f5aVar, Context context, boolean z) {
        super(context);
        trb trbVar = f5aVar.a1;
        this.H = f5aVar;
        this.G = f5aVar;
        this.x = false;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            vsb.h(xrb.G8, trbVar, this);
        }
        int M = hl.M(18.0f);
        int i = xrb.zf;
        Drawable b0 = xrb.b0(M, xrb.v0(i, trbVar));
        rsb M2 = vsb.M(i);
        frameLayout.setBackground(b0);
        vsb.j(frameLayout, b0, M2, null, trbVar);
        frameLayout.setClipToOutline(true);
        yi yiVar = xlc.a;
        frameLayout.setOutlineProvider(new vlc(0, hl.M(18.0f)));
        addView(frameLayout, rwe.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        uz9 uz9Var = new uz9();
        this.f = uz9Var;
        uz9Var.c(0, false, false);
        int i2 = xrb.Bf;
        uz9Var.a(xrb.v0(i2, trbVar));
        imageView.setImageDrawable(uz9Var);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final w3a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                w3a w3aVar = this.b;
                switch (b) {
                    case 0:
                        py pyVar = w3aVar.h;
                        if (w3aVar.f.k == 1) {
                            pyVar.setText("");
                            w3aVar.G.v(null, true, false);
                            t4a t4aVar = w3aVar.n;
                            if (t4aVar != null) {
                                t4aVar.L1(null);
                                w3aVar.n.M1(true, true);
                                w3aVar.n.J1();
                            }
                            pyVar.clearAnimation();
                            pyVar.animate().translationX(0.0f).setInterpolator(v43.h).start();
                            w3aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        f5a f5aVar2 = w3aVar.G;
                        if (!f5aVar2.t()) {
                            f5aVar2.p();
                            w3aVar.h.requestFocus();
                            f5aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        py pyVar2 = w3aVar.h;
                        pyVar2.setText("");
                        w3aVar.G.v(null, true, false);
                        t4a t4aVar2 = w3aVar.n;
                        if (t4aVar2 != null) {
                            t4aVar2.L1(null);
                            w3aVar.n.M1(true, true);
                        }
                        pyVar2.clearAnimation();
                        pyVar2.animate().translationX(0.0f).setInterpolator(v43.h).start();
                        w3aVar.b(false);
                        return;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, rwe.e(36, 36, 51));
        rj3 rj3Var = new rj3(this, context, z);
        this.d = rj3Var;
        frameLayout.addView(rj3Var, rwe.d(-1, -1.0f, 119, 36.0f, 0.0f, 0.0f, 0.0f));
        py pyVar = new py(this, context, trbVar, (byte) 3);
        this.h = pyVar;
        pyVar.addTextChangedListener(new xj6(this, (byte) 10));
        pyVar.setBackground(null);
        pyVar.setPadding(0, 0, hl.M(4.0f), 0);
        pyVar.setTextSize(1, 16.0f);
        pyVar.setHint(xd6.M0(2131745556, null));
        vsb.D(pyVar, i2, trbVar);
        vsb.X(pyVar, xrb.G6, trbVar);
        pyVar.setImeOptions(268435459);
        vsb.l(pyVar, 30, xrb.Di, trbVar);
        pyVar.setCursorSize(hl.M(20.0f));
        pyVar.setGravity(19);
        pyVar.setCursorWidth(1.5f);
        pyVar.setMaxLines(1);
        pyVar.setSingleLine(true);
        pyVar.setLines(1);
        pyVar.setTranslationY(hl.M(-1.0f));
        rj3Var.addView(pyVar, rwe.d(-1, -1.0f, 119, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = b00.e(context, 2131231233);
            vsb.x(this, e, i, trbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            rj3Var.addView(view, rwe.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) {
            public final w3a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                w3a w3aVar = this.b;
                switch (b) {
                    case 0:
                        py pyVar2 = w3aVar.h;
                        if (w3aVar.f.k == 1) {
                            pyVar2.setText("");
                            w3aVar.G.v(null, true, false);
                            t4a t4aVar = w3aVar.n;
                            if (t4aVar != null) {
                                t4aVar.L1(null);
                                w3aVar.n.M1(true, true);
                                w3aVar.n.J1();
                            }
                            pyVar2.clearAnimation();
                            pyVar2.animate().translationX(0.0f).setInterpolator(v43.h).start();
                            w3aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        f5a f5aVar2 = w3aVar.G;
                        if (!f5aVar2.t()) {
                            f5aVar2.p();
                            w3aVar.h.requestFocus();
                            f5aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        py pyVar22 = w3aVar.h;
                        pyVar22.setText("");
                        w3aVar.G.v(null, true, false);
                        t4a t4aVar2 = w3aVar.n;
                        if (t4aVar2 != null) {
                            t4aVar2.L1(null);
                            w3aVar.n.M1(true, true);
                        }
                        pyVar22.clearAnimation();
                        pyVar22.animate().translationX(0.0f).setInterpolator(v43.h).start();
                        w3aVar.b(false);
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i3 = xrb.i6;
        hf0 f0 = xrb.f0(xrb.v0(i3, trbVar), 1, hl.M(15.0f));
        rsb M3 = vsb.M(i3);
        imageView2.setBackground(f0);
        vsb.j(imageView2, f0, null, M3, trbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final w3a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                w3a w3aVar = this.b;
                switch (b) {
                    case 0:
                        py pyVar2 = w3aVar.h;
                        if (w3aVar.f.k == 1) {
                            pyVar2.setText("");
                            w3aVar.G.v(null, true, false);
                            t4a t4aVar = w3aVar.n;
                            if (t4aVar != null) {
                                t4aVar.L1(null);
                                w3aVar.n.M1(true, true);
                                w3aVar.n.J1();
                            }
                            pyVar2.clearAnimation();
                            pyVar2.animate().translationX(0.0f).setInterpolator(v43.h).start();
                            w3aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        f5a f5aVar2 = w3aVar.G;
                        if (!f5aVar2.t()) {
                            f5aVar2.p();
                            w3aVar.h.requestFocus();
                            f5aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        py pyVar22 = w3aVar.h;
                        pyVar22.setText("");
                        w3aVar.G.v(null, true, false);
                        t4a t4aVar2 = w3aVar.n;
                        if (t4aVar2 != null) {
                            t4aVar2.L1(null);
                            w3aVar.n.M1(true, true);
                        }
                        pyVar22.clearAnimation();
                        pyVar22.animate().translationX(0.0f).setInterpolator(v43.h).start();
                        w3aVar.b(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, rwe.e(36, 36, 53));
        if (!uk5.d) {
            a();
        }
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w3a.a():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.E8));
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
        ofFloat.addUpdateListener(new q79(this, (byte) 18));
        this.s.setDuration(120L);
        this.s.setInterpolator(v43.h);
        this.s.start();
    }

    public final void c(boolean z) {
        q0a q0aVar = this.w;
        if (z) {
            if (q0aVar == null) {
                q0a q0aVar2 = new q0a(this, (byte) 7);
                this.w = q0aVar2;
                hl.e3(q0aVar2, 340L);
                return;
            }
            return;
        }
        if (q0aVar != null) {
            hl.r(q0aVar);
            this.w = null;
        }
        hl.Q3(this.c, false, true);
    }

    public final void d(boolean z) {
        ?? r6;
        t4a t4aVar;
        t4a t4aVar2;
        uz9 uz9Var = this.f;
        byte b = uz9Var.k;
        py pyVar = this.h;
        int i = 2;
        if (b == 2 && ((pyVar.length() != 0 || ((t4aVar2 = this.n) != null && t4aVar2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (pyVar.length() <= 0 && ((t4aVar = this.n) == null || t4aVar.w3 <= 0.5f || (!t4aVar.r3 && t4aVar.getSelectedCategory() == null))) {
            r6 = 0;
        } else {
            r6 = 1;
        }
        uz9Var.b(r6);
        ImageView imageView = this.b;
        imageView.setClickable(r6);
        String str = null;
        if (r6 != 0) {
            str = xd6.M0(2131754874, null);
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
        f5a f5aVar = this.H;
        xu8 xu8Var = f5aVar.h0;
        w3a w3aVar = f5aVar.g0;
        f4a f4aVar = f5aVar.V;
        if (f4aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = xu8Var.getX() + w3aVar.getX();
            float y2 = xu8Var.getY() + w3aVar.getY();
            x72 x72Var = (x72) f4aVar;
            p53 p53Var = (p53) x72Var.b;
            o53 o53Var = p53Var.a;
            RectF rectF = hl.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            v79 delegate = ((w79) x72Var.c).getDelegate();
            float x2 = o53Var.getX() + x;
            if (p53Var.z == 1) {
                y = o53Var.getY() - hl.m;
            } else {
                y = o53Var.getY() + p53Var.c.getY();
            }
            delegate.j(canvas, rectF, 0.0f, x2, y + y2, 255, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void invalidate() {
        if (uk5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(52.0f), 1073741824));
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
        trb trbVar = this.G.a1;
        try {
            uz9 uz9Var = this.f;
            if (uz9Var != null) {
                uz9Var.a(xrb.v0(xrb.Bf, trbVar));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
        if (this.y && (frameLayout = this.a) != null) {
            int p1 = xrb.p1(0.06f, xrb.v0(xrb.E8, trbVar));
            if (this.E != null) {
                Drawable background = frameLayout.getBackground();
                ShapeDrawable shapeDrawable = this.E;
                if (background == shapeDrawable) {
                    if (p1 != this.F) {
                        xrb.A1(p1, shapeDrawable);
                        frameLayout.invalidate();
                    }
                    this.F = p1;
                }
            }
            ShapeDrawable b0 = xrb.b0(hl.M(18.0f), p1);
            this.E = b0;
            frameLayout.setBackground(b0);
            this.F = p1;
        }
    }
}
