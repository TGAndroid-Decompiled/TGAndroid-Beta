package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.ViewConfiguration;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.a;
public abstract class xf9 {
    public ValueAnimator A;
    public AnimatorSet B;
    public float C;
    public float D;
    public boolean E;
    public boolean F;
    public boolean G;
    public cm3 H;
    public so0 I;
    public float J;
    public float K;
    public float L;
    public float M;
    public final CharSequence N;
    public StaticLayout O;
    public float P;
    public float Q;
    public float R;
    public final CharSequence S;
    public StaticLayout T;
    public float U;
    public float V;
    public float W;
    public boolean X;
    public boolean Y;
    public final float Z;
    public int a;
    public final vf9 a0;
    public final vf9 b0;
    public int c0;
    public final kk7 d0;
    public boolean e0;
    public final TextPaint k;
    public final wf9 l;
    public final Drawable m;
    private final Path n;
    public float o;
    public float p;
    public boolean q;
    public boolean r;
    public ValueAnimator s;
    public ValueAnimator t;
    public ValueAnimator u;
    public float v;
    public float w;
    public float x;
    public boolean y;
    public ValueAnimator z;
    public final int b = l8c.L9;
    public final int c = l8c.M9;
    public final int d = l8c.H7;
    public final boolean e = true;
    public final Paint f = new Paint(1);
    public final Paint g = new Paint(1);
    public final Paint h = new Paint(1);
    public final Paint i = new Paint();
    public final RectF j = new RectF();

    public xf9(CharSequence charSequence, CharSequence charSequence2) {
        TextPaint textPaint = new TextPaint(1);
        this.k = textPaint;
        this.l = new wf9();
        this.n = new Path();
        this.o = 1.0f;
        this.p = 1.0f;
        this.v = 1.0f;
        this.w = 1.0f;
        this.P = 1.0f;
        this.U = 1.0f;
        this.a0 = new vf9(this, (byte) 1);
        this.b0 = new vf9(this, (byte) 2);
        this.d0 = new kk7(this, (byte) 11);
        this.e0 = false;
        textPaint.setTypeface(cn.o());
        textPaint.setTextSize(cn.M(16.0f));
        this.Z = ViewConfiguration.get(a.b).getScaledTouchSlop();
        this.N = charSequence;
        this.S = charSequence2;
        try {
            this.m = a.b.getResources().getDrawable(2131232159).mutate();
        } catch (Exception unused) {
        }
    }

