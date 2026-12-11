package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class xd8 {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Drawable d;
    public final Drawable e;
    public final ColorDrawable f;
    public final dq g = new dq((byte) 1);
    public final RectF h = new RectF();
    public final RectF i = new RectF();
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public final Paint l = new Paint();
    public final Drawable m;
    public final Drawable n;
    public final Drawable o;
    public final Drawable p;
    public final Drawable q;
    public final Drawable r;
    public final Drawable s;
    public final z99 t;
    public final z99 u;

    public xd8(Context context) {
        this.m = context.getDrawable(2131231765);
        this.o = context.getDrawable(2131231751);
        this.n = context.getDrawable(2131231762);
        Drawable drawable = context.getDrawable(2131231752);
        this.p = drawable;
        drawable.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
        this.q = context.getDrawable(2131231757);
        this.r = context.getDrawable(2131231904);
        this.s = context.getDrawable(2131232118);
        this.u = new z99(2131624090, am.M(28.0f), am.M(28.0f), true, null);
        z99 z99Var = new z99(2131624090, am.M(28.0f), am.M(28.0f), true, null);
        this.t = z99Var;
        z99Var.J(20, false, true);
        z99Var.stop();
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(1442840575);
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint2.setColor(-1);
        int o = vo2.o(-16777216, 102);
        this.d = context.getDrawable(2131232749);
        this.e = context.getDrawable(2131232748);
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setColor(o);
        this.f = new ColorDrawable(vo2.f(0.1f, -16777216, -1));
    }

    public final void a(boolean z, boolean z2) {
        int i;
        int i2 = 20;
        z99 z99Var = this.u;
        if (!z2) {
            if (z) {
                i = 20;
            } else {
                i = 0;
            }
            z99Var.J(i, false, false);
            if (!z) {
                i2 = 0;
            }
            z99Var.L(i2);
        } else if (z) {
            if (z99Var.b0 > 20) {
                z99Var.J(0, false, false);
            }
            z99Var.L(20);
            z99Var.start();
        } else {
            int i3 = z99Var.b0;
            if (i3 != 0 && i3 < 43) {
                z99Var.L(43);
                z99Var.start();
            }
        }
    }
}
