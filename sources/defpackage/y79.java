package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import java.util.HashMap;
import java.util.Random;
public final class y79 {
    public static final float S;
    public static final float T;
    public static Bitmap U;
    public long A;
    public float B;
    public float C;
    public long E;
    public boolean F;
    public boolean G;
    public Bitmap H;
    public Bitmap J;
    public float[] L;
    public float[] M;
    public float[] N;
    public float[] O;
    public int[] P;
    public int[] Q;
    public short[] R;
    public int l;
    public x79 m;
    public x79 n;
    public long p;
    public boolean[] s;
    public PorterDuffColorFilter z;
    public final float[] a = new float[2400];
    public final float[] b = new float[2400];
    public final float[] c = new float[2400];
    public final float[] d = new float[2400];
    public final float[] e = new float[2400];
    public final float[] f = new float[2400];
    public final float[] g = new float[2400];
    public final float[] h = new float[2400];
    public final float[] i = new float[2400];
    public final float[] j = new float[2400];
    public final byte[] k = new byte[2400];
    public float o = 1.0f;
    public int q = 0;
    public final RectF r = new RectF();
    public final Paint t = new Paint(3);
    public final Paint u = new Paint(1);
    public final Rect v = new Rect();
    public final RectF w = new RectF();
    public final Random x = new Random();
    public int y = -16777216;
    public float D = -1.0f;
    public final Paint I = new Paint(3);
    public final Paint K = new Paint(3);

    static {
        float f;
        float f2;
        int i = 0;
        int i2 = 0;
        while (true) {
            f = 0.5f;
            if (i2 > 1000) {
                break;
            }
            float f3 = i2 / 1000.0f;
            if (p(f3 * 0.467f) >= 0.5f) {
                f = f3;
                break;
            }
            i2++;
        }
        while (true) {
            f2 = 0.8f;
            if (i > 1000) {
                break;
            }
            float f4 = i / 1000.0f;
            if (p(f4 * 0.467f) >= 0.8f) {
                f2 = f4;
                break;
            }
            i++;
        }
        S = f;
        T = f2;
    }

