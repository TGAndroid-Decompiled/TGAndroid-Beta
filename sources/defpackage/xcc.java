package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class xcc extends View {
    public final u89 a;
    public final un b;
    public final Paint c;
    public final Paint d;
    public final u51 e;
    public boolean f;
    public final um h;

    public xcc(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.e = new u51(this);
        j63 j63Var = j63.h;
        this.h = new um(this, 0L, 240L, j63Var);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pl.O(2.66f));
        paint.setShadowLayer(pl.O(3.0f), 0.0f, pl.M(1.66f), 805306368);
        paint2.setColor(855638016);
        u89 u89Var = new u89(2131624043, pl.M(48.0f), pl.M(48.0f), true, null);
        this.a = u89Var;
        u89Var.N(this);
        u89Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        u89Var.h = true;
        u89Var.L(0);
        u89Var.F(true);
        u89Var.start();
        un unVar = new un(true, true, false);
        this.b = unVar;
        unVar.n(0.3f, 250L, j63Var);
        unVar.N = pl.q.x;
        unVar.w(pl.M(14.0f));
        unVar.u(-1);
        unVar.s(pl.O(1.33f), pl.M(1.0f), 1073741824);
        unVar.t(ag6.M0(2131743541, null), true, true);
        unVar.b = 17;
    }

    public final void a(boolean z, boolean z2) {
        int i;
        this.e.c(z);
        if (!z && !z2) {
            i = 2131743541;
        } else {
            i = 2131743540;
        }
        boolean z3 = true;
        this.b.t(ag6.M0(i, null), true, true);
        int i2 = 0;
        if (!z || z2) {
            z3 = false;
        }
        this.f = z3;
        u89 u89Var = this.a;
        if (z3) {
            if (u89Var.b0 > 34) {
                u89Var.J(0, false, false);
            }
            u89Var.L(33);
            u89Var.start();
        } else {
            if (z2) {
                i2 = 66;
            }
            u89Var.L(i2);
            u89Var.start();
        }
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M = pl.M(30.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float d = (this.h.d(this.f) * pl.M(3.0f)) + M;
        canvas.drawCircle(width, height, d, this.d);
        canvas.drawCircle(width, height, d, this.c);
        float M2 = pl.M(48.0f) / 2.0f;
        u89 u89Var = this.a;
        u89Var.setBounds((int) (width - M2), (int) (height - M2), (int) (width + M2), (int) (M2 + height));
        u89Var.draw(canvas);
        int width2 = getWidth();
        int height2 = getHeight();
        un unVar = this.b;
        unVar.setBounds(0, (int) (height + M + pl.M(7.0f)), width2, height2);
        unVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(i, pl.M(120.0f));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.b && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
