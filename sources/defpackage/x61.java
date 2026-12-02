package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
import java.util.HashSet;
public abstract class x61 extends View implements ptb {
    public static final int[] a0;
    public static final int[] b0;
    public static long c0;
    public static Long d0;
    public static Long e0;
    public final Paint E;
    public RectF F;
    private Path G;
    public final Paint H;
    public final Paint I;
    public final LinearGradient J;
    public final LinearGradient K;
    public final Matrix L;
    public final Matrix M;
    public final tn N;
    public final tn O;
    public final tn P;
    public final tn Q;
    public w0b R;
    public boolean S;
    public boolean T;
    public int U;
    public int[] V;
    public float[] W;
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final boolean d;
    public final boolean e;
    public final int[] f;
    public boolean h;
    public final tm n;
    public boolean r;
    public final tm s;
    public final v61[] w;
    public final float[] x;
    public final RectF y;

    static {
        int i = xtb.ck;
        int i2 = xtb.Yj;
        int i3 = xtb.Zj;
        int i4 = xtb.gk;
        int i5 = xtb.dk;
        int i6 = xtb.ak;
        int i7 = xtb.ek;
        int i8 = xtb.hk;
        int i9 = xtb.bk;
        a0 = new int[]{i, i2, i3, i4, i5, i6, i7, i8, i4, i9, i9};
        b0 = new int[]{2131623951, 2131623954, 2131623948, 2131623949, 2131623954, 2131623949, 2131623953, 2131623952, 2131623950, 2131623950, 2131623948};
        c0 = -1L;
    }

