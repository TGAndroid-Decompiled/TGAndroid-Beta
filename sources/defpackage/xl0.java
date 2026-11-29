package defpackage;

import android.graphics.Rect;
import android.view.View;
public final class xl0 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public xl0(on4 on4Var) {
        this.a = (byte) 1;
        this.d = on4Var;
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
                ((n1a) obj3).setProgress(yl0.m1);
                ((n1a) obj2).setProgress(yl0.n1);
                ((n1a) obj).setProgress(yl0.o1);
                return;
            default:
                Rect rect = (Rect) obj3;
                rect.set(i, i2, i3, i4);
                Rect rect2 = (Rect) obj2;
                rect2.set(i5, i6, i7, i8);
                on4 on4Var = (on4) obj;
                mn4 mn4Var = on4Var.b;
                if (mn4Var.e() && !rect.equals(rect2)) {
                    on4Var.h = true;
                    if (mn4Var.e()) {
                        on4Var.c();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public xl0(n1a n1aVar, n1a n1aVar2, n1a n1aVar3) {
        this.a = (byte) 0;
        this.b = n1aVar;
        this.c = n1aVar2;
        this.d = n1aVar3;
    }
}
