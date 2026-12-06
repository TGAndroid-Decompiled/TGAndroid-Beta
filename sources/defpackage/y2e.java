package defpackage;

import android.graphics.Path;
import android.graphics.RectF;
public abstract class y2e {
    public static RectF a;

    public static void a(Path path, RectF rectF, float f) {
        if (path == null) {
            return;
        }
        if (a == null) {
            a = new RectF();
        }
        float f2 = 2.0f * f;
        path.rewind();
        a.set(0.0f, -rectF.height(), f2, (-rectF.height()) + f2);
        path.arcTo(a, 180.0f, 90.0f);
        a.set(rectF.width() - f2, -rectF.height(), rectF.width(), (-rectF.height()) + f2);
        path.arcTo(a, 270.0f, 90.0f);
        a.set(rectF.width() - f2, -f2, rectF.width(), 0.0f);
        path.arcTo(a, 0.0f, 90.0f);
        path.quadTo(f, 0.0f, f, 0.0f);
        path.cubicTo(ul.M(7.62f), ul.M(-0.5f), ul.M(5.807f), ul.M(-1.502f), ul.M(6.02f), ul.M(-1.386f));
        path.cubicTo(ul.M(4.814f), ul.M(-0.81f), ul.M(2.706f), ul.M(-0.133f), ul.M(3.6f), ul.M(-0.44f));
        path.cubicTo(ul.M(1.004f), ul.M(-0.206f), ul.M(-0.047f), ul.M(-0.32f), ul.M(0.247f), ul.M(-0.29f));
        path.cubicTo(ul.M(-0.334f), ul.M(-1.571f), 0.0f, ul.M(-1.155f), ul.M(-0.06f), ul.M(-1.154f));
        path.cubicTo(ul.M(1.083f), ul.M(-2.123f), ul.M(1.667f), ul.M(-3.667f), ul.M(1.453f), ul.M(-3.12f));
        path.cubicTo(ul.M(2.1f), ul.M(-4.793f), ul.M(1.24f), ul.M(-6.267f), ul.M(1.67f), ul.M(-5.53f));
        float f3 = -f;
        path.quadTo(0.0f, ul.M(2.187f) + f3, 0.0f, f3);
        path.close();
        path.offset(rectF.left, rectF.bottom);
    }
}
