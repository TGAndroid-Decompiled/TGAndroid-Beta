package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.Utilities;
public abstract class xya {
    public static final float[][] a;
    public static final gxe b;

    static {
        float[][] fArr = {new float[]{83.33f, 24.0f, 27.33f, 0.22f, 68.66f, 75.33f, 25.33f, 0.21f, 0.0f, 86.0f, 25.33f, 0.12f, -68.66f, 75.33f, 25.33f, 0.21f, -82.66f, 13.66f, 27.33f, 0.22f, -80.0f, -33.33f, 20.0f, 0.24f, -46.5f, -63.16f, 27.0f, 0.21f, 1.0f, -82.66f, 20.0f, 0.15f, 46.5f, -63.16f, 27.0f, 0.21f, 80.0f, -33.33f, 19.33f, 0.24f, 115.66f, -63.0f, 20.0f, 0.15f, 134.0f, -10.66f, 20.0f, 0.18f, 118.66f, 55.66f, 20.0f, 0.15f, 124.33f, 98.33f, 20.0f, 0.11f, -128.0f, 98.33f, 20.0f, 0.11f, -108.0f, 55.66f, 20.0f, 0.15f, -123.33f, -10.66f, 20.0f, 0.18f, -116.0f, -63.33f, 20.0f, 0.15f}, new float[]{27.33f, -57.66f, 20.0f, 0.12f, 59.0f, -32.0f, 19.33f, 0.22f, 77.0f, 4.33f, 22.66f, 0.2f, 100.0f, 40.33f, 18.0f, 0.12f, 58.66f, 59.0f, 20.0f, 0.18f, 73.33f, 100.33f, 22.66f, 0.15f, 75.0f, 155.0f, 22.0f, 0.11f, -27.33f, -57.33f, 20.0f, 0.12f, -59.0f, -32.33f, 19.33f, 0.2f, -77.0f, 4.66f, 23.33f, 0.2f, -98.66f, 41.0f, 18.66f, 0.12f, -58.0f, 59.33f, 19.33f, 0.18f, -73.33f, 100.0f, 22.0f, 0.15f, -75.66f, 155.0f, 22.0f, 0.11f}, new float[]{-0.83f, -52.16f, 12.33f, 0.2f, 26.66f, -40.33f, 16.0f, 0.2f, 44.16f, -20.5f, 12.33f, 0.2f, 53.0f, 7.33f, 16.0f, 0.2f, 31.0f, 23.66f, 14.66f, 0.2f, 0.0f, 32.0f, 13.33f, 0.2f, -29.0f, 23.66f, 14.0f, 0.2f, -53.0f, 7.33f, 16.0f, 0.2f, -44.5f, -20.16f, 12.33f, 0.2f, -27.33f, -40.33f, 16.0f, 0.2f, 43.66f, 50.0f, 14.66f, 0.2f, -41.66f, 48.0f, 14.66f, 0.2f}, new float[]{-0.16f, -103.5f, 20.33f, 0.15f, 39.66f, -77.33f, 26.66f, 0.15f, 70.66f, -46.33f, 21.33f, 0.15f, 84.5f, -3.83f, 29.66f, 0.15f, 65.33f, 56.33f, 24.66f, 0.15f, 0.0f, 67.66f, 24.66f, 0.15f, -65.66f, 56.66f, 24.66f, 0.15f, -85.0f, -4.0f, 29.33f, 0.15f, -70.66f, -46.33f, 21.33f, 0.15f, -40.33f, -77.66f, 26.66f, 0.15f, 62.66f, -109.66f, 21.33f, 0.11f, 103.166f, -67.5f, 20.33f, 0.11f, 110.33f, 37.66f, 20.66f, 0.11f, 94.166f, 91.16f, 20.33f, 0.11f, 38.83f, 91.16f, 20.33f, 0.11f, 0.0f, 112.5f, 20.33f, 0.11f, -38.83f, 91.16f, 20.33f, 0.11f, -94.166f, 91.16f, 20.33f, 0.11f, -110.33f, 37.66f, 20.66f, 0.11f, -103.166f, -67.5f, 20.33f, 0.11f, -62.66f, -109.66f, 21.33f, 0.11f}};
        a = fArr;
        short s = 0;
        for (float[] fArr2 : fArr) {
            s = (short) Math.max((int) s, fArr2.length / 4);
        }
        b = new gxe(s, (byte) 2);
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
                    drawable.setBounds((int) (nm.M(f9) - (nm.M(f11) / 2.0f)), (int) (nm.M(f10) - (nm.M(f11) / 2.0f)), (int) ((nm.M(f11) / 2.0f) + nm.M(f9)), (int) ((nm.M(f11) / 2.0f) + nm.M(f10)));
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
        gxe gxeVar;
        if (f3 <= 0.0f) {
            return;
        }
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            gxeVar = b;
            if (i3 >= gxeVar.b) {
                break;
            }
            gxe.b(0.0f, 0.0f, width, height, i3, (float[]) gxeVar.d);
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
                gxe.b(nm.M(f8) - (nm.M(f10) / 2.0f), nm.M(f9) - (nm.M(f10) / 2.0f), (nm.M(f10) / 2.0f) + nm.M(f8), (nm.M(f10) / 2.0f) + nm.M(f9), i4, (float[]) gxeVar.c);
                gxeVar.u(i4, ro2.p(-1, (int) (255.0f * f3 * f7)));
                i2 += 4;
            } else {
                t4.c(canvas, gxeVar, fArr.length / 4, paint);
                return;
            }
        }
    }

    public static void c(Canvas canvas, an anVar, int i, float f, float f2, RectF rectF, float f3) {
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
            float O = nm.O(96.0f);
            float min = Math.min(f8, (i - O) / 2.0f);
            float C = du2.C(f, O, 2.0f, f9);
            float max = Math.max(width, O);
            float max2 = Math.max(height, O);
            float f12 = max / 2.0f;
            float f13 = min + f12;
            float f14 = max2 / 2.0f;
            float f15 = C + f14;
            float O2 = nm.O(24.0f);
            float O3 = nm.O(16.0f);
            float O4 = nm.O(12.0f);
            float O5 = nm.O(8.0f);
            float f16 = O2 * 2.0f;
            float f17 = f16 * 2.0f;
            float f18 = (f16 + f12) * (-0.5f);
            float f19 = (O3 + f14) * (-0.9396926f);
            float f20 = C - O2;
            float f21 = C + max2;
            float f22 = min - O3;
            float f23 = max2 / 4.0f;
            float f24 = (f15 - f23) - O5;
            float f25 = min + max;
            float f26 = f25 + O3;
            float f27 = f15 + f23 + O5;
            float f28 = min - f16;
            float f29 = f25 + f16;
            float f30 = f13 + f18;
            float f31 = (C - f16) + O4;
            float f32 = f13 - f18;
            float f33 = (f21 + f16) - O4;
            float f34 = f28 - O5;
            float f35 = f15 + f19;
            float f36 = f29 + O5;
            float f37 = f15 - f19;
            int i2 = 0;
            float f38 = 1.0f;
            float[] fArr = {f13, f20, 20.0f, f13, f21 + O2, 20.0f, f22, f24, 23.0f, f26, f24, 18.0f, f22, f27, 24.0f, f26 - nm.O(4.0f), f27, 24.0f, f28, f15, 19.0f, f29, f15, 19.0f, f30, f31, 17.0f, f32, f31, 17.0f, f30, f33, 20.0f, f32, f33, 20.0f, f34, f35, 20.0f, f36, f35, 19.0f, f34, f37, 21.0f, f36, f37, 18.0f, min - f17, f15, 19.0f, f25 + f17, f15, 19.0f};
            float[] fArr2 = {0.02f, 0.42f, 0.0f, 0.32f, 0.0f, 0.4f, 0.0f, 0.4f, 0.0f, 0.4f, 0.0f, 0.4f, 0.14f, 0.6f, 0.16f, 0.64f, 0.14f, 0.7f, 0.14f, 0.9f, 0.2f, 0.75f, 0.2f, 0.85f, 0.09f, 0.45f, 0.09f, 0.45f, 0.09f, 0.45f, 0.11f, 0.45f, 0.14f, 0.75f, 0.2f, 0.8f};
            int i3 = 0;
            for (int i4 = 54; i3 < i4; i4 = 54) {
                float f39 = fArr[i3];
                float f40 = fArr[i3 + 1];
                float O6 = nm.O(fArr[i3 + 2]) * 0.5f;
                float f41 = fArr2[i2];
                float f42 = fArr2[i2 + 1];
                float f43 = f38 - l2;
                if (f43 < f41) {
                    f5 = max2;
                    l = f38;
                } else {
                    f5 = max2;
                    l = f38 - Utilities.l((f43 - f41) / (f42 - f41));
                }
                float[] fArr3 = fArr;
                if (i3 == 18 || i3 == 19 || i3 == 6 || i3 == 7) {
                    l = h63.i.getInterpolation(l);
                }
                float f44 = l2;
                float f45 = f38;
                float d = g59.d(f45, f7, nm.M(12.0f), f40);
                int i5 = (l > f45 ? 1 : (l == f45 ? 0 : -1));
                if (i5 < 0) {
                    f39 = nm.V1(f10, f39, h63.i.getInterpolation(l));
                    d = nm.V1(f11, d, l);
                    O6 = nm.V1(nm.O(8.0f), O6, l);
                }
                if (d > f21 + nm.M(8.0f)) {
                    f38 = 1.0f;
                    f6 = 1.0f - Utilities.l((((d - C) - f5) - nm.M(8.0f)) / nm.M(56.0f));
                } else {
                    f38 = 1.0f;
                    f6 = 1.0f;
                }
                float l3 = (f38 - Utilities.l(srh.a(f13, f15, f39, d) / (max * 2.0f))) * f3 * 0.5f * f6;
                if (i5 < 0) {
                    l3 = nm.V1(0.0f, l3, l);
                }
                anVar.setBounds((int) (f39 - O6), (int) (d - O6), (int) (f39 + O6), (int) (d + O6));
                anVar.w = (int) (l3 * 255.0f);
                anVar.draw(canvas);
                i3 += 3;
                i2 += 2;
                f7 = f2;
                fArr = fArr3;
                max2 = f5;
                l2 = f44;
            }
        }
    }
}