    public final void a(boolean z) {
        if (this.G != z) {
            this.G = z;
            if (z) {
                ValueAnimator valueAnimator = this.t;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.t = null;
                }
                this.v = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.t = ofFloat;
                ofFloat.addUpdateListener(new vf9(this, (byte) 6));
                this.t.setInterpolator(cn.G);
                this.t.setDuration(230L);
                this.t.start();
                return;
            }
            ValueAnimator valueAnimator2 = this.u;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.u = null;
            }
            this.w = 0.0f;
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.u = ofFloat2;
            ofFloat2.addUpdateListener(new vf9(this, (byte) 7));
            this.u.setInterpolator(cn.G);
            this.u.setDuration(230L);
            this.u.start();
        }
    }

    public final void b() {
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.z;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        cm3 cm3Var = this.H;
        if (cm3Var != null) {
            cm3Var.removeCallbacks(this.d0);
        }
        ValueAnimator valueAnimator3 = this.t;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        this.o = 1.0f;
        this.p = 1.0f;
        this.q = false;
        this.r = false;
        this.y = false;
        this.e0 = false;
        this.x = 0.0f;
        this.Y = true;
        e(1.0f);
        this.G = false;
        this.v = 0.0f;
    }

    public final void c(Canvas canvas, boolean z) {
        cm3 cm3Var;
        float f;
        float f2;
        int i;
        ?? r27;
        boolean z2;
        float f3;
        int i2;
        boolean z3;
        int i3;
        float f4;
        int i4;
        float f5;
        int i5;
        float f6;
        int i6;
        int i7;
        int v0;
        int i8;
        int i9;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        if (this.X && !this.Y && (cm3Var = this.H) != null && this.I != null) {
            boolean z4 = cm3Var instanceof nkc;
            if (z4) {
                f = 15.0f;
            } else {
                f = 28.0f;
            }
            int M = cn.M(f);
            int M2 = cn.M(8.0f);
            int M3 = cn.M(9.0f);
            int M4 = cn.M(18.0f);
            int d = (int) d();
            int height = (int) (this.H.getHeight() * this.J);
            boolean z5 = this.F;
            float f12 = this.D;
            if (z5) {
                f2 = (f12 * 0.07f) - 0.05f;
            } else {
                f2 = f12 * 0.02f;
            }
            int width = (this.H.getWidth() - (M << 2)) - cn.M(16.0f);
            if (width != this.c0) {
                int i10 = cn.q.x;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                r27 = 0;
                CharSequence charSequence = this.N;
                TextPaint textPaint = this.k;
                this.O = new StaticLayout(charSequence, textPaint, i10, alignment, 1.0f, 0.0f, false);
                float f13 = 0.0f;
                for (int i11 = 0; i11 < this.O.getLineCount(); i11++) {
                    f13 = Math.max(f13, this.O.getLineWidth(i11));
                }
                float f14 = width;
                this.P = Math.min(1.0f, f14 / f13);
                int ceil = (int) Math.ceil(f13);
                if (this.P < 0.8f) {
                    this.P = 0.8f;
                    ceil = ws5.a(this.N, textPaint);
                }
                int i12 = ceil;
                this.O = new StaticLayout(this.N, textPaint, i12, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                this.Q = i12;
                this.R = 0.0f;
                for (int i13 = 0; i13 < this.O.getLineCount(); i13++) {
                    this.Q = Math.min(this.Q, this.O.getLineLeft(i13));
                    this.R = Math.max(this.R, this.O.getLineWidth(i13));
                }
                this.T = new StaticLayout(this.S, textPaint, cn.q.x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                float f15 = 0.0f;
                for (int i14 = 0; i14 < this.T.getLineCount(); i14++) {
                    f15 = Math.max(f15, this.T.getLineWidth(i14));
                }
                this.U = Math.min(1.0f, f14 / f15);
                i = M4;
                int ceil2 = (int) Math.ceil(f15);
                if (this.U < 0.8f) {
                    this.U = 0.8f;
                    ceil2 = ws5.a(this.S, textPaint);
                }
                int i15 = ceil2;
                this.T = new StaticLayout(this.S, textPaint, i15, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                this.V = i15;
                this.W = 0.0f;
                for (int i16 = 0; i16 < this.T.getLineCount(); i16++) {
                    this.V = Math.min(this.V, this.T.getLineLeft(i16));
                    this.W = Math.max(this.W, this.T.getLineWidth(i16));
                }
                this.c0 = width;
            } else {
                i = M4;
                r27 = 0;
            }
            if (this.J > 0.85f) {
                z2 = true;
            } else {
                z2 = r27;
            }
            if (this.q != z2) {
                this.q = z2;
                int i17 = (this.x > 0.0f ? 1 : (this.x == 0.0f ? 0 : -1));
                ValueAnimator valueAnimator = this.s;
                if (i17 == 0) {
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (z2) {
                        f11 = 0.0f;
                    } else {
                        f11 = 1.0f;
                    }
                    this.o = f11;
                } else {
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float f16 = this.o;
                    if (z2) {
                        f10 = 0.0f;
                    } else {
                        f10 = 1.0f;
                    }
                    float[] fArr = new float[2];
                    fArr[r27] = f16;
                    fArr[1] = f10;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    this.s = ofFloat;
                    ofFloat.addUpdateListener(this.a0);
                    this.s.setInterpolator(new LinearInterpolator());
                    this.s.setDuration(170L);
                    this.s.start();
                }
            }
            if (z2 != this.r) {
                this.r = z2;
                ValueAnimator valueAnimator2 = this.A;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                float f17 = this.p;
                if (this.r) {
                    f9 = 0.0f;
                } else {
                    f9 = 1.0f;
                }
                float[] fArr2 = new float[2];
                fArr2[r27] = f17;
                fArr2[1] = f9;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(fArr2);
                this.A = ofFloat2;
                ofFloat2.addUpdateListener(new vf9(this, r27));
                this.A.setInterpolator(m93.j);
                this.A.setDuration(250L);
                this.A.start();
            }
            float f18 = this.C * 2.0f;
            if (f18 > 1.0f) {
                f18 = 1.0f;
            }
            float f19 = this.L;
            float f20 = this.K;
            if (z) {
                f20 += d;
            }
            int i18 = M + M3;
            int measuredHeight = (this.H.getMeasuredHeight() - M2) - M3;
            if (z) {
                measuredHeight += d;
            }
            int i19 = i + (M2 << 1);
            float f21 = f18;
            if (height > i19) {
                f3 = 1.0f;
            } else {
                f3 = height / i19;
            }
            canvas.save();
            float f22 = f3;
            if (z) {
                i2 = d;
                z3 = z4;
                canvas.clipRect(0, 0, this.I.getMeasuredWidth(), i2 + 1);
            } else {
                i2 = d;
                z3 = z4;
            }
            int i20 = (this.C > 0.0f ? 1 : (this.C == 0.0f ? 0 : -1));
            RectF rectF = this.j;
            Paint paint = this.i;
            if (i20 == 0) {
                if (this.v != 1.0f && this.w != 1.0f) {
                    canvas.drawPaint(paint);
                }
                i3 = i;
                i4 = M3;
                f4 = f2;
            } else {
                float f23 = this.M;
                i3 = i;
                f4 = f2;
                i4 = M3;
                float z6 = rl4.z(1.0f, this.C, this.H.getWidth() - this.M, (f23 * f2) + f23);
                if (this.v != 1.0f && this.w != 1.0f) {
                    canvas.drawCircle(f19, f20, z6, paint);
                }
                this.n.reset();
                rectF.set(f19 - z6, f20 - z6, f19 + z6, z6 + f20);
                this.n.addOval(rectF, Path.Direction.CW);
                canvas.clipPath(this.n);
            }
            boolean z7 = this.G;
            Paint paint2 = this.h;
            if (z7) {
                if (this.w > this.v) {
                    canvas.save();
                    float f24 = i18;
                    float f25 = this.C;
                    f5 = f20;
                    float f26 = measuredHeight;
                    canvas.translate((f19 - f24) * f25, f25 * (f5 - f26));
                    canvas.drawCircle(f24, f26, this.H.getWidth() * this.w, paint);
                    canvas.restore();
                } else {
                    f5 = f20;
                }
                if (this.v > 0.0f) {
                    canvas.save();
                    float f27 = i18;
                    float f28 = this.C;
                    float f29 = measuredHeight;
                    canvas.translate((f19 - f27) * f28, (f5 - f29) * f28);
                    canvas.drawCircle(f27, f29, this.H.getWidth() * this.v, paint2);
                    canvas.restore();
                }
            } else {
                f5 = f20;
                if (this.v > this.w) {
                    canvas.save();
                    float f30 = i18;
                    float f31 = this.C;
                    float f32 = measuredHeight;
                    canvas.translate((f19 - f30) * f31, f31 * (f5 - f32));
                    canvas.drawCircle(f30, f32, this.H.getWidth() * this.v, paint2);
                    canvas.restore();
                }
                if (this.w > 0.0f) {
                    canvas.save();
                    float f33 = i18;
                    float f34 = this.C;
                    float f35 = measuredHeight;
                    canvas.translate((f19 - f33) * f34, f34 * (f5 - f35));
                    canvas.drawCircle(f33, f35, this.H.getWidth() * this.w, paint);
                    canvas.restore();
                }
            }
            if (height > i19) {
                Paint paint3 = this.f;
                paint3.setAlpha((int) ((1.0f - f21) * 0.4f * f22 * 255.0f));
                float f36 = M;
                if (z) {
                    rectF.set(f36, M2, M + i3, M2 + i2 + i4);
                } else {
                    rectF.set(f36, ((this.H.getHeight() - height) + M2) - i2, M + i3, this.H.getHeight() - M2);
                }
                i5 = i4;
                float f37 = i5;
                canvas.drawRoundRect(rectF, f37, f37, paint3);
            } else {
                i5 = i4;
            }
            if (z) {
                canvas.restore();
                return;
            }
            if (z3) {
                measuredHeight = (int) (measuredHeight - ((this.H.getMeasuredHeight() - cn.M(41.0f)) * this.C));
            }
            float f38 = this.C;
            if (f38 != 0.0f && !z3) {
                i6 = M;
                f6 = 255.0f;
                i7 = 0;
            } else {
                Paint paint4 = this.g;
                paint4.setAlpha((int) ((1.0f - f38) * f22 * 255.0f));
                float f39 = i18;
                float f40 = measuredHeight;
                canvas.drawCircle(f39, f40, i5, paint4);
                wf9 wf9Var = this.l;
                wf9Var.getClass();
                int M5 = cn.M(18.0f);
                int M6 = cn.M(18.0f) >> 1;
                f6 = 255.0f;
                int i21 = M5 >> 1;
                i6 = M;
                wf9Var.setBounds(i18 - M6, measuredHeight - i21, i18 + M6, measuredHeight + i21);
                float f41 = 1.0f - this.p;
                if (f41 < 0.0f) {
                    f41 = 0.0f;
                }
                float f42 = 1.0f - f41;
                canvas.save();
                canvas.rotate(180.0f * f42, f39, f40);
                canvas.translate(0.0f, (cn.O(1.0f) * 1.0f) - f42);
                if (this.G) {
                    v0 = paint2.getColor();
                    i7 = 0;
                } else {
                    i7 = 0;
                    v0 = l8c.v0(null, this.b, false);
                }
                wf9Var.b.setColor(v0);
                wf9Var.draw(canvas);
                canvas.restore();
            }
            if (this.J > 0.0f && !this.y) {
                if (Math.abs(this.a) < this.Z * 0.5f) {
                    if (!this.e0) {
                        this.x = 1.0f;
                        this.y = true;
                    }
                } else {
                    this.e0 = true;
                    cm3 cm3Var2 = this.H;
                    kk7 kk7Var = this.d0;
                    cm3Var2.removeCallbacks(kk7Var);
                    this.H.postDelayed(kk7Var, 200L);
                }
            }
            float height2 = (this.H.getHeight() - (i19 / 2.0f)) + cn.M(6.0f);
            int width2 = this.H.getWidth();
            if (z3) {
                i8 = i6 << 1;
            } else {
                i8 = i7;
            }
            float f43 = (width2 + i8) / 2.0f;
            if (this.O != null) {
                float f44 = this.o;
                if (f44 > 0.0f && f44 < 1.0f) {
                    canvas.save();
                    float f45 = (this.o * 0.2f) + 0.8f;
                    canvas.scale(f45, f45, f43, rl4.z(1.0f, this.o, cn.M(16.0f), height2));
                }
                i9 = i18;
                f7 = f22;
                f8 = f5;
                canvas.saveLayerAlpha(0.0f, 0.0f, this.H.getMeasuredWidth(), this.H.getMeasuredHeight(), (int) (this.o * f6 * f22 * this.x), 31);
                canvas.translate((f43 - this.Q) - (this.R / 2.0f), rl4.z(1.0f, this.o, cn.M(8.0f), height2) - this.O.getHeight());
                float f46 = this.P;
                canvas.scale(f46, f46, (this.R / 2.0f) + this.Q, this.O.getHeight());
                this.O.draw(canvas);
                canvas.restore();
                float f47 = this.o;
                if (f47 > 0.0f && f47 < 1.0f) {
                    canvas.restore();
                }
            } else {
                i9 = i18;
                f7 = f22;
                f8 = f5;
            }
            if (this.T != null) {
                float f48 = this.o;
                if (f48 > 0.0f && f48 < 1.0f) {
                    canvas.save();
                    float z8 = rl4.z(1.0f, this.o, 0.1f, 0.9f);
                    canvas.scale(z8, z8, f43, height2 - (cn.M(8.0f) * this.o));
                }
                canvas.saveLayerAlpha(0.0f, 0.0f, this.H.getMeasuredWidth(), this.H.getMeasuredHeight(), (int) (rl4.h(1.0f, this.o, f6, f7) * this.x), 31);
                canvas.translate((f43 - this.V) - (this.W / 2.0f), ((cn.M(8.0f) * this.o) + height2) - this.T.getHeight());
                float f49 = this.U;
                canvas.scale(f49, f49, (this.W / 2.0f) + this.V, this.T.getHeight());
                this.T.draw(canvas);
                canvas.restore();
                float f50 = this.o;
                if (f50 > 0.0f && f50 < 1.0f) {
                    canvas.restore();
                }
            }
            canvas.restore();
            if (!z3 && this.e && this.C > 0.0f) {
                canvas.save();
                float f51 = l8c.s1.b;
                float M7 = cn.M(24.0f) / f51;
                float f52 = this.C;
                float i22 = ax2.i(1.0f - M7, f52, M7, f4);
                float f53 = 1.0f - f52;
                canvas.translate((i9 - f19) * f53, (((this.H.getHeight() - M2) - i5) - f8) * f53);
                canvas.scale(i22, i22, f19, f8);
                l8c.s1.P(true, 0.0f);
                if (!l8c.A1) {
                    vj9 vj9Var = l8c.s1;
                    vj9Var.d0 = true;
                    int i23 = this.d;
                    vj9Var.M(l8c.v0(null, i23, true), "Arrow1");
                    l8c.s1.M(l8c.v0(null, i23, true), "Arrow2");
                    l8c.s1.j();
                    l8c.A1 = true;
                }
                float f54 = f51 / 2.0f;
                l8c.s1.setBounds((int) (f19 - f54), (int) (f8 - f54), (int) (f19 + f54), (int) (f54 + f8));
                l8c.s1.draw(canvas);
                canvas.restore();
            }
        }
    }

    public abstract float d();

    public final void e(float f) {
        this.C = f;
        int f2 = or2.f(1.0f - this.C, l8c.v0(null, this.d, true), l8c.v0(null, this.c, true));
        this.h.setColor(f2);
        if (this.e && this.X && !this.Y) {
            vj9 vj9Var = l8c.s1;
            vj9Var.d0 = true;
            vj9Var.M(f2, "Arrow1");
            l8c.s1.M(f2, "Arrow2");
            l8c.s1.j();
            l8c.A1 = true;
        }
    }

    public final void f(float f) {
        if (this.J != f) {
            this.J = f;
            cm3 cm3Var = this.H;
            if (cm3Var != null) {
                cm3Var.invalidate();
            }
        }
    }

    public final void g() {
        AnimatorSet animatorSet = this.B;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.B.cancel();
        }
        e(0.0f);
        this.Y = false;
        this.E = false;
    }

    public final void h() {
        int v0 = l8c.v0(null, this.b, false);
        this.k.setColor(-1);
        this.g.setColor(-1);
        this.f.setColor(or2.p(-1, 100));
        this.i.setColor(v0);
        this.l.b.setColor(v0);
        this.h.setColor(l8c.v0(null, this.d, false));
    }
}
