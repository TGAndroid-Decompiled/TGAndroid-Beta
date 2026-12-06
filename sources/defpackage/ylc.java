package defpackage;

import android.graphics.Point;
import android.view.View;
public final class ylc implements View.OnLayoutChangeListener {
    public Boolean a;
    public boolean b;
    public final ou9 c;

    public ylc(ou9 ou9Var, View view) {
        this.c = ou9Var;
        jxa jxaVar = new jxa((Object) view, (yn4) jxa.p, 0.0f);
        ou9Var.c = jxaVar;
        jxaVar.m.a(1.0f);
        ((jxa) ou9Var.c).m.b(350.0f);
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        Point point = ul.q;
        if (point.x > point.y) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.a;
        if (bool == null || bool.booleanValue() != z) {
            this.a = Boolean.valueOf(z);
            this.b = true;
        }
        if (i6 != 0 && i6 != i2 && !this.b) {
            ou9 ou9Var = this.c;
            ((jxa) ou9Var.c).d();
            if (view.getVisibility() != 0) {
                view.setTranslationY(0.0f);
                return;
            }
            ((jxa) ou9Var.c).m.i = 0.0d;
            view.setTranslationY((i6 - i2) + 0.0f);
            ((jxa) ou9Var.c).h();
            return;
        }
        this.b = false;
    }
}
