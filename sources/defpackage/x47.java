package defpackage;

import android.graphics.Path;
import android.graphics.Rect;
public final class x47 {
    Path a = new Path();
    public final Rect b = new Rect();
    public boolean c;
    public boolean d;

    public final boolean a(Rect rect, boolean z, boolean z2) {
        boolean z3;
        Rect rect2 = this.b;
        if (!rect2.isEmpty() && rect2.top == rect.top && rect2.bottom == rect.bottom && rect2.right == rect.right && rect2.left == rect.left && this.c == z2 && this.d == z && z2 && z) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.c = z2;
        this.d = z;
        rect2.set(rect);
        return z3;
    }
}
