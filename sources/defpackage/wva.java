package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.Utilities;
public abstract class wva {
    public static final float[][] a;
    public static final i7c b;

    static {
        float[][] fArr = {new float[]{83.33f, 24.0f, 27.33f, 0.22f, 68.66f, 75.33f, 25.33f, 0.21f, 0.0f, 86.0f, 25.33f, 0.12f, -68.66f, 75.33f, 25.33f, 0.21f, -82.66f, 13.66f, 27.33f, 0.22f, -80.0f, -33.33f, 20.0f, 0.24f, -46.5f, -63.16f, 27.0f, 0.21f, 1.0f, -82.66f, 20.0f, 0.15f, 46.5f, -63.16f, 27.0f, 0.21f, 80.0f, -33.33f, 19.33f, 0.24f, 115.66f, -63.0f, 20.0f, 0.15f, 134.0f, -10.66f, 20.0f, 0.18f, 118.66f, 55.66f, 20.0f, 0.15f, 124.33f, 98.33f, 20.0f, 0.11f, -128.0f, 98.33f, 20.0f, 0.11f, -108.0f, 55.66f, 20.0f, 0.15f, -123.33f, -10.66f, 20.0f, 0.18f, -116.0f, -63.33f, 20.0f, 0.15f}, new float[]{27.33f, -57.66f, 20.0f, 0.12f, 59.0f, -32.0f, 19.33f, 0.22f, 77.0f, 4.33f, 22.66f, 0.2f, 100.0f, 40.33f, 18.0f, 0.12f, 58.66f, 59.0f, 20.0f, 0.18f, 73.33f, 100.33f, 22.66f, 0.15f, 75.0f, 155.0f, 22.0f, 0.11f, -27.33f, -57.33f, 20.0f, 0.12f, -59.0f, -32.33f, 19.33f, 0.2f, -77.0f, 4.66f, 23.33f, 0.2f, -98.66f, 41.0f, 18.66f, 0.12f, -58.0f, 59.33f, 19.33f, 0.18f, -73.33f, 100.0f, 22.0f, 0.15f, -75.66f, 155.0f, 22.0f, 0.11f}, new float[]{-0.83f, -52.16f, 12.33f, 0.2f, 26.66f, -40.33f, 16.0f, 0.2f, 44.16f, -20.5f, 12.33f, 0.2f, 53.0f, 7.33f, 16.0f, 0.2f, 31.0f, 23.66f, 14.66f, 0.2f, 0.0f, 32.0f, 13.33f, 0.2f, -29.0f, 23.66f, 14.0f, 0.2f, -53.0f, 7.33f, 16.0f, 0.2f, -44.5f, -20.16f, 12.33f, 0.2f, -27.33f, -40.33f, 16.0f, 0.2f, 43.66f, 50.0f, 14.66f, 0.2f, -41.66f, 48.0f, 14.66f, 0.2f}, new float[]{-0.16f, -103.5f, 20.33f, 0.15f, 39.66f, -77.33f, 26.66f, 0.15f, 70.66f, -46.33f, 21.33f, 0.15f, 84.5f, -3.83f, 29.66f, 0.15f, 65.33f, 56.33f, 24.66f, 0.15f, 0.0f, 67.66f, 24.66f, 0.15f, -65.66f, 56.66f, 24.66f, 0.15f, -85.0f, -4.0f, 29.33f, 0.15f, -70.66f, -46.33f, 21.33f, 0.15f, -40.33f, -77.66f, 26.66f, 0.15f, 62.66f, -109.66f, 21.33f, 0.11f, 103.166f, -67.5f, 20.33f, 0.11f, 110.33f, 37.66f, 20.66f, 0.11f, 94.166f, 91.16f, 20.33f, 0.11f, 38.83f, 91.16f, 20.33f, 0.11f, 0.0f, 112.5f, 20.33f, 0.11f, -38.83f, 91.16f, 20.33f, 0.11f, -94.166f, 91.16f, 20.33f, 0.11f, -110.33f, 37.66f, 20.66f, 0.11f, -103.166f, -67.5f, 20.33f, 0.11f, -62.66f, -109.66f, 21.33f, 0.11f}};
        a = fArr;
        short s = 0;
        for (float[] fArr2 : fArr) {
            s = (short) Math.max((int) s, fArr2.length / 4);
        }
        b = new i7c(s);
    }

