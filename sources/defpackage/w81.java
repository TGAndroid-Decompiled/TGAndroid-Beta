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
public abstract class w81 extends View implements hrd {
    public static final int[] d0;
    public static final int[] e0;
    public static long f0;
    public static Long g0;
    public static Long h0;
    public final Paint H;
    public RectF I;
    private Path J;
    public final Paint K;
    public final Paint L;
    public final LinearGradient M;
    public final LinearGradient N;
    public final Matrix O;
    public final Matrix P;
    public final hp Q;
    public final hp R;
    public final hp S;
    public final hp T;
    public meb U;
    public boolean V;
    public boolean W;
    public final RectF a;
    public int a0;
    public final RectF b;
    public int[] b0;
    public final RectF c;
    public float[] c0;
    public final boolean d;
    public final boolean e;
    public final int[] f;
    public boolean h;
    public final go n;
    public boolean r;
    public final go s;
    public final u81[] w;
    public final float[] x;
    public final RectF y;

    static {
        int i = ord.Uj;
        int i2 = ord.Qj;
        int i3 = ord.Rj;
        int i4 = ord.Yj;
        int i5 = ord.Vj;
        int i6 = ord.Sj;
        int i7 = ord.Wj;
        int i8 = ord.Zj;
        int i9 = ord.Tj;
        d0 = new int[]{i, i2, i3, i4, i5, i6, i7, i8, i4, i9, i9};
        e0 = new int[]{2131623951, 2131623954, 2131623948, 2131623949, 2131623954, 2131623949, 2131623953, 2131623952, 2131623950, 2131623950, 2131623948};
        f0 = -1L;
    }