    public static synchronized Bitmap b() {
        Bitmap bitmap;
        synchronized (y79.class) {
            if (U == null) {
                U = Bitmap.createBitmap(384, 48, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(U);
                Paint paint = new Paint(1);
                paint.setColor(-1);
                RectF rectF = new RectF();
                for (int i = 0; i < 8; i++) {
                    int i2 = i * 48;
                    rectF.set(i2 + 1.5f, 1.5f, (i2 + 48) - 1.5f, 46.5f);
                    float f = (1.0f - ((i * 0.7f) / 7.0f)) * 22.5f;
                    canvas.drawRoundRect(rectF, f, f, paint);
                }
            }
            bitmap = U;
        }
        return bitmap;
    }

    public static x79 c(String str, int i, r74 r74Var, float f, ColorDrawable colorDrawable) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(j64.a, r74Var);
            hashMap.put(j64.c, 0);
            mub mubVar = new mub((byte) 0);
            if (colorDrawable != null) {
                mubVar.g = colorDrawable;
            }
            x79 x79Var = new x79();
            Bitmap a = mubVar.a(str, i, i, hashMap, null, f, 0, -1);
            x79Var.b = a.getWidth();
            int i2 = ((cl0) l64.b(str, r74Var, hashMap).f).b;
            x79Var.e = i2;
            x79Var.f = (x79Var.b - 32.0f) / i2;
            int i3 = i2 * i2;
            x79Var.g = new boolean[i3];
            x79Var.h = new float[i3];
            Random random = new Random(str.hashCode());
            for (int i4 = 0; i4 < x79Var.e; i4++) {
                for (int i5 = 0; i5 < x79Var.e; i5++) {
                    float f2 = i5 + 0.5f;
                    float f3 = x79Var.f;
                    int i6 = (int) ((f2 * f3) + 16.0f);
                    int u = (int) ss9.u(i4, 0.5f, f3, 16.0f);
                    boolean z = false;
                    for (int i7 = -1; i7 <= 1 && !z; i7++) {
                        if (Color.alpha(a.getPixel(Math.max(0, Math.min(x79Var.b - 1, ((int) (i7 * x79Var.f * 0.3f)) + i6)), u)) > 40) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    boolean[] zArr = x79Var.g;
                    int i8 = (x79Var.e * i4) + i5;
                    zArr[i8] = z;
                    x79Var.h[i8] = random.nextFloat();
                }
            }
            Bitmap b = b();
            int i9 = x79Var.b;
            x79Var.d = i9 + 2;
            x79Var.a = Bitmap.createBitmap(Math.max(i9, b.getWidth()), x79Var.d + b.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(x79Var.a);
            canvas.drawBitmap(a, 0.0f, 0.0f, (Paint) null);
            canvas.drawBitmap(b, 0.0f, x79Var.d, (Paint) null);
            a.recycle();
            x79Var.a.prepareToDraw();
            Rect rect = x79Var.c;
            int i10 = x79Var.b;
            rect.set(0, 0, i10, i10);
            int i11 = mubVar.e;
            x79Var.k = i11;
            int round = Math.round(i11 / x79Var.f) + 2;
            int i12 = (x79Var.e - round) / 2;
            x79Var.i = i12;
            x79Var.j = i12 + round;
            return x79Var;
        } catch (Exception unused) {
            return null;
        }
    }

    public static int d(float f) {
        return Math.max(0, Math.min(255, Math.round(f * 255.0f)));
    }

    public static float h(x79 x79Var, float f) {
        float f2 = 1.0f - f;
        float f3 = f2 * f2;
        return ss9.u(x79Var.e, 6.0f, 1.0f - (((f2 * 0.45f) + 0.55f) * f3), -1.5f);
    }

    public static boolean i(x79 x79Var, int i, int i2) {
        if (i >= 7 || i2 >= 7) {
            int i3 = x79Var.e;
            if (i < i3 - 7 || i2 >= 7) {
                if (i < 7 && i2 >= i3 - 7) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public static float j(float f) {
        if (f <= 0.0031308f) {
            return f * 12.92f;
        }
        return (((float) Math.pow(f, 0.4166666567325592d)) * 1.055f) - 0.055f;
    }

    public static int k(float f, int i, int i2) {
        if (f <= 0.0f) {
            return i;
        }
        if (f >= 1.0f) {
            return i2;
        }
        float q = q(Color.red(i) / 255.0f);
        float q2 = q(Color.green(i) / 255.0f);
        float q3 = q(Color.blue(i) / 255.0f);
        float q4 = q(Color.red(i2) / 255.0f);
        float q5 = q(Color.green(i2) / 255.0f);
        float q6 = q(Color.blue(i2) / 255.0f);
        float f2 = q3 * 0.051445995f;
        float cbrt = (float) Math.cbrt(f2 + (q2 * 0.53633255f) + (q * 0.41222146f));
        float f3 = q3 * 0.10739696f;
        float cbrt2 = (float) Math.cbrt(f3 + (q2 * 0.6806995f) + (q * 0.2119035f));
        float f4 = q3 * 0.6299787f;
        float cbrt3 = (float) Math.cbrt(f4 + (q2 * 0.28171885f) + (q * 0.08830246f));
        float f5 = 0.051445995f * q6;
        float f6 = 0.6806995f * q5;
        float f7 = 0.10739696f * q6;
        float f8 = q6 * 0.6299787f;
        float z = jo4.z((float) Math.cbrt(f5 + (0.53633255f * q5) + (0.41222146f * q4)), cbrt, f, cbrt);
        float z2 = jo4.z((float) Math.cbrt(f7 + f6 + (0.2119035f * q4)), cbrt2, f, cbrt2);
        float z3 = jo4.z((float) Math.cbrt(f8 + (q5 * 0.28171885f) + (q4 * 0.08830246f)), cbrt3, f, cbrt3);
        float f9 = z * z * z;
        float f10 = z2 * z2 * z2;
        float f11 = z3 * z3 * z3;
        float f12 = (0.23096994f * f11) + ((4.0767417f * f9) - (3.3077116f * f10));
        float f13 = ((2.6097574f * f10) + ((-1.268438f) * f9)) - (0.34131938f * f11);
        float f14 = (f11 * 1.7076147f) + ((f9 * (-0.0041960864f)) - (f10 * 0.7034186f));
        return Color.argb((int) (((Color.alpha(i2) - Color.alpha(i)) * f) + Color.alpha(i)), d(j(f12)), d(j(f13)), d(j(f14)));
    }

    public static float l(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f < 0.6f) {
            float f2 = 1.0f - (f / 0.6f);
            return (1.0f - ((f2 * f2) * f2)) * 1.08f;
        }
        float f3 = (f - 0.6f) / 0.4f;
        return 1.08f - ((3.0f - (f3 * 2.0f)) * ((0.08f * f3) * f3));
    }

    public static void m(x79 x79Var) {
        int i;
        float f;
        float f2;
        float f3;
        float f4;
        int i2;
        int i3;
        if (x79Var.m == null) {
            int i4 = 0;
            int i5 = 0;
            while (true) {
                if (i4 >= x79Var.e) {
                    break;
                }
                for (int i6 = 0; i6 < x79Var.e; i6++) {
                    int i7 = x79Var.i;
                    if (i6 < i7 || i6 >= (i3 = x79Var.j) || i4 < i7 || i4 >= i3) {
                        i5++;
                    }
                }
                i4++;
            }
            x79Var.l = i5;
            x79Var.m = new float[i5];
            x79Var.n = new float[i5];
            x79Var.o = new float[i5];
            x79Var.p = new boolean[i5];
            x79Var.q = new int[i5 << 2];
            float f5 = 1.4142f * ((i - 1) / 2.0f);
            int i8 = 0;
            for (int i9 = 0; i9 < x79Var.e; i9++) {
                int i10 = 0;
                while (true) {
                    int i11 = x79Var.e;
                    if (i10 < i11) {
                        int i12 = x79Var.i;
                        if (i10 < i12 || i10 >= (i2 = x79Var.j) || i9 < i12 || i9 >= i2) {
                            int i13 = (i11 * i9) + i10;
                            float f6 = x79Var.h[i13] * 3.17f;
                            float floor = f6 - ((float) Math.floor(f6));
                            boolean i14 = i(x79Var, i10, i9);
                            float[] fArr = x79Var.m;
                            float f7 = x79Var.f;
                            fArr[i8] = ((i10 + 0.5f) * f7) + 16.0f;
                            x79Var.n[i8] = ss9.u(i9, 0.5f, f7, 16.0f);
                            float[] fArr2 = x79Var.o;
                            float hypot = (((float) Math.hypot(f2 - f, f3 - f)) / f5) * 0.5f;
                            if (i14) {
                                f4 = hypot * 0.85f;
                            } else {
                                f4 = hypot + (floor * 0.06f);
                            }
                            fArr2[i8] = f4;
                            x79Var.p[i8] = x79Var.g[i13];
                            int[] iArr = x79Var.q;
                            int i15 = i8 << 2;
                            iArr[i15] = i10;
                            iArr[i15 + 1] = i9;
                            i8++;
                        }
                        i10++;
                    }
                }
            }
        }
    }

    public static void n(float[] fArr, float[] fArr2, int[] iArr, int i, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, int i2) {
        int i3 = i << 3;
        fArr[i3] = f;
        int i4 = i3 + 1;
        fArr[i4] = f2;
        int i5 = i3 + 2;
        fArr[i5] = f3;
        int i6 = i3 + 3;
        fArr[i6] = f2;
        int i7 = i3 + 4;
        fArr[i7] = f3;
        int i8 = i3 + 5;
        fArr[i8] = f4;
        int i9 = i3 + 6;
        fArr[i9] = f;
        int i10 = i3 + 7;
        fArr[i10] = f4;
        fArr2[i3] = f5;
        fArr2[i4] = f6;
        fArr2[i5] = f7;
        fArr2[i6] = f6;
        fArr2[i7] = f7;
        fArr2[i8] = f8;
        fArr2[i9] = f5;
        fArr2[i10] = f8;
        int i11 = i << 2;
        iArr[i11] = i2;
        iArr[i11 + 1] = i2;
        iArr[i11 + 2] = i2;
        iArr[i11 + 3] = i2;
    }

    public static float p(float f) {
        double d = f;
        double d2 = 4.417382225408931d * d;
        return (float) Math.min(1.0d, (1.0d - (((Math.sin(d2) * 2.0647416048350564d) + Math.cos(d2)) * Math.exp((-9.120752865260691d) * d))) * 1.02d);
    }

    public static float q(float f) {
        if (f <= 0.04045f) {
            return f / 12.92f;
        }
        return (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public final void a(x79 x79Var) {
        this.m = x79Var;
        this.n = null;
        this.q = 2;
        this.o = 0.0f;
        this.p = 0L;
        this.E = 0L;
        this.F = false;
    }

    public final void e(android.graphics.Canvas r90, float r91, float r92, float r93) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y79.e(android.graphics.Canvas, float, float, float):void");
    }

    public final void f(Canvas canvas, x79 x79Var, float f, float f2, float f3, float f4) {
        float f5;
        float f6;
        Paint paint;
        float i;
        float l;
        int i2;
        float f7;
        float f8;
        float f9;
        boolean z;
        float f10;
        float w;
        int i3;
        float f11;
        int i4;
        int i5;
        y79 y79Var = this;
        float f12 = f4;
        int i6 = y79Var.q;
        Paint paint2 = y79Var.t;
        RectF rectF = y79Var.w;
        float f13 = 16.0f;
        float f14 = 1.0f;
        int i7 = 1;
        if (i6 == 2) {
            m(x79Var);
            int i8 = x79Var.e;
            y79Var.g((i8 * i8) + (x79Var.l << 1));
            Bitmap bitmap = y79Var.J;
            Bitmap bitmap2 = x79Var.a;
            Paint paint3 = y79Var.K;
            if (bitmap != bitmap2) {
                Bitmap bitmap3 = x79Var.a;
                f7 = 0.05f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint3.setShader(new BitmapShader(bitmap3, tileMode, tileMode));
                y79Var.J = x79Var.a;
            } else {
                f7 = 0.05f;
            }
            float f15 = f3 / x79Var.b;
            float min = Math.min(1.0f, Math.max(0.0f, f12) / 0.1f);
            float f16 = x79Var.f * 0.5f;
            boolean z2 = true;
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            while (i9 < x79Var.l) {
                float f17 = (f12 - x79Var.o[i9]) / 0.434f;
                if (f17 < 0.0f) {
                    f17 = 0.0f;
                } else if (f17 > f14) {
                    f17 = f14;
                }
                float f18 = f14;
                if (f17 < 0.5f) {
                    f8 = n4c.B(f17, 4.0f, f17, f17);
                } else {
                    float f19 = (f17 * (-2.0f)) + 2.0f;
                    f8 = f18 - (((f19 * f19) * f19) * 0.5f);
                }
                float f20 = (x79Var.m[i9] * f15) + f;
                float f21 = (x79Var.n[i9] * f15) + f2;
                if (x79Var.p[i9]) {
                    if (f8 > 0.75f) {
                        f11 = 4.0f * (f8 - 0.75f);
                    } else {
                        f11 = 0.0f;
                    }
                    f9 = f15;
                    if (f11 < f18) {
                        float f22 = n4c.f(f8, 0.8f, 0.2f, f16 * f9);
                        int min2 = Math.min(7, (int) ((f8 * 7.0f) + 0.5f));
                        float f23 = (f18 - f11) * min;
                        if (f23 > 0.004f) {
                            n(y79Var.L, y79Var.M, y79Var.P, i10, f20 - f22, f21 - f22, f20 + f22, f21 + f22, min2 * 48, x79Var.d, i4 + 48, i5 + 48, (((int) (f23 * 255.0f)) << 24) | y79Var.o());
                            i10++;
                        }
                        z2 = false;
                    }
                    if (f11 > 0.0f) {
                        int i12 = i9 << 2;
                        int[] iArr = x79Var.q;
                        float f24 = x79Var.f;
                        float f25 = (iArr[i12] * f24) + 16.0f;
                        float f26 = (iArr[i12 + 1] * f24) + 16.0f;
                        float f27 = f25 + f24;
                        float f28 = f26 + f24;
                        n(y79Var.N, y79Var.O, y79Var.Q, i11, (f25 * f9) + f, (f26 * f9) + f2, (f27 * f9) + f, (f28 * f9) + f2, f25, f26, f27, f28, (((int) (min * 255.0f)) << 24) | y79Var.o());
                        i11++;
                    }
                } else {
                    f9 = f15;
                    if (f8 < f18) {
                        z = false;
                    } else {
                        z = z2;
                    }
                    float f29 = (f18 - f8) * 0.2f;
                    boolean z3 = z;
                    if (f8 < 0.7f) {
                        f10 = f29;
                        w = f18;
                    } else {
                        f10 = f29;
                        w = jo4.w(f8, 0.7f, 0.3f, f18);
                    }
                    float f30 = 0.9f * min * w;
                    if (f10 > 0.01f && f30 > 0.004f) {
                        float f31 = f16 * f9 * f10;
                        n(y79Var.L, y79Var.M, y79Var.P, i10, f20 - f31, f21 - f31, f20 + f31, f21 + f31, 0.0f, x79Var.d, 48.0f, i3 + 48, (((int) (f30 * 255.0f)) << 24) | y79Var.o());
                        z2 = z3;
                        i10++;
                    } else {
                        z2 = z3;
                    }
                }
                i9++;
                f12 = f4;
                f15 = f9;
                f14 = 1.0f;
            }
            float f32 = f15;
            float max = 1.0f - Math.max(0.0f, Math.min(1.0f, (f4 - f7) / 0.45f));
            float i13 = ds1.i(max, max, max, 1.0f);
            if (i13 > 0.0f) {
                int i14 = x79Var.i;
                while (i14 < x79Var.j) {
                    int i15 = i11;
                    for (int i16 = x79Var.i; i16 < x79Var.j; i16++) {
                        if (x79Var.g[(x79Var.e * i14) + i16]) {
                            float f33 = x79Var.f;
                            float f34 = (i16 * f33) + 16.0f;
                            float f35 = (i14 * f33) + 16.0f;
                            float f36 = f34 + f33;
                            float f37 = f35 + f33;
                            n(y79Var.N, y79Var.O, y79Var.Q, i15, (f34 * f32) + f, (f35 * f32) + f2, (f36 * f32) + f, (f37 * f32) + f2, f34, f35, f36, f37, (((int) ((min * 255.0f) * i13)) << 24) | y79Var.o());
                            i15++;
                        }
                    }
                    i14++;
                    i11 = i15;
                }
            }
            if (z2 && min >= 1.0f) {
                rectF.set(f, f2, f + f3, f2 + f3);
                canvas.drawBitmap(x79Var.a, x79Var.c, rectF, paint2);
                return;
            }
            if (i10 > 0) {
                int i17 = i11 << 3;
                int i18 = i10 << 3;
                System.arraycopy(y79Var.L, 0, y79Var.N, i17, i18);
                System.arraycopy(y79Var.M, 0, y79Var.O, i17, i18);
                System.arraycopy(y79Var.P, 0, y79Var.Q, i11 << 2, i10 << 2);
            }
            int i19 = i11 + i10;
            if (i19 > 0) {
                canvas.drawVertices(Canvas.VertexMode.TRIANGLES, i19 << 3, y79Var.N, 0, y79Var.O, 0, y79Var.Q, 0, y79Var.R, 0, i19 * 6, paint3);
                return;
            }
            return;
        }
        int i20 = 0;
        float f38 = 2.0f;
        float f39 = 0.05f;
        float f40 = f3 / x79Var.b;
        float f41 = (x79Var.e - 1) / 2.0f;
        float f42 = 1.4142f * f41;
        int i21 = 0;
        while (i21 < x79Var.e) {
            int i22 = i20;
            while (true) {
                int i23 = x79Var.e;
                if (i22 < i23) {
                    int i24 = (i23 * i21) + i22;
                    if (x79Var.g[i24] && !i(x79Var, i22, i21)) {
                        float f43 = i22;
                        Paint paint4 = paint2;
                        float f44 = i21;
                        f5 = f41;
                        float B = (f4 - ((x79Var.h[i24] * 0.06f) + o40.B((float) Math.hypot(f43 - f41, f44 - f41), f42, 0.52f, f39))) / 0.367f;
                        if (B > 0.0f) {
                            if (B >= 1.0f) {
                                i = 1.0f;
                            } else {
                                float f45 = 1.0f - B;
                                i = ds1.i(f45, f45, f45, 1.0f);
                            }
                            if (y79Var.q == 2) {
                                l = (0.6f * i) + 0.4f;
                            } else {
                                l = l(B);
                            }
                            if (y79Var.q != 2) {
                                i = Math.min(1.0f, B * 6.0f);
                            }
                            int i25 = x79Var.i;
                            if (i22 < i25 || i22 >= (i2 = x79Var.j) || i21 < i25 || i21 >= i2) {
                                float f46 = x79Var.f;
                                int i26 = (int) ((f43 * f46) + 16.0f);
                                int i27 = (int) ((f44 * f46) + 16.0f);
                                float f47 = l;
                                int ceil = (int) Math.ceil(((i22 + 1) * f46) + 16.0f);
                                f6 = f42;
                                int ceil2 = (int) Math.ceil(((i21 + 1) * x79Var.f) + 16.0f);
                                Rect rect = y79Var.v;
                                rect.set(i26, i27, ceil, ceil2);
                                float f48 = f38;
                                float B2 = o40.B(i26 + ceil, f48, f40, f);
                                float B3 = o40.B(i27 + ceil2, f48, f40, f2);
                                float f49 = ((ceil - i26) / f48) * f40 * f47;
                                float f50 = ((ceil2 - i27) / f48) * f40 * f47;
                                rectF.set(B2 - f49, B3 - f50, B2 + f49, B3 + f50);
                                paint = paint4;
                                paint.setAlpha((int) (i * 255.0f));
                                canvas.drawBitmap(x79Var.a, rect, rectF, paint);
                                paint.setAlpha(255);
                            }
                        }
                        f6 = f42;
                        paint = paint4;
                    } else {
                        f5 = f41;
                        f6 = f42;
                        paint = paint2;
                    }
                    i22++;
                    y79Var = this;
                    paint2 = paint;
                    f42 = f6;
                    f41 = f5;
                    f38 = 2.0f;
                    f39 = 0.05f;
                }
            }
            i21++;
            y79Var = this;
            i20 = 0;
            f38 = 2.0f;
            f39 = 0.05f;
        }
        Paint paint5 = paint2;
        float f51 = f3 / x79Var.b;
        int i28 = 0;
        while (i28 < 3) {
            int i29 = i28 == i7 ? x79Var.e - 7 : 0;
            int i30 = i28 == 2 ? x79Var.e - 7 : 0;
            float f52 = f4 / 0.32f;
            if (f52 > 0.0f) {
                float f53 = x79Var.f;
                float f54 = f13;
                float j = ds1.j(i29, f53, f54, f51, f);
                float j2 = ds1.j(i30, f53, f54, f51, f2);
                float j3 = ds1.j(i29 + 7, f53, f54, f51, f);
                float j4 = ds1.j(i30 + 7, f53, f54, f51, f2);
                float l2 = l(f52);
                canvas.save();
                canvas.scale(l2, l2, (j + j3) / 2.0f, (j2 + j4) / 2.0f);
                canvas.clipRect(j - 1.0f, j2 - 1.0f, j3 + 1.0f, j4 + 1.0f);
                rectF.set(f, f2, f + f3, f2 + f3);
                paint5.setAlpha(255);
                canvas.drawBitmap(x79Var.a, x79Var.c, rectF, paint5);
                canvas.restore();
            }
            i28++;
            f13 = 16.0f;
            i7 = 1;
        }
        paint5.setAlpha(255);
    }

    public final void g(int i) {
        float[] fArr = this.L;
        if (fArr == null || fArr.length < (i << 3)) {
            int i2 = i << 3;
            this.L = new float[i2];
            this.M = new float[i2];
            int i3 = i << 2;
            this.P = new int[i3];
            this.N = new float[i2];
            this.O = new float[i2];
            this.Q = new int[i3];
            this.R = new short[i * 6];
            for (int i4 = 0; i4 < i; i4++) {
                int i5 = i4 << 2;
                short[] sArr = this.R;
                int i6 = i4 * 6;
                short s = (short) i5;
                sArr[i6] = s;
                sArr[i6 + 1] = (short) (i5 + 1);
                short s2 = (short) (i5 + 2);
                sArr[i6 + 2] = s2;
                sArr[i6 + 3] = s;
                sArr[i6 + 4] = s2;
                sArr[i6 + 5] = (short) (i5 + 3);
            }
        }
    }

    public final int o() {
        return this.y & 16777215;
    }
}