    public static void a(Canvas canvas, int i, Drawable drawable, float f, float f2, float f3, float f4) {
        if (f3 > 0.0f) {
            int i2 = 0;
            while (true) {
                float[] fArr = a[i];
                if (i2 < fArr.length) {
                    float f5 = fArr[i2];
                    float f6 = fArr[i2 + 1];
                    float f7 = fArr[i2 + 2];
                    float f8 = fArr[i2 + 3];
                    if (f < f2 && i == 0) {
                        f6 = f5;
                        f5 = f6;
                    }
                    float f9 = f5 * f4;
                    float f10 = f6 * f4;
                    float f11 = f7 * f4;
                    drawable.setBounds((int) (gl.M(f9) - (gl.M(f11) / 2.0f)), (int) (gl.M(f10) - (gl.M(f11) / 2.0f)), (int) ((gl.M(f11) / 2.0f) + gl.M(f9)), (int) ((gl.M(f11) / 2.0f) + gl.M(f10)));
                    drawable.setAlpha((int) Utilities.i(f3 * 255.0f * f8, 255.0f, 0.0f));
                    drawable.draw(canvas);
                    i2 += 4;
                } else {
                    return;
                }
            }
        }
    }

    public static void b(Canvas canvas, int i, Paint paint, Bitmap bitmap, float f, float f2, float f3) {
        i7c i7cVar;
        if (f3 <= 0.0f) {
            return;
        }
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i7cVar = b;
            if (i3 >= i7cVar.b) {
                break;
            }
            i7c.d((float[]) i7cVar.d, i3, 0.0f, 0.0f, width, height);
            i3++;
        }
        while (true) {
            float[] fArr = a[i];
            if (i2 < fArr.length) {
                float f4 = fArr[i2];
                float f5 = fArr[i2 + 1];
                float f6 = fArr[i2 + 2];
                float f7 = fArr[i2 + 3];
                if (f < f2 && i == 0) {
                    f5 = f4;
                    f4 = f5;
                }
                float f8 = f4 * 1.0f;
                float f9 = f5 * 1.0f;
                float f10 = f6 * 1.0f;
                int i4 = i2 / 4;
                i7c.d((float[]) i7cVar.c, i4, gl.M(f8) - (gl.M(f10) / 2.0f), gl.M(f9) - (gl.M(f10) / 2.0f), (gl.M(f10) / 2.0f) + gl.M(f8), (gl.M(f10) / 2.0f) + gl.M(f9));
                i7cVar.s(i4, yn2.o(-1, (int) (255.0f * f3 * f7)));
                i2 += 4;
            } else {
                t4.b(canvas, i7cVar, fArr.length / 4, paint);
                return;
            }
        }
    }

    public static void c(Canvas canvas, tl tlVar, int i, float f, float f2, RectF rectF, float f3) {
        float f4;
        float f5;
        float l;
        float f6;
        float f7 = f2;
        if (f7 > 0.0f) {
            if (f7 >= 0.85f) {
                f4 = 1.0f;
            } else {
                f4 = f7 / 0.85f;
            }
            float l2 = Utilities.l((f4 - 0.2f) / 0.8f);
            float f8 = rectF.left;
            float f9 = rectF.top;
            float width = rectF.width();
            float height = rectF.height();
            float f10 = (width / 2.0f) + f8;
            float f11 = (height / 2.0f) + f9;
            float O = gl.O(96.0f);
            float min = Math.min(f8, (i - O) / 2.0f);
            float f12 = pp1.f(f, O, 2.0f, f9);
            float max = Math.max(width, O);
            float max2 = Math.max(height, O);
            float f13 = max / 2.0f;
            float f14 = min + f13;
            float f15 = max2 / 2.0f;
            float f16 = f12 + f15;
            float O2 = gl.O(24.0f);
            float O3 = gl.O(16.0f);
            float O4 = gl.O(12.0f);
            float O5 = gl.O(8.0f);
            float f17 = O2 * 2.0f;
            float f18 = f17 * 2.0f;
            float f19 = (f17 + f13) * (-0.5f);
            float f20 = (O3 + f15) * (-0.9396926f);
            float f21 = f12 - O2;
            float f22 = f12 + max2;
            float f23 = min - O3;
            float f24 = max2 / 4.0f;
            float f25 = (f16 - f24) - O5;
            float f26 = min + max;
            float f27 = f26 + O3;
            float f28 = f16 + f24 + O5;
            float f29 = min - f17;
            float f30 = f26 + f17;
            float f31 = f14 + f19;
            float f32 = (f12 - f17) + O4;
            float f33 = f14 - f19;
            float f34 = (f22 + f17) - O4;
            float f35 = f29 - O5;
            float f36 = f16 + f20;
            float f37 = f30 + O5;
            float f38 = f16 - f20;
            int i2 = 0;
            float f39 = 1.0f;
            float[] fArr = {f14, f21, 20.0f, f14, f22 + O2, 20.0f, f23, f25, 23.0f, f27, f25, 18.0f, f23, f28, 24.0f, f27 - gl.O(4.0f), f28, 24.0f, f29, f16, 19.0f, f30, f16, 19.0f, f31, f32, 17.0f, f33, f32, 17.0f, f31, f34, 20.0f, f33, f34, 20.0f, f35, f36, 20.0f, f37, f36, 19.0f, f35, f38, 21.0f, f37, f38, 18.0f, min - f18, f16, 19.0f, f26 + f18, f16, 19.0f};
            float[] fArr2 = {0.02f, 0.42f, 0.0f, 0.32f, 0.0f, 0.4f, 0.0f, 0.4f, 0.0f, 0.4f, 0.0f, 0.4f, 0.14f, 0.6f, 0.16f, 0.64f, 0.14f, 0.7f, 0.14f, 0.9f, 0.2f, 0.75f, 0.2f, 0.85f, 0.09f, 0.45f, 0.09f, 0.45f, 0.09f, 0.45f, 0.11f, 0.45f, 0.14f, 0.75f, 0.2f, 0.8f};
            int i3 = 0;
            for (int i4 = 54; i3 < i4; i4 = 54) {
                float f40 = fArr[i3];
                float f41 = fArr[i3 + 1];
                float O6 = gl.O(fArr[i3 + 2]) * 0.5f;
                float f42 = fArr2[i2];
                float f43 = fArr2[i2 + 1];
                float f44 = f39 - l2;
                if (f44 < f42) {
                    f5 = max2;
                    l = f39;
                } else {
                    f5 = max2;
                    l = f39 - Utilities.l((f44 - f42) / (f43 - f42));
                }
                float[] fArr3 = fArr;
                if (i3 == 18 || i3 == 19 || i3 == 6 || i3 == 7) {
                    l = q53.i.getInterpolation(l);
                }
                float f45 = l2;
                float f46 = f39;
                float B = rw6.B(f46, f7, gl.M(12.0f), f41);
                int i5 = (l > f46 ? 1 : (l == f46 ? 0 : -1));
                if (i5 < 0) {
                    f40 = gl.S1(f10, f40, q53.i.getInterpolation(l));
                    B = gl.S1(f11, B, l);
                    O6 = gl.S1(gl.O(8.0f), O6, l);
                }
                if (B > f22 + gl.M(8.0f)) {
                    f39 = 1.0f;
                    f6 = 1.0f - Utilities.l((((B - f12) - f5) - gl.M(8.0f)) / gl.M(56.0f));
                } else {
                    f39 = 1.0f;
                    f6 = 1.0f;
                }
                float l3 = (f39 - Utilities.l(aze.a(f14, f16, f40, B) / (max * 2.0f))) * f3 * 0.5f * f6;
                if (i5 < 0) {
                    l3 = gl.S1(0.0f, l3, l);
                }
                tlVar.setBounds((int) (f40 - O6), (int) (B - O6), (int) (f40 + O6), (int) (B + O6));
                tlVar.w = (int) (l3 * 255.0f);
                tlVar.draw(canvas);
                i3 += 3;
                i2 += 2;
                f7 = f2;
                fArr = fArr3;
                max2 = f5;
                l2 = f45;
            }
        }
    }
}
