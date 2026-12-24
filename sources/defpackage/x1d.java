package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
public final class x1d {
    private final Path[] a;
    public final RectF[] b;
    public final Paint c = new Paint(1);
    public final Matrix d = new Matrix();
    public final long e = SystemClock.uptimeMillis();
    public float f;
    public float g;
    public long h;

    public x1d() {
        this.a = r1;
        this.b = r2;
        Path path = new Path();
        path.moveTo(87.7976f, 11.4416f);
        path.cubicTo(96.9988f, 20.3084f, 100.844f, 34.3302f, 102.149f, 47.9396f);
        path.cubicTo(103.453f, 61.549f, 102.08f, 74.6773f, 96.0375f, 84.85f);
        path.cubicTo(89.9262f, 95.0228f, 79.077f, 102.309f, 67.4038f, 106.02f);
        path.cubicTo(55.6619f, 109.732f, 43.1647f, 109.938f, 31.7661f, 106.158f);
        path.cubicTo(20.2989f, 102.446f, 9.99898f, 94.7478f, 4.64304f, 84.5751f);
        path.cubicTo(-0.644246f, 74.4024f, -0.918907f, 61.824f, 1.34707f, 49.7955f);
        path.cubicTo(3.61305f, 37.7669f, 8.41967f, 26.2883f, 16.8656f, 17.284f);
        path.cubicTo(25.3115f, 8.27983f, 37.4654f, 1.75005f, 50.7866f, 0.306629f);
        path.cubicTo(64.0391f, -1.1368f, 78.5963f, 2.50613f, 87.7976f, 11.4416f);
        path.close();
        Path path2 = new Path();
        Path[] pathArr = {path, path2};
        path2.moveTo(82.4463f, 12.9378f);
        path2.cubicTo(92.1931f, 20.7955f, 99.7248f, 31.5682f, 101.37f, 43.1014f);
        path2.cubicTo(102.953f, 54.6345f, 98.6489f, 66.8647f, 92.5096f, 78.5245f);
        path2.cubicTo(86.3703f, 90.121f, 78.3956f, 101.211f, 67.7627f, 105.203f);
        path2.cubicTo(57.0664f, 109.258f, 43.7752f, 106.28f, 31.56f, 101.274f);
        path2.cubicTo(19.408f, 96.3312f, 8.39532f, 89.3606f, 3.45859f, 79.5384f);
        path2.cubicTo(-1.47814f, 69.7163f, -0.338896f, 56.9791f, 2.00289f, 44.6222f);
        path2.cubicTo(4.40796f, 32.2653f, 8.01557f, 20.352f, 15.9903f, 12.1774f);
        path2.cubicTo(23.965f, 4.06618f, 36.3701f, -0.242897f, 48.5221f, 0.0105778f);
        path2.cubicTo(60.7373f, 0.264053f, 72.6994f, 5.14345f, 82.4463f, 12.9378f);
        path2.close();
        RectF[] rectFArr = {new RectF(0.0f, 0.0f, 102.6f, 108.9f), new RectF(0.0f, 0.0f, 101.7f, 107.1f)};
        Matrix matrix = new Matrix();
        float f = cn.p;
        matrix.setScale(f, f);
        for (int i = 0; i < 2; i++) {
            this.a[i].transform(matrix);
            matrix.mapRect(this.b[i]);
        }
    }

    public final void a(float f, float f2, float f3, float f4, int i, Canvas canvas) {
        double d;
        double d2;
        float f5;
        if (f4 > 0.0f) {
            float uptimeMillis = ((float) (SystemClock.uptimeMillis() - this.e)) / 1000.0f;
            float f6 = (uptimeMillis % 1.8f) / 0.9f;
            if (f6 > 1.0f) {
                f6 = 2.0f - f6;
            }
            float max = ((Math.max(0.0f, this.f) * 0.12f) + ((3.0f - (f6 * 2.0f)) * f6 * f6 * 0.06f) + 1.0f) * f3;
            Paint paint = this.c;
            paint.setColor(i);
            paint.setAlpha((int) (f4 * 51.0f));
            for (int i2 = 0; i2 < 2; i2++) {
                if (i2 == 0) {
                    d = uptimeMillis;
                    d2 = 7.0d;
                } else {
                    d = -uptimeMillis;
                    d2 = 9.0d;
                }
                float f7 = (float) (((d / d2) % 1.0d) * 360.0d);
                if (i2 == 0) {
                    f5 = 180.0f;
                } else {
                    f5 = 0.0f;
                }
                float f8 = f7 + f5;
                Matrix matrix = this.d;
                matrix.reset();
                RectF[] rectFArr = this.b;
                matrix.postTranslate((-rectFArr[i2].width()) / 2.0f, (-rectFArr[i2].height()) / 2.0f);
                matrix.postRotate(f8);
                matrix.postScale(max, max);
                matrix.postTranslate(f, (0.45f * max * cn.p) + f2);
                canvas.save();
                canvas.concat(matrix);
                canvas.drawPath(this.a[i2], paint);
                canvas.restore();
            }
        }
    }
}
