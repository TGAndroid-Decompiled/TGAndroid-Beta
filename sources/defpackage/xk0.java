package defpackage;

import android.graphics.Rect;
import android.view.View;
public final class xk0 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public xk0(nn4 nn4Var) {
        this.a = (byte) 1;
        this.d = nn4Var;
        this.b = new Rect();
        this.c = new Rect();
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((m2a) obj3).setProgress(yk0.m1);
                ((m2a) obj2).setProgress(yk0.n1);
                ((m2a) obj).setProgress(yk0.o1);
                return;
            default:
                Rect rect = (Rect) obj3;
                rect.set(i, i2, i3, i4);
                Rect rect2 = (Rect) obj2;
                rect2.set(i5, i6, i7, i8);
                nn4 nn4Var = (nn4) obj;
                ln4 ln4Var = nn4Var.b;
                if (ln4Var.e() && !rect.equals(rect2)) {
                    nn4Var.h = true;
                    if (ln4Var.e()) {
                        nn4Var.c();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public xk0(m2a m2aVar, m2a m2aVar2, m2a m2aVar3) {
        this.a = (byte) 0;
        this.b = m2aVar;
        this.c = m2aVar2;
        this.d = m2aVar3;
    }
}
