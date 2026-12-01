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
public final class z61 extends FrameLayout implements ssb {
    public float[] E;
    public final l71 F;
    public final hn a;
    public final TextView[] b;
    public final RectF c;
    public final ae6 d;
    public Float e;
    public Float f;
    public final lm h;
    public final lm n;
    public final lm r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    private Path y;

    public z61(l71 l71Var, Context context) {
        super(context);
        float f;
        this.F = l71Var;
        this.b = new TextView[3];
        this.c = new RectF();
        this.d = new ae6();
        q53 q53Var = q53.h;
        this.h = new lm(450L, this, q53Var);
        this.n = new lm(450L, this, q53Var);
        this.r = new lm(450L, this, q53Var);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new Paint(1);
        hn hnVar = new hn(context, false, false, false);
        this.a = hnVar;
        hnVar.b(0.35f, 350L, q53Var);
        hnVar.setTypeface(gl.o());
        hnVar.setTextSize(gl.M(20.0f));
        hnVar.setText(ue6.M0(2131744465, null));
        hnVar.setGravity(17);
        xtb.U(hnVar, zsb.G6, null);
        addView(hnVar, rxe.e(-2, 26, 49));
        for (int i = 0; i < 3; i++) {
            this.b[i] = new TextView(context);
            this.b[i].setTextSize(1, 13.0f);
            this.b[i].setGravity(17);
            this.b[i].setPadding(gl.M(24.0f), 0, gl.M(24.0f), 0);
            if (i == 0) {
                this.b[i].setText(ue6.M0(2131744464, null));
            } else if (i == 1) {
                this.b[i].setAlpha(0.0f);
                this.b[i].setText(ue6.M0(2131744462, null));
                this.b[i].setVisibility(4);
            } else if (i == 2) {
                this.b[i].setText(ue6.M0(2131744470, null));
                this.b[i].setAlpha(0.0f);
                this.b[i].setVisibility(4);
            }
            xtb.X(this.b[i], zsb.B6, null);
            View view = this.b[i];
            if (i == 2) {
                f = 12.0f;
            } else {
                f = -6.0f;
            }
            addView(view, rxe.d(-2, -2.0f, 17, 0.0f, f, 0.0f, 0.0f));
        }
        this.d.f(zsb.w0(null, zsb.z8, false), zsb.p1(0.2f, zsb.w0(null, zsb.B6, false)));
        this.d.j(4.0f);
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
        hashSet.add(Integer.valueOf(zsb.z8));
    }

