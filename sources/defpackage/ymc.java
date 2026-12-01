package defpackage;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.view.ViewOutlineProvider;
public abstract class ymc {
    public static final xi a = new xi((byte) 20);
    public static final xi b = new xi((byte) 21);
    private static Path c;
    public static Outline d;
    public static Rect e;

    public static void a(Canvas canvas, b88 b88Var, ul7 ul7Var) {
        Path path;
        Outline outline;
        Rect rect;
        ViewOutlineProvider outlineProvider = b88Var.getOutlineProvider();
        if (!canvas.isHardwareAccelerated() && Build.VERSION.SDK_INT >= 24 && b88Var.getClipToOutline() && outlineProvider != null) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                if (c == null) {
                    c = new Path();
                    d = new Outline();
                    e = new Rect();
                }
                path = c;
                outline = d;
                rect = e;
                outline.setEmpty();
                rect.setEmpty();
            } else {
                path = new Path();
                outline = new Outline();
                rect = new Rect();
            }
            Path path2 = path;
            outlineProvider.getOutline(b88Var, outline);
            path2.rewind();
            if (!outline.isEmpty() && outline.getRect(rect)) {
                float radius = outline.getRadius();
                int i = (radius > 0.0f ? 1 : (radius == 0.0f ? 0 : -1));
                float f = rect.left;
                float f2 = rect.top;
                if (i > 0) {
                    path2.addRoundRect(f, f2, rect.right, rect.bottom, radius, radius, Path.Direction.CW);
                } else {
                    path2.addRect(f, f2, rect.right, rect.bottom, Path.Direction.CW);
                }
                int save = canvas.save();
                canvas.clipPath(path2);
                ul7Var.a(canvas);
                canvas.restoreToCount(save);
                return;
            }
            ul7Var.a(canvas);
            return;
        }
        ul7Var.a(canvas);
    }
}
