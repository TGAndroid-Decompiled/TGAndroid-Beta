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
public abstract class z61 extends View implements tqb {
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
    public final io N;
    public final io O;
    public final io P;
    public final io Q;
    public yxa R;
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
    public final mn n;
    public boolean r;
    public final mn s;
    public final x61[] w;
    public final float[] x;
    public final RectF y;

    static {
        int i = brb.ck;
        int i2 = brb.Yj;
        int i3 = brb.Zj;
        int i4 = brb.gk;
        int i5 = brb.dk;
        int i6 = brb.ak;
        int i7 = brb.ek;
        int i8 = brb.hk;
        int i9 = brb.bk;
        a0 = new int[]{i, i2, i3, i4, i5, i6, i7, i8, i4, i9, i9};
        b0 = new int[]{2131623951, 2131623954, 2131623948, 2131623949, 2131623954, 2131623949, 2131623953, 2131623952, 2131623950, 2131623950, 2131623948};
        c0 = -1L;
    }

    public z61(Context context, int i, int[] iArr, int i2, int[] iArr2) {
        super(context);
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.h = true;
        r53 r53Var = r53.h;
        this.n = new mn(750L, this, r53Var);
        this.r = false;
        this.s = new mn(650L, this, r53Var);
        this.x = new float[2];
        this.y = new RectF();
        Paint paint = new Paint(1);
        this.E = paint;
        this.G = new Path();
        Paint paint2 = new Paint(1);
        this.H = paint2;
        Paint paint3 = new Paint(1);
        this.I = paint3;
        io ioVar = new io(false, true, true);
        this.N = ioVar;
        io ioVar2 = new io(false, true, true);
        this.O = ioVar2;
        io ioVar3 = new io(false, true, true);
        this.P = ioVar3;
        io ioVar4 = new io(false, true, true);
        this.Q = ioVar4;
        this.S = true;
        this.U = -1;
        setLayerType(2, null);
        this.f = iArr2;
        this.d = i2;
        this.e = i2 == 0;
        this.w = new x61[i];
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(brb.w0(null, brb.i6, false));
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, hm.L(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.J = linearGradient;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, hm.L(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.K = linearGradient2;
        this.L = new Matrix();
        this.M = new Matrix();
        paint2.setShader(linearGradient);
        paint3.setShader(linearGradient);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        ioVar.n(0.2f, 450L, r53Var);
        ioVar.B = 0.6f;
        ioVar.u(brb.w0(null, brb.G6, false));
        ioVar.x(hm.o());
        ioVar.w(hm.L(32.0f));
        ioVar.b = 17;
        ioVar2.n(0.6f, 450L, r53Var);
        ioVar2.B = 0.6f;
        ioVar2.u(brb.w0(null, brb.y6, false));
        ioVar2.w(hm.L(12.0f));
        ioVar2.b = 17;
        ioVar3.n(0.2f, 450L, r53Var);
        ioVar3.B = 0.6f;
        ioVar3.a.setShader(linearGradient2);
        ioVar3.x(hm.o());
        ioVar3.w(hm.L(32.0f));
        ioVar3.b = 17;
        ioVar4.n(0.6f, 450L, r53Var);
        ioVar4.B = 0.6f;
        ioVar4.a.setShader(linearGradient2);
        ioVar4.x(hm.o());
        ioVar4.w(hm.L(12.0f));
        ioVar4.b = 17;
        int i3 = 0;
        while (true) {
            x61[] x61VarArr = this.w;
            if (i3 < x61VarArr.length) {
                x61 x61Var = new x61(this);
                x61VarArr[i3] = x61Var;
                int v = brb.v(brb.w0(null, iArr[i3], false), 50331648);
                int v2 = brb.v(brb.w0(null, iArr[i3], false), 822083583);
                Typeface typeface = hm.a;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, hm.L(86.0f), new int[]{v2, v}, new float[]{0.3f, 1.0f}, Shader.TileMode.CLAMP);
                x61Var.v = radialGradient;
                Matrix matrix = new Matrix();
                x61Var.w = matrix;
                radialGradient.setLocalMatrix(matrix);
                x61Var.q.setShader(x61Var.v);
                i3++;
            } else {
                return;
            }
        }
    }

    public static void a(Canvas canvas, io ioVar, float f, float f2, float f3, float f4) {
        if (f4 <= 0.0f) {
            return;
        }
        ioVar.C = (int) (f4 * 255.0f);
        ioVar.setBounds(0, 0, 0, 0);
        canvas.save();
        canvas.translate(f, f2);
        canvas.scale(f3, f3);
        ioVar.draw(canvas);
        canvas.restore();
        ioVar.h();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z61.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z61.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void e(long r30, boolean r32, defpackage.y61... r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z61.e(long, boolean, y61[]):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T = true;
        int i = 0;
        while (true) {
            x61[] x61VarArr = this.w;
            if (i < x61VarArr.length) {
                x61 x61Var = x61VarArr[i];
                if (x61Var.b == null) {
                    boolean z = this.e;
                    int[] iArr = this.f;
                    if (z) {
                        x61Var.b = hjb.d(iArr[i], hm.L(16.0f), hm.L(16.0f), -1);
                    } else {
                        x61Var.b = BitmapFactory.decodeResource(getContext().getResources(), iArr[i]);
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
            x61[] x61VarArr = this.w;
            if (i < x61VarArr.length) {
                Bitmap bitmap = x61VarArr[i].b;
                if (bitmap != null) {
                    bitmap.recycle();
                    x61VarArr[i].b = null;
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
        int L = hm.L(b());
        int L2 = hm.L(172.0f);
        RectF rectF = this.a;
        rectF.set((size - L2) / 2.0f, (L - L2) / 2.0f, (size + L2) / 2.0f, (L2 + L) / 2.0f);
        Matrix matrix = this.L;
        matrix.reset();
        matrix.setTranslate(rectF.left, 0.0f);
        this.J.setLocalMatrix(matrix);
        Matrix matrix2 = this.M;
        matrix2.reset();
        matrix2.setTranslate(rectF.left, -rectF.centerY());
        this.K.setLocalMatrix(matrix2);
        yxa yxaVar = this.R;
        if (yxaVar != null) {
            yxaVar.a.set(0.0f, 0.0f, hm.L(140.0f), hm.L(140.0f));
            this.R.a.offset((getMeasuredWidth() - this.R.a.width()) / 2.0f, (getMeasuredHeight() - this.R.a.height()) / 2.0f);
            this.R.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            this.R.f();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(L, 1073741824));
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
            x61[] x61VarArr = this.w;
            if (i2 < x61VarArr.length) {
                if (i == i2 && x61VarArr[i2].d <= 0.0f) {
                    i = -1;
                }
                x61 x61Var = x61VarArr[i2];
                if (i == i2) {
                    z = true;
                } else {
                    z = false;
                }
                x61Var.n = z;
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
            this.E.setColor(brb.w0(null, brb.i6, false));
            try {
                io ioVar = this.N;
                if (ioVar != null) {
                    ioVar.u(brb.w0(null, brb.G6, false));
                }
                io ioVar2 = this.O;
                if (ioVar2 != null) {
                    ioVar2.u(brb.w0(null, brb.y6, false));
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
            invalidate();
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
