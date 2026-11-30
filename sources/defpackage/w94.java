package defpackage;

import android.graphics.RectF;
import android.view.View;
public abstract class w94 extends View implements fv5 {
    public static void c(float f, RectF rectF, RectF rectF2, RectF rectF3) {
        rectF.set(gl.S1(rectF2.left, rectF3.left, f), gl.S1(rectF2.top, rectF3.top, f), gl.S1(rectF2.right, rectF3.right, f), gl.S1(rectF2.bottom, rectF3.bottom, f));
    }

    public abstract gxe a();

    public abstract float b();

    public abstract void d(float f);
}
