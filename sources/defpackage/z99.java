package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;
public class z99 extends ViewGroup.MarginLayoutParams {
    public na9 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public z99(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        na9 na9Var = this.a;
        if (na9Var == null) {
            return -1;
        }
        return na9Var.b();
    }

    public final int b() {
        na9 na9Var = this.a;
        if (na9Var == null) {
            return -1;
        }
        return na9Var.c();
    }

    public z99(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public z99(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public z99(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public z99(z99 z99Var) {
        super((ViewGroup.LayoutParams) z99Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
