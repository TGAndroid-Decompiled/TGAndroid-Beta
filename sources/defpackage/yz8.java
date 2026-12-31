package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.Utilities;
public class yz8 extends View {
    public final a61 H;
    public int I;
    public boolean J;
    public float K;
    public int L;
    public boolean M;
    public RadialGradient N;
    public float O;
    public final Paint P;
    public final Matrix Q;
    public cn0 R;
    public float S;
    public float T;
    public final PorterDuffColorFilter a;
    public final PorterDuffColorFilter b;
    public ore c;
    public ore d;
    public yz8 e;
    public yz8 f;
    public final Paint h;
    public final Paint n;
    private final Path r;
    public final Drawable s;
    public final RectF w;
    public final Paint x;
    private final Path y;

    public yz8(Context context) {
        super(context);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.a = new PorterDuffColorFilter(-1, mode);
        this.b = new PorterDuffColorFilter(-16777216, mode);
        this.h = new Paint();
        Paint paint = new Paint();
        this.n = paint;
        Path path = new Path();
        this.r = path;
        this.w = new RectF();
        this.x = new Paint(1);
        this.y = new Path();
        this.H = new a61(this);
        this.I = -1;
        this.P = new Paint(1);
        this.Q = new Matrix();
        this.s = c50.e(context, 2131231079);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        path.moveTo(0.0f, -pm.O(3.33f));
        path.lineTo(pm.O(3.16f), 0.0f);
        path.lineTo(0.0f, pm.O(3.33f));
        setColor(null);
        e("Author", " - Title");
    }

    public final void a() {
        boolean z;
        int i;
        PorterDuffColorFilter porterDuffColorFilter;
        if (this.K < 0.8f && pm.B(this.L) > 0.72f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = -16777216;
        } else {
            i = -1;
        }
        this.I = i;
        if (z) {
            porterDuffColorFilter = this.b;
        } else {
            porterDuffColorFilter = this.a;
        }
        this.s.setColorFilter(porterDuffColorFilter);
        this.h.setColor(this.I);
        this.n.setColor(ave.q1(0.85f, this.I));
        invalidate();
    }

    public void b(Canvas canvas, float f) {
        float height = getHeight() / 2.0f;
        int M = pm.M(13.0f);
        int i = (int) height;
        int i2 = M / 2;
        int i3 = i - i2;
        int i4 = i + i2;
        Drawable drawable = this.s;
        drawable.setBounds(0, i3, M, i4);
        drawable.draw(canvas);
        canvas.translate(pm.M(16.6f), 0.0f);
        this.c.c(0.0f, height, f, this.I, canvas);
        canvas.translate(this.c.j(), 0.0f);
        this.d.c(0.0f, height, f * 0.85f, this.I, canvas);
        canvas.translate(this.d.j(), 0.0f);
        float O = pm.O(1.16f);
        Paint paint = this.n;
        paint.setStrokeWidth(O);
        canvas.translate(pm.O(4.8f), height);
        canvas.drawPath(this.r, paint);
    }

    public float c(float f) {
        float max = Math.max(0.0f, ((f - pm.M(16.0f)) - pm.M(16.6f)) - pm.M(8.0f));
        ore oreVar = this.c;
        oreVar.p = max / 2.0f;
        this.d.p = Math.max(0.0f, max - oreVar.j());
        float j = this.c.j();
        return this.d.j() + j + pm.M(16.6f) + pm.M(8.0f);
    }

    public final void d(int i, boolean z) {
        yz8 yz8Var = this.e;
        if (yz8Var != null) {
            yz8Var.d(i, z);
        }
        if (this.L == i && this.M == z) {
            return;
        }
        this.L = i;
        this.M = z;
        this.N = null;
        this.x.setColor(i);
        a();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (Utilities.l(this.T / pm.M(21.0f)) <= 0.0f) {
            return false;
        }
        int action = motionEvent.getAction();
        RectF rectF = this.w;
        a61 a61Var = this.H;
        if (action == 0) {
            a61Var.c(rectF.contains(motionEvent.getX(), motionEvent.getY()));
        } else if (motionEvent.getAction() == 2 && a61Var.i) {
            if (!rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                a61Var.c(false);
            }
        } else if (motionEvent.getAction() == 3) {
            a61Var.c(false);
        } else if (motionEvent.getAction() == 1) {
            if (a61Var.i) {
                performClick();
            }
            a61Var.c(false);
        }
        return a61Var.i;
    }

    public final void e(String str, String str2) {
        this.c = new ore(str, 11.0f, pm.o());
        this.d = new ore(str2, 11.0f, null);
        setContentDescription(rf6.M0(2131754794, null) + " " + ((Object) str) + " — " + ((Object) str2));
    }

