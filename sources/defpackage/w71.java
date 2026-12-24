package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class w71 extends FrameLayout implements h0c {
    public float[] E;
    public final i81 F;
    public final jo a;
    public final TextView[] b;
    public final RectF c;
    public final ci6 d;
    public Float e;
    public Float f;
    public final gn h;
    public final gn n;
    public final gn r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    private Path y;

    public w71(i81 i81Var, Context context) {
        super(context);
        float f;
        this.F = i81Var;
        this.b = new TextView[3];
        this.c = new RectF();
        this.d = new ci6();
        a73 a73Var = a73.h;
        this.h = new gn(450L, this, a73Var);
        this.n = new gn(450L, this, a73Var);
        this.r = new gn(450L, this, a73Var);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new Paint(1);
        jo joVar = new jo(context, false, false, false);
        this.a = joVar;
        joVar.b(0.35f, 350L, a73Var);
        joVar.setTypeface(bm.o());
        joVar.setTextSize(bm.M(20.0f));
        joVar.setText(wi6.M0(2131744297, null));
        joVar.setGravity(17);
        r1c.U(joVar, p0c.A6, null);
        addView(joVar, o6f.e(-2, 26, 49));
        for (int i = 0; i < 3; i++) {
            this.b[i] = new TextView(context);
            this.b[i].setTextSize(1, 13.0f);
            this.b[i].setGravity(17);
            this.b[i].setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
            if (i == 0) {
                this.b[i].setText(wi6.M0(2131744296, null));
            } else if (i == 1) {
                this.b[i].setAlpha(0.0f);
                this.b[i].setText(wi6.M0(2131744294, null));
                this.b[i].setVisibility(4);
            } else if (i == 2) {
                this.b[i].setText(wi6.M0(2131744302, null));
                this.b[i].setAlpha(0.0f);
                this.b[i].setVisibility(4);
            }
            r1c.X(this.b[i], p0c.v6, null);
            View view = this.b[i];
            if (i == 2) {
                f = 12.0f;
            } else {
                f = -6.0f;
            }
            addView(view, o6f.d(-2, -2.0f, 17, 0.0f, f, 0.0f, 0.0f));
        }
        this.d.g(p0c.v0(null, p0c.t8, false), p0c.p1(0.2f, p0c.v0(null, p0c.v6, false)));
        this.d.k(4.0f);
        this.d.setCallback(this);
    }

    public final void a(float f, float f2, Canvas canvas, Paint paint, RectF rectF) {
        Path path = this.y;
        if (path == null) {
            this.y = new Path();
        } else {
            path.rewind();
        }
        float[] fArr = this.E;
        if (fArr == null) {
            fArr = new float[8];
            this.E = fArr;
        }
        fArr[7] = f;
        fArr[6] = f;
        fArr[1] = f;
        fArr[0] = f;
        fArr[5] = f2;
        fArr[4] = f2;
        fArr[3] = f2;
        fArr[2] = f2;
        this.y.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.y, paint);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.t8));
    }

    public final void b(float f, float f2, boolean z) {
        String M0;
        if (z) {
            M0 = wi6.M0(2131744297, null);
        } else {
            M0 = wi6.M0(2131744303, null);
        }
        this.a.setText(M0);
        if (z) {
            int i = (f > 0.01f ? 1 : (f == 0.01f ? 0 : -1));
            TextView[] textViewArr = this.b;
            if (i < 0) {
                textViewArr[1].setText(wi6.a0(null, null, 2131744293, i81.l0(f)));
            } else {
                textViewArr[1].setText(wi6.a0(null, null, 2131744294, i81.l0(f)));
            }
            c(1);
        } else {
            c(2);
        }
        this.e = Float.valueOf(f);
        this.f = Float.valueOf(f2);
        invalidate();
    }

    public final void c(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = false;
        if (System.currentTimeMillis() - this.F.b0 > 40) {
            z = true;
        } else {
            z = false;
        }
        TextView[] textViewArr = this.b;
        TextView textView = textViewArr[0];
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        d(textView, z2, z);
        TextView textView2 = textViewArr[1];
        if (i == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        d(textView2, z3, z);
        TextView textView3 = textViewArr[2];
        if (i == 2) {
            z4 = true;
        }
        d(textView3, z4, z);
    }

    public final void d(TextView textView, boolean z, boolean z2) {
        if (textView == null) {
            return;
        }
        int i = 0;
        if (textView.getParent() == null) {
            z2 = false;
        }
        Integer num = null;
        textView.animate().setListener(null).cancel();
        float f = 1.0f;
        float f2 = 0.0f;
        if (!z2) {
            if (!z) {
                i = 4;
            }
            textView.setVisibility(i);
            if (z) {
                num = 1;
            }
            textView.setTag(num);
            if (!z) {
                f = 0.0f;
            }
            textView.setAlpha(f);
            if (!z) {
                f2 = bm.M(8.0f);
            }
            textView.setTranslationY(f2);
            invalidate();
        } else if (z) {
            if (textView.getVisibility() != 0) {
                textView.setVisibility(0);
                textView.setAlpha(0.0f);
                textView.setTranslationY(bm.M(8.0f));
            }
            textView.animate().alpha(1.0f).translationY(0.0f).setInterpolator(a73.h).setDuration(340L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final w71 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r2;
                    w71 w71Var = this.b;
                    switch (b) {
                        case 0:
                            w71Var.invalidate();
                            return;
                        default:
                            w71Var.invalidate();
                            return;
                    }
                }
            }).start();
        } else {
            textView.animate().alpha(0.0f).translationY(bm.M(8.0f)).setListener(new xk4(textView)).setInterpolator(a73.h).setDuration(340L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final w71 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r2;
                    w71 w71Var = this.b;
                    switch (b) {
                        case 0:
                            w71Var.invalidate();
                            return;
                        default:
                            w71Var.invalidate();
                            return;
                    }
                }
            }).start();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float floatValue;
        float floatValue2;
        RectF rectF;
        int i;
        float f2;
        float f3;
        float alpha = 1.0f - this.b[2].getAlpha();
        if (this.e == null) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f4 = this.r.f(false, f);
        Float f5 = this.e;
        if (f5 == null) {
            floatValue = 0.0f;
        } else {
            floatValue = f5.floatValue();
        }
        gn gnVar = this.h;
        float f6 = gnVar.f(false, floatValue);
        Float f7 = this.f;
        if (f7 == null) {
            floatValue2 = 0.0f;
        } else {
            floatValue2 = f7.floatValue();
        }
        float f8 = this.n.f(false, floatValue2);
        int i2 = p0c.t8;
        int v0 = p0c.v0(null, i2, false);
        Paint paint = this.s;
        paint.setColor(v0);
        paint.setAlpha((int) (paint.getAlpha() * alpha));
        RectF rectF2 = bm.P;
        RectF rectF3 = this.c;
        float f9 = 1.0f - f4;
        rectF2.set(Math.max((Math.max(bm.M(4.0f), rectF3.width() * f8) * f9) + rectF3.left, (Math.max(bm.M(4.0f), rectF3.width() * f6) * f9) + rectF3.left) + bm.M(1.0f), rectF3.top, rectF3.right, rectF3.bottom);
        if (rectF2.left < rectF2.right && rectF2.width() > bm.M(3.0f)) {
            rectF = rectF3;
            a(bm.M(bm.Y1(f4, 1, 2)), bm.M(2.0f), canvas, paint, rectF2);
        } else {
            rectF = rectF3;
        }
        ci6 ci6Var = this.d;
        ci6Var.f(rectF);
        ci6Var.setAlpha((int) (255.0f * alpha * f4));
        ci6Var.draw(canvas);
        int i3 = p0c.b7;
        int f10 = fp2.f(0.75f, p0c.v0(null, i3, false), p0c.v0(null, i2, false));
        Paint paint2 = this.x;
        paint2.setColor(f10);
        paint2.setAlpha((int) (paint2.getAlpha() * alpha));
        rectF2.set((Math.max(bm.M(4.0f), rectF.width() * f6) * f9) + rectF.left + bm.M(1.0f), rectF.top, (Math.max(bm.M(4.0f), rectF.width() * f8) * f9) + rectF.left, rectF.bottom);
        if (rectF2.width() > bm.M(3.0f)) {
            float M = bm.M(1.0f);
            if (f8 > 0.97f) {
                f3 = 2.0f;
            } else {
                f3 = 1.0f;
            }
            float M2 = bm.M(f3);
            i = i3;
            a(M, M2, canvas, paint2, rectF2);
        } else {
            i = i3;
        }
        int v02 = p0c.v0(null, i, false);
        Paint paint3 = this.w;
        paint3.setColor(v02);
        paint3.setAlpha((int) (paint3.getAlpha() * alpha));
        float f11 = rectF.left;
        rectF2.set(f11, rectF.top, (Math.max(bm.M(4.0f), rectF.width() * f6) * f9) + f11, rectF.bottom);
        float M3 = bm.M(2.0f);
        if (f6 > 0.97f) {
            f2 = 2.0f;
        } else {
            f2 = 1.0f;
        }
        a(M3, bm.M(f2), canvas, paint3, rectF2);
        if (f4 > 0.0f || gnVar.i) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        int min = (int) Math.min(bm.M(174.0f), size * 0.8d);
        measureChildren(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
        int M = bm.M(72.0f);
        int i5 = 0;
        int i6 = 0;
        while (true) {
            TextView[] textViewArr = this.b;
            if (i5 < textViewArr.length) {
                int measuredHeight = textViewArr[i5].getMeasuredHeight();
                if (i5 == 2) {
                    i4 = bm.M(16.0f);
                } else {
                    i4 = 0;
                }
                i6 = Math.max(i6, measuredHeight - i4);
                i5++;
            } else {
                setMeasuredDimension(size, M + i6);
                this.c.set((size - min) / 2.0f, i3 - bm.M(30.0f), (size + min) / 2.0f, i3 - bm.M(26.0f));
                return;
            }
        }
    }

    @Override
    public final void updateColors() {
        try {
            ci6 ci6Var = this.d;
            if (ci6Var != null) {
                ci6Var.g(p0c.v0(null, p0c.t8, false), p0c.p1(0.2f, p0c.v0(null, p0c.v6, false)));
                invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
