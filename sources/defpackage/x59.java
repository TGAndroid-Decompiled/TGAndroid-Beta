package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
public final class x59 {
    public byte a;
    public final p71 b;
    public final go e;
    public Drawable i;
    public Drawable j;
    public qj9 k;
    public eod l;
    public wn6 r;
    public boolean s;
    public boolean t;
    public int u;
    public long w;
    public short x;
    public final a69 y;
    public final RectF c = new RectF();
    public final RectF d = new RectF();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    public final Rect h = new Rect();
    public float m = 1.0f;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public final float q = 1.0f;
    public short v = 0;

    public x59(a69 a69Var, y59 y59Var) {
        this.y = a69Var;
        this.b = new p71(a69Var);
        this.e = new go(a69Var, 0L, 250L, d93.f);
        d(0, y59Var.b, y59Var.c);
        c(qo6.M0(y59Var.a, null));
    }

    public final void a() {
        float f = this.e.f(false, 1.0f);
        if (f != 1.0f) {
            RectF rectF = this.g;
            float f2 = rectF.left;
            RectF rectF2 = this.f;
            float V1 = an.V1(f2, rectF2.left, f);
            RectF rectF3 = this.d;
            rectF3.left = V1;
            rectF3.right = an.V1(rectF.right, rectF2.right, f);
            return;
        }
        this.n = false;
        if (this.o) {
            this.p = true;
        }
    }

    public final float b() {
        boolean z = this.o;
        go goVar = this.e;
        if (z) {
            return 1.0f - goVar.f(false, 1.0f);
        }
        if (!this.n) {
            return 1.0f;
        }
        return goVar.f(false, 1.0f);
    }

    public final void c(String str) {
        eod eodVar = new eod(str, 11.0f, an.o());
        eodVar.l(3);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        eodVar.a();
        this.l = eodVar;
    }

    public final void d(int i, int i2, int i3) {
        Drawable drawable;
        Drawable drawable2 = null;
        a69 a69Var = this.y;
        if (i != 0) {
            qj9 qj9Var = new qj9(i, an.M(56.0f), an.M(56.0f), false, null);
            qj9Var.N(a69Var);
            qj9Var.start();
            this.k = qj9Var;
        } else {
            this.k = null;
        }
        if (i2 != 0) {
            drawable = a69Var.getResources().getDrawable(i2).mutate();
        } else {
            drawable = null;
        }
        this.i = drawable;
        if (i3 != 0) {
            drawable2 = a69Var.getResources().getDrawable(i3).mutate();
        }
        this.j = drawable2;
        qj9 qj9Var2 = this.k;
        Rect rect = this.h;
        if (qj9Var2 != null) {
            qj9Var2.setBounds(rect);
        }
        Drawable drawable3 = this.i;
        if (drawable3 != null) {
            drawable3.setBounds(rect);
        }
        Drawable drawable4 = this.j;
        if (drawable4 != null) {
            drawable4.setBounds(rect);
        }
    }

    public x59(a69 a69Var) {
        this.y = a69Var;
        this.b = new p71(a69Var);
        this.e = new go(a69Var, 0L, 250L, d93.f);
    }
}