    public final void f(float f, float f2) {
        yz8 yz8Var = this.e;
        if (yz8Var != null) {
            yz8Var.f(f, f2);
        }
        this.T = f2;
        setTranslationY(f - pm.M(12.0f));
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float c;
        float width;
        float f;
        if (this.c != null && this.d != null) {
            float l = Utilities.l(this.T / pm.M(21.0f));
            float a = this.H.a(0.02f);
            if (l <= 0.0f) {
                cn0 cn0Var = this.R;
                if (cn0Var != null) {
                    cn0Var.setAlpha(0);
                    return;
                }
                return;
            }
            int width2 = getWidth() - (pm.M(12.0f) << 1);
            yz8 yz8Var = this.e;
            if (yz8Var == null) {
                yz8Var = this.f;
            }
            if (yz8Var != null && yz8Var.getVisibility() == 0) {
                yz8 yz8Var2 = this.f;
                if (yz8Var2 == null) {
                    yz8Var2 = this;
                }
                yz8 yz8Var3 = this.e;
                if (yz8Var3 == null) {
                    yz8Var3 = this;
                }
                float f2 = width2;
                c = yz8Var3.c(f2 / 2.0f) + pm.M(16.0f);
                float c2 = yz8Var2.c(Math.max(0.0f, (f2 - c) - pm.M(6.0f))) + pm.M(16.0f);
                width = (((getWidth() - c2) - pm.M(6.0f)) - c) / 2.0f;
                if (this.f != null) {
                    width += c2 + pm.M(6.0f);
                } else {
                    c = c2;
                }
            } else {
                c = c(width2) + pm.M(16.0f);
                width = (getWidth() - c) / 2.0f;
            }
            RectF rectF = this.w;
            rectF.set(width, pm.M(10.0f), c + width, (pm.M(17.0f) * l) + pm.M(10.0f));
            canvas.save();
            canvas.scale(a, a, rectF.centerX(), getHeight() / 2.0f);
            if (this.R != null) {
                float height = rectF.height() / 2.0f;
                if (this.S != height) {
                    this.S = height;
                    this.R.s(height);
                }
                this.R.setBounds((int) rectF.left, (int) rectF.top, (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
                this.R.setAlpha((int) (255.0f * l));
                this.R.draw(canvas);
            } else {
                if (this.M) {
                    f = 0.1f;
                } else {
                    f = 1.0f;
                }
                Paint paint = this.x;
                paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                int alpha = paint.getAlpha();
                paint.setAlpha((int) (alpha * l * f));
                canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                paint.setAlpha(alpha);
                if (this.M && this.L != 0) {
                    RadialGradient radialGradient = this.N;
                    Paint paint2 = this.P;
                    if (radialGradient == null || this.O != rectF.width()) {
                        this.O = rectF.width();
                        RadialGradient radialGradient2 = new RadialGradient(rectF.width() / 2.0f, pm.M(17.0f) / 2.0f, rectF.width() * 0.65f, ave.q1(0.8f, this.L), this.L, Shader.TileMode.CLAMP);
                        this.N = radialGradient2;
                        paint2.setShader(radialGradient2);
                    }
                    float f3 = rectF.left;
                    float f4 = rectF.top;
                    Matrix matrix = this.Q;
                    matrix.setTranslate(f3, f4);
                    this.N.setLocalMatrix(matrix);
                    paint2.setAlpha((int) (255.0f * l));
                    canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint2);
                }
            }
            this.y.rewind();
            this.y.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.y);
            canvas.translate(rectF.left + pm.M(8.0f), 0.0f);
            b(canvas, l);
            canvas.restore();
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(37.0f), 1073741824));
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
        yz8 yz8Var = this.e;
        if (yz8Var != null) {
            yz8Var.setAlpha(f);
        }
    }

    public void setColor(wf7 wf7Var) {
        boolean z;
        if (wf7Var != null) {
            z = true;
        } else {
            z = false;
        }
        this.J = z;
        yz8 yz8Var = this.e;
        if (yz8Var != null) {
            yz8Var.setColor(wf7Var);
        }
        invalidate();
    }

    public void setGlassFactory(en0 en0Var) {
        cn0 cn0Var;
        yz8 yz8Var = this.e;
        if (yz8Var != null) {
            yz8Var.setGlassFactory(en0Var);
        }
        if (en0Var != null) {
            cn0Var = en0Var.c(this, rx8.p, false);
        } else {
            cn0Var = null;
        }
        this.R = cn0Var;
        this.S = 0.0f;
        invalidate();
    }

    public void setMusicDocument(org.telegram.tgnet.TLRPC.Document r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz8.setMusicDocument(org.telegram.tgnet.TLRPC$Document):void");
    }

    public void setParentExpanded(float f) {
        yz8 yz8Var = this.e;
        if (yz8Var != null) {
            yz8Var.setParentExpanded(f);
        }
        if (this.K != f) {
            this.K = f;
            a();
            invalidate();
        }
    }

    public void setTrailingView(yz8 yz8Var) {
        this.e = yz8Var;
        yz8Var.f = this;
        invalidate();
        yz8Var.invalidate();
    }
}
