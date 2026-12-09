package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
public final class yw8 {
    public byte a;
    public final e61 b;
    public final gn e;
    public Drawable i;
    public Drawable j;
    public ia9 k;
    public dtb l;
    public qg6 r;
    public boolean s;
    public boolean t;
    public int u;
    public long w;
    public short x;
    public final bx8 y;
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

    public yw8(bx8 bx8Var, zw8 zw8Var) {
        this.y = bx8Var;
        this.b = new e61(bx8Var);
        this.e = new gn(bx8Var, 0L, 250L, t63.f);
        d(0, zw8Var.b, zw8Var.c);
        c(kh6.M0(zw8Var.a, null));
    }

    public final void a() {
        float e = this.e.e(false, 1.0f);
        if (e != 1.0f) {
            RectF rectF = this.g;
            float f = rectF.left;
            RectF rectF2 = this.f;
            float U1 = bm.U1(f, rectF2.left, e);
            RectF rectF3 = this.d;
            rectF3.left = U1;
            rectF3.right = bm.U1(rectF.right, rectF2.right, e);
            return;
        }
        this.n = false;
        if (this.o) {
            this.p = true;
        }
    }

    public final float b() {
        boolean z = this.o;
        gn gnVar = this.e;
        if (z) {
            return 1.0f - gnVar.e(false, 1.0f);
        }
        if (!this.n) {
            return 1.0f;
        }
        return gnVar.e(false, 1.0f);
    }

    public final void c(String str) {
        dtb dtbVar = new dtb(str, 11.0f, bm.o());
        dtbVar.l(3);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        dtbVar.a();
        this.l = dtbVar;
    }

    public final void d(int i, int i2, int i3) {
        Drawable drawable;
        Drawable drawable2 = null;
        bx8 bx8Var = this.y;
        if (i != 0) {
            ia9 ia9Var = new ia9(i, bm.M(56.0f), bm.M(56.0f), false, null);
            ia9Var.N(bx8Var);
            ia9Var.start();
            this.k = ia9Var;
        } else {
            this.k = null;
        }
        if (i2 != 0) {
            drawable = bx8Var.getResources().getDrawable(i2).mutate();
        } else {
            drawable = null;
        }
        this.i = drawable;
        if (i3 != 0) {
            drawable2 = bx8Var.getResources().getDrawable(i3).mutate();
        }
        this.j = drawable2;
        ia9 ia9Var2 = this.k;
        Rect rect = this.h;
        if (ia9Var2 != null) {
            ia9Var2.setBounds(rect);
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

    public yw8(bx8 bx8Var) {
        this.y = bx8Var;
        this.b = new e61(bx8Var);
        this.e = new gn(bx8Var, 0L, 250L, t63.f);
    }
}
