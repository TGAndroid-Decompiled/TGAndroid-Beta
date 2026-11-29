package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class zr3 {
    public final yr3 b;
    public final yr3 c;
    public long e;
    public final RenderNode a = vl1.k();
    public final Rect d = new Rect();

    public zr3(as3 as3Var) {
        boolean z = as3Var.a;
        boolean z2 = as3Var.c;
        if (z) {
            if (z2) {
                yr3 yr3Var = new yr3(as3Var, "glass", 0, true);
                this.c = yr3Var;
                yr3Var.e = (byte) 4;
                yr3Var.f = (byte) 4;
                yr3Var.d(hm.N(6.0f), y00.m());
            } else {
                yr3 yr3Var2 = new yr3(as3Var, "glass", 1, true);
                this.c = yr3Var2;
                yr3Var2.e = (byte) 4;
                yr3Var2.f = (byte) 4;
                yr3Var2.c(hm.N(6.0f));
                yr3Var2.e(y00.m());
            }
            yr3 yr3Var3 = new yr3(as3Var, "blur", 0, false);
            this.b = yr3Var3;
            yr3Var3.e = (byte) 8;
            yr3Var3.f = (byte) 8;
            yr3Var3.c(hm.N(38.34f));
        } else if (z2) {
            yr3 yr3Var4 = new yr3(as3Var, "blur", 0, false);
            this.b = yr3Var4;
            byte b = as3Var.b ? (byte) 16 : (byte) 8;
            yr3Var4.e = b;
            yr3Var4.f = b;
            yr3Var4.d(hm.N(40.0f), y00.m());
            this.c = null;
        } else {
            yr3 yr3Var5 = new yr3(as3Var, "blur", 1, false);
            this.b = yr3Var5;
            yr3Var5.e = (byte) 8;
            yr3Var5.f = (byte) 8;
            yr3Var5.c(hm.N(40.0f));
            yr3Var5.e(y00.m());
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
