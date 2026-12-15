package defpackage;

import android.graphics.Rect;
import android.view.View;
public final class wp4 implements View.OnLayoutChangeListener {
    public final Rect a = new Rect();
    public final Rect b = new Rect();
    public final jq4 c;

    public wp4(jq4 jq4Var) {
        this.c = jq4Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Rect rect = this.a;
        rect.set(i, i2, i3, i4);
        Rect rect2 = this.b;
        rect2.set(i5, i6, i7, i8);
        jq4 jq4Var = this.c;
        hq4 hq4Var = jq4Var.b;
        if (hq4Var.e() && !rect.equals(rect2)) {
            jq4Var.h = true;
            if (hq4Var.e()) {
                jq4Var.c();
            }
        }
    }
}
