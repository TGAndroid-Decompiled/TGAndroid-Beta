package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class zs3 {
    public final ys3 b;
    public final ys3 c;
    public long e;
    public final RenderNode a = cm1.k();
    public final Rect d = new Rect();

    public zs3(at3 at3Var) {
        boolean z = at3Var.a;
        boolean z2 = at3Var.c;
        if (z) {
            if (z2) {
                ys3 ys3Var = new ys3(at3Var, "glass", 0, true);
                this.c = ys3Var;
                ys3Var.e = (byte) 4;
                ys3Var.f = (byte) 4;
                ys3Var.d(ul.O(6.0f), az.o());
            } else {
                ys3 ys3Var2 = new ys3(at3Var, "glass", 1, true);
                this.c = ys3Var2;
                ys3Var2.e = (byte) 4;
                ys3Var2.f = (byte) 4;
                ys3Var2.c(ul.O(6.0f));
                ys3Var2.e(az.o());
            }
            ys3 ys3Var3 = new ys3(at3Var, "blur", 0, false);
            this.b = ys3Var3;
            ys3Var3.e = (byte) 8;
            ys3Var3.f = (byte) 8;
            ys3Var3.c(ul.O(38.34f));
        } else if (z2) {
            ys3 ys3Var4 = new ys3(at3Var, "blur", 0, false);
            this.b = ys3Var4;
            byte b = at3Var.b ? (byte) 16 : (byte) 8;
            ys3Var4.e = b;
            ys3Var4.f = b;
            ys3Var4.d(ul.O(40.0f), az.o());
            this.c = null;
        } else {
            ys3 ys3Var5 = new ys3(at3Var, "blur", 1, false);
            this.b = ys3Var5;
            ys3Var5.e = (byte) 8;
            ys3Var5.f = (byte) 8;
            ys3Var5.c(ul.O(40.0f));
            ys3Var5.e(az.o());
            this.c = null;
        }
    }

    public final void a(RectF rectF) {
        float f = rectF.left;
        int round = Math.round(f - (f % 16.0f));
        Rect rect = this.d;
        rect.left = round;
        float f2 = rectF.top;
        rect.top = Math.round(f2 - (f2 % 16.0f));
        float f3 = rectF.right;
        rect.right = Math.round((16.0f - (f3 % 16.0f)) + f3);
        float f4 = rectF.bottom;
        rect.bottom = Math.round((16.0f - (f4 % 16.0f)) + f4);
    }
}