    public final void b(float f, float f2, boolean z) {
        String M0;
        if (z) {
            M0 = ue6.M0(2131744465, null);
        } else {
            M0 = ue6.M0(2131744471, null);
        }
        this.a.setText(M0);
        if (z) {
            int i = (f > 0.01f ? 1 : (f == 0.01f ? 0 : -1));
            TextView[] textViewArr = this.b;
            if (i < 0) {
                textViewArr[1].setText(ue6.a0(null, null, 2131744461, l71.k0(f)));
            } else {
                textViewArr[1].setText(ue6.a0(null, null, 2131744462, l71.k0(f)));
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
                f2 = gl.M(8.0f);
            }
            textView.setTranslationY(f2);
            invalidate();
        } else if (z) {
            if (textView.getVisibility() != 0) {
                textView.setVisibility(0);
                textView.setAlpha(0.0f);
                textView.setTranslationY(gl.M(8.0f));
            }
            textView.animate().alpha(1.0f).translationY(0.0f).setInterpolator(q53.h).setDuration(340L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final z61 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r2;
                    z61 z61Var = this.b;
                    switch (b) {
                        case 0:
                            z61Var.invalidate();
                            return;
                        default:
                            z61Var.invalidate();
                            return;
                    }
                }
            }).start();
        } else {
            textView.animate().alpha(0.0f).translationY(gl.M(8.0f)).setListener(new eh4(textView)).setInterpolator(q53.h).setDuration(340L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final z61 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r2;
                    z61 z61Var = this.b;
                    switch (b) {
                        case 0:
                            z61Var.invalidate();
                            return;
                        default:
                            z61Var.invalidate();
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
        float e = this.r.e(false, f);
        Float f4 = this.e;
        if (f4 == null) {
            floatValue = 0.0f;
        } else {
            floatValue = f4.floatValue();
        }
        lm lmVar = this.h;
        float e2 = lmVar.e(false, floatValue);
        Float f5 = this.f;
        if (f5 == null) {
            floatValue2 = 0.0f;
        } else {
            floatValue2 = f5.floatValue();
        }
        float e3 = this.n.e(false, floatValue2);
        int i2 = zsb.z8;
        int w0 = zsb.w0(null, i2, false);
        Paint paint = this.s;
        paint.setColor(w0);
        paint.setAlpha((int) (paint.getAlpha() * alpha));
        RectF rectF2 = gl.P;
        RectF rectF3 = this.c;
        float f6 = 1.0f - e;
        rectF2.set(Math.max((Math.max(gl.M(4.0f), rectF3.width() * e3) * f6) + rectF3.left, (Math.max(gl.M(4.0f), rectF3.width() * e2) * f6) + rectF3.left) + gl.M(1.0f), rectF3.top, rectF3.right, rectF3.bottom);
        if (rectF2.left < rectF2.right && rectF2.width() > gl.M(3.0f)) {
            rectF = rectF3;
            a(gl.M(gl.V1(e, 1, 2)), gl.M(2.0f), canvas, paint, rectF2);
        } else {
            rectF = rectF3;
        }
        ae6 ae6Var = this.d;
        ae6Var.e(rectF);
        ae6Var.setAlpha((int) (255.0f * alpha * e));
        ae6Var.draw(canvas);
        int i3 = zsb.h7;
        int f7 = yn2.f(0.75f, zsb.w0(null, i3, false), zsb.w0(null, i2, false));
        Paint paint2 = this.x;
        paint2.setColor(f7);
        paint2.setAlpha((int) (paint2.getAlpha() * alpha));
        rectF2.set((Math.max(gl.M(4.0f), rectF.width() * e2) * f6) + rectF.left + gl.M(1.0f), rectF.top, (Math.max(gl.M(4.0f), rectF.width() * e3) * f6) + rectF.left, rectF.bottom);
        if (rectF2.width() > gl.M(3.0f)) {
            float M = gl.M(1.0f);
            if (e3 > 0.97f) {
                f3 = 2.0f;
            } else {
                f3 = 1.0f;
            }
            float M2 = gl.M(f3);
            i = i3;
            a(M, M2, canvas, paint2, rectF2);
        } else {
            i = i3;
        }
        int w02 = zsb.w0(null, i, false);
        Paint paint3 = this.w;
        paint3.setColor(w02);
        paint3.setAlpha((int) (paint3.getAlpha() * alpha));
        float f8 = rectF.left;
        rectF2.set(f8, rectF.top, (Math.max(gl.M(4.0f), rectF.width() * e2) * f6) + f8, rectF.bottom);
        float M3 = gl.M(2.0f);
        if (e2 > 0.97f) {
            f2 = 2.0f;
        } else {
            f2 = 1.0f;
        }
        a(M3, gl.M(f2), canvas, paint3, rectF2);
        if (e > 0.0f || lmVar.i) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        int min = (int) Math.min(gl.M(174.0f), size * 0.8d);
        measureChildren(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
        int M = gl.M(72.0f);
        int i5 = 0;
        int i6 = 0;
        while (true) {
            TextView[] textViewArr = this.b;
            if (i5 < textViewArr.length) {
                int measuredHeight = textViewArr[i5].getMeasuredHeight();
                if (i5 == 2) {
                    i4 = gl.M(16.0f);
                } else {
                    i4 = 0;
                }
                i6 = Math.max(i6, measuredHeight - i4);
                i5++;
            } else {
                setMeasuredDimension(size, M + i6);
                this.c.set((size - min) / 2.0f, i3 - gl.M(30.0f), (size + min) / 2.0f, i3 - gl.M(26.0f));
                return;
            }
        }
    }

    @Override
    public final void updateColors() {
        try {
            ae6 ae6Var = this.d;
            if (ae6Var != null) {
                ae6Var.f(zsb.w0(null, zsb.z8, false), zsb.p1(0.2f, zsb.w0(null, zsb.B6, false)));
                invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