    public x61(Context context, int i, int[] iArr, int i2, int[] iArr2) {
        super(context);
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.h = true;
        j63 j63Var = j63.h;
        this.n = new tm(750L, this, j63Var);
        this.r = false;
        this.s = new tm(650L, this, j63Var);
        this.x = new float[2];
        this.y = new RectF();
        Paint paint = new Paint(1);
        this.E = paint;
        this.G = new Path();
        Paint paint2 = new Paint(1);
        this.H = paint2;
        Paint paint3 = new Paint(1);
        this.I = paint3;
        tn tnVar = new tn(false, true, true);
        this.N = tnVar;
        tn tnVar2 = new tn(false, true, true);
        this.O = tnVar2;
        tn tnVar3 = new tn(false, true, true);
        this.P = tnVar3;
        tn tnVar4 = new tn(false, true, true);
        this.Q = tnVar4;
        this.S = true;
        this.U = -1;
        setLayerType(2, null);
        this.f = iArr2;
        this.d = i2;
        this.e = i2 == 0;
        this.w = new v61[i];
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(xtb.w0(null, xtb.i6, false));
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, ol.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.J = linearGradient;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, ol.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.K = linearGradient2;
        this.L = new Matrix();
        this.M = new Matrix();
        paint2.setShader(linearGradient);
        paint3.setShader(linearGradient);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        tnVar.n(0.2f, 450L, j63Var);
        tnVar.B = 0.6f;
        tnVar.u(xtb.w0(null, xtb.G6, false));
        tnVar.x(ol.o());
        tnVar.w(ol.M(32.0f));
        tnVar.b = 17;
        tnVar2.n(0.6f, 450L, j63Var);
        tnVar2.B = 0.6f;
        tnVar2.u(xtb.w0(null, xtb.y6, false));
        tnVar2.w(ol.M(12.0f));
        tnVar2.b = 17;
        tnVar3.n(0.2f, 450L, j63Var);
        tnVar3.B = 0.6f;
        tnVar3.a.setShader(linearGradient2);
        tnVar3.x(ol.o());
        tnVar3.w(ol.M(32.0f));
        tnVar3.b = 17;
        tnVar4.n(0.6f, 450L, j63Var);
        tnVar4.B = 0.6f;
        tnVar4.a.setShader(linearGradient2);
        tnVar4.x(ol.o());
        tnVar4.w(ol.M(12.0f));
        tnVar4.b = 17;
        int i3 = 0;
        while (true) {
            v61[] v61VarArr = this.w;
            if (i3 < v61VarArr.length) {
                v61 v61Var = new v61(this);
                v61VarArr[i3] = v61Var;
                int v = xtb.v(xtb.w0(null, iArr[i3], false), 50331648);
                int v2 = xtb.v(xtb.w0(null, iArr[i3], false), 822083583);
                Typeface typeface = ol.a;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, ol.M(86.0f), new int[]{v2, v}, new float[]{0.3f, 1.0f}, Shader.TileMode.CLAMP);
                v61Var.v = radialGradient;
                Matrix matrix = new Matrix();
                v61Var.w = matrix;
                radialGradient.setLocalMatrix(matrix);
                v61Var.q.setShader(v61Var.v);
                i3++;
            } else {
                return;
            }
        }
    }

    public static void a(Canvas canvas, tn tnVar, float f, float f2, float f3, float f4) {
        if (f4 <= 0.0f) {
            return;
        }
        tnVar.C = (int) (f4 * 255.0f);
        tnVar.setBounds(0, 0, 0, 0);
        canvas.save();
        canvas.translate(f, f2);
        canvas.scale(f3, f3);
        tnVar.draw(canvas);
        canvas.restore();
        tnVar.h();
    }

    public static float f(float f) {
        return (float) ((f / 180.0f) * 3.141592653589793d);
    }

    public int b() {
        return 200;
    }

    public abstract void c(int i, boolean z);

    public int d() {
        return 0;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r65) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x61.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x61.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void e(long r30, boolean r32, defpackage.w61... r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x61.e(long, boolean, w61[]):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T = true;
        int i = 0;
        while (true) {
            v61[] v61VarArr = this.w;
            if (i < v61VarArr.length) {
                v61 v61Var = v61VarArr[i];
                if (v61Var.b == null) {
                    boolean z = this.e;
                    int[] iArr = this.f;
                    if (z) {
                        v61Var.b = dmb.d(iArr[i], ol.M(16.0f), ol.M(16.0f), -1);
                    } else {
                        v61Var.b = BitmapFactory.decodeResource(getContext().getResources(), iArr[i]);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        requestLayout();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        this.T = false;
        while (true) {
            v61[] v61VarArr = this.w;
            if (i < v61VarArr.length) {
                Bitmap bitmap = v61VarArr[i].b;
                if (bitmap != null) {
                    bitmap.recycle();
                    v61VarArr[i].b = null;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = ol.M(b());
        int M2 = ol.M(172.0f);
        RectF rectF = this.a;
        rectF.set((size - M2) / 2.0f, (M - M2) / 2.0f, (size + M2) / 2.0f, (M2 + M) / 2.0f);
        Matrix matrix = this.L;
        matrix.reset();
        matrix.setTranslate(rectF.left, 0.0f);
        this.J.setLocalMatrix(matrix);
        Matrix matrix2 = this.M;
        matrix2.reset();
        matrix2.setTranslate(rectF.left, -rectF.centerY());
        this.K.setLocalMatrix(matrix2);
        w0b w0bVar = this.R;
        if (w0bVar != null) {
            w0bVar.a.set(0.0f, 0.0f, ol.M(140.0f), ol.M(140.0f));
            this.R.a.offset((getMeasuredWidth() - this.R.a.width()) / 2.0f, (getMeasuredHeight() - this.R.a.height()) / 2.0f);
            this.R.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            this.R.f();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
    }

    public void setInterceptTouch(boolean z) {
        this.S = z;
    }

    public void setSelected(int i) {
        boolean z;
        if (i == this.U) {
            return;
        }
        int i2 = 0;
        while (true) {
            v61[] v61VarArr = this.w;
            if (i2 < v61VarArr.length) {
                if (i == i2 && v61VarArr[i2].d <= 0.0f) {
                    i = -1;
                }
                v61 v61Var = v61VarArr[i2];
                if (i == i2) {
                    z = true;
                } else {
                    z = false;
                }
                v61Var.n = z;
                i2++;
            } else {
                this.U = i;
                invalidate();
                return;
            }
        }
    }

    @Override
    public final void updateColors() {
        try {
            this.E.setColor(xtb.w0(null, xtb.i6, false));
            try {
                tn tnVar = this.N;
                if (tnVar != null) {
                    tnVar.u(xtb.w0(null, xtb.G6, false));
                }
                tn tnVar2 = this.O;
                if (tnVar2 != null) {
                    tnVar2.u(xtb.w0(null, xtb.y6, false));
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
            invalidate();
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
