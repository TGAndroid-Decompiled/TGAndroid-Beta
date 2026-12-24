package defpackage;

import android.graphics.Path;
import android.graphics.RectF;
public abstract class xie {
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
        path.cubicTo(cn.M(7.62f), cn.M(-0.5f), cn.M(5.807f), cn.M(-1.502f), cn.M(6.02f), cn.M(-1.386f));
        path.cubicTo(cn.M(4.814f), cn.M(-0.81f), cn.M(2.706f), cn.M(-0.133f), cn.M(3.6f), cn.M(-0.44f));
        path.cubicTo(cn.M(1.004f), cn.M(-0.206f), cn.M(-0.047f), cn.M(-0.32f), cn.M(0.247f), cn.M(-0.29f));
        path.cubicTo(cn.M(-0.334f), cn.M(-1.571f), 0.0f, cn.M(-1.155f), cn.M(-0.06f), cn.M(-1.154f));
        path.cubicTo(cn.M(1.083f), cn.M(-2.123f), cn.M(1.667f), cn.M(-3.667f), cn.M(1.453f), cn.M(-3.12f));
        path.cubicTo(cn.M(2.1f), cn.M(-4.793f), cn.M(1.24f), cn.M(-6.267f), cn.M(1.67f), cn.M(-5.53f));
        float f3 = -f;
        path.quadTo(0.0f, cn.M(2.187f) + f3, 0.0f, f3);
        path.close();
        path.offset(rectF.left, rectF.bottom);
    }
}