    public w81(Context context, int i, int[] iArr, int i2, int[] iArr2) {
        super(context);
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.h = true;
        d93 d93Var = d93.h;
        this.n = new go(750L, this, d93Var);
        this.r = false;
        this.s = new go(650L, this, d93Var);
        this.x = new float[2];
        this.y = new RectF();
        Paint paint = new Paint(1);
        this.H = paint;
        this.J = new Path();
        Paint paint2 = new Paint(1);
        this.K = paint2;
        Paint paint3 = new Paint(1);
        this.L = paint3;
        hp hpVar = new hp(false, true, true);
        this.Q = hpVar;
        hp hpVar2 = new hp(false, true, true);
        this.R = hpVar2;
        hp hpVar3 = new hp(false, true, true);
        this.S = hpVar3;
        hp hpVar4 = new hp(false, true, true);
        this.T = hpVar4;
        this.V = true;
        this.a0 = -1;
        setLayerType(2, null);
        this.f = iArr2;
        this.d = i2;
        this.e = i2 == 0;
        this.w = new u81[i];
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(ord.v0(null, ord.c6, false));
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.M = linearGradient;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.N = linearGradient2;
        this.O = new Matrix();
        this.P = new Matrix();
        paint2.setShader(linearGradient);
        paint3.setShader(linearGradient);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        hpVar.n(0.2f, 450L, d93Var);
        hpVar.B = 0.6f;
        hpVar.u(ord.v0(null, ord.A6, false));
        hpVar.x(an.o());
        hpVar.w(an.M(32.0f));
        hpVar.b = 17;
        hpVar2.n(0.6f, 450L, d93Var);
        hpVar2.B = 0.6f;
        hpVar2.u(ord.v0(null, ord.s6, false));
        hpVar2.w(an.M(12.0f));
        hpVar2.b = 17;
        hpVar3.n(0.2f, 450L, d93Var);
        hpVar3.B = 0.6f;
        hpVar3.a.setShader(linearGradient2);
        hpVar3.x(an.o());
        hpVar3.w(an.M(32.0f));
        hpVar3.b = 17;
        hpVar4.n(0.6f, 450L, d93Var);
        hpVar4.B = 0.6f;
        hpVar4.a.setShader(linearGradient2);
        hpVar4.x(an.o());
        hpVar4.w(an.M(12.0f));
        hpVar4.b = 17;
        int i3 = 0;
        while (true) {
            u81[] u81VarArr = this.w;
            if (i3 < u81VarArr.length) {
                u81 u81Var = new u81(this);
                u81VarArr[i3] = u81Var;
                int s = ord.s(ord.v0(null, iArr[i3], false), 50331648);
                int s2 = ord.s(ord.v0(null, iArr[i3], false), 822083583);
                Typeface typeface = an.a;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, an.M(86.0f), new int[]{s2, s}, new float[]{0.3f, 1.0f}, Shader.TileMode.CLAMP);
                u81Var.v = radialGradient;
                Matrix matrix = new Matrix();
                u81Var.w = matrix;
                radialGradient.setLocalMatrix(matrix);
                u81Var.q.setShader(u81Var.v);
                i3++;
            } else {
                return;
            }
        }
    }

    public static void a(Canvas canvas, hp hpVar, float f, float f2, float f3, float f4) {
        if (f4 <= 0.0f) {
            return;
        }
        hpVar.C = (int) (f4 * 255.0f);
        hpVar.setBounds(0, 0, 0, 0);
        canvas.save();
        canvas.translate(f, f2);
        canvas.scale(f3, f3);
        hpVar.draw(canvas);
        canvas.restore();
        hpVar.h();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w81.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w81.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void e(long r30, boolean r32, defpackage.v81... r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w81.e(long, boolean, v81[]):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W = true;
        int i = 0;
        while (true) {
            u81[] u81VarArr = this.w;
            if (i < u81VarArr.length) {
                u81 u81Var = u81VarArr[i];
                if (u81Var.b == null) {
                    boolean z = this.e;
                    int[] iArr = this.f;
                    if (z) {
                        u81Var.b = k0c.d(iArr[i], an.M(16.0f), an.M(16.0f), -1);
                    } else {
                        u81Var.b = BitmapFactory.decodeResource(getContext().getResources(), iArr[i]);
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
        this.W = false;
        while (true) {
            u81[] u81VarArr = this.w;
            if (i < u81VarArr.length) {
                Bitmap bitmap = u81VarArr[i].b;
                if (bitmap != null) {
                    bitmap.recycle();
                    u81VarArr[i].b = null;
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
        int M = an.M(b());
        int M2 = an.M(172.0f);
        RectF rectF = this.a;
        rectF.set((size - M2) / 2.0f, (M - M2) / 2.0f, (size + M2) / 2.0f, (M2 + M) / 2.0f);
        Matrix matrix = this.O;
        matrix.reset();
        matrix.setTranslate(rectF.left, 0.0f);
        this.M.setLocalMatrix(matrix);
        Matrix matrix2 = this.P;
        matrix2.reset();
        matrix2.setTranslate(rectF.left, -rectF.centerY());
        this.N.setLocalMatrix(matrix2);
        meb mebVar = this.U;
        if (mebVar != null) {
            mebVar.a.set(0.0f, 0.0f, an.M(140.0f), an.M(140.0f));
            this.U.a.offset((getMeasuredWidth() - this.U.a.width()) / 2.0f, (getMeasuredHeight() - this.U.a.height()) / 2.0f);
            this.U.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            this.U.f();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
    }

    public void setInterceptTouch(boolean z) {
        this.V = z;
    }

    public void setSelected(int i) {
        boolean z;
        if (i == this.a0) {
            return;
        }
        int i2 = 0;
        while (true) {
            u81[] u81VarArr = this.w;
            if (i2 < u81VarArr.length) {
                if (i == i2 && u81VarArr[i2].d <= 0.0f) {
                    i = -1;
                }
                u81 u81Var = u81VarArr[i2];
                if (i == i2) {
                    z = true;
                } else {
                    z = false;
                }
                u81Var.n = z;
                i2++;
            } else {
                this.a0 = i;
                invalidate();
                return;
            }
        }
    }

    @Override
    public final void updateColors() {
        try {
            this.H.setColor(ord.v0(null, ord.c6, false));
            try {
                hp hpVar = this.Q;
                if (hpVar != null) {
                    hpVar.u(ord.v0(null, ord.A6, false));
                }
                hp hpVar2 = this.R;
                if (hpVar2 != null) {
                    hpVar2.u(ord.v0(null, ord.s6, false));
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
            invalidate();
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
