package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;
public final class wo9 extends vo9 {
    public oh2 i0;
    public a61 j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public float o0;
    public int p0;
    public final Drawable q0;
    public int r0;

    public wo9(fp9 fp9Var, Rect rect, int i, dkc dkcVar, SpannableStringBuilder spannableStringBuilder) {
        super(fp9Var, rect, i, spannableStringBuilder);
        this.q0 = c50.e(a.b, 2131230875);
        boolean z = dkcVar.collapsed;
        this.m0 = z;
        this.n0 = z;
    }

    @Override
    public final float A() {
        a61 a61Var = this.j0;
        if (a61Var != null) {
            return a61Var.a(0.01f);
        }
        return 1.0f;
    }

    @Override
    public final int J() {
        if (this.m0) {
            Rect rect = this.b;
            return (int) Math.min((this.c0.b.getPaint().getTextSize() * 1.4f * 3.0f) + rect.top + this.f0 + rect.bottom, super.J());
        }
        return super.J();
    }

    @Override
    public final void X(Canvas canvas) {
        float f;
        boolean z;
        a61 a61Var = this.j0;
        if (a61Var != null) {
            f = a61Var.a(0.01f);
        } else {
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            canvas.save();
            canvas.scale(f, f, i2 / 2.0f, J() / 2.0f);
        }
        if (this.o0 > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        int i3 = (this.p0 - this.b.bottom) - this.g0;
        canvas.save();
        canvas.clipRect(0, 0, i2, i3);
        if (z) {
            canvas.saveLayer(0.0f, 0.0f, i2, i3, null);
        }
        super.X(canvas);
        if (z) {
            if (this.i0 == null) {
                this.i0 = new oh2((byte) 20);
            }
            RectF rectF = pm.P;
            rectF.set(0.0f, i3 - pm.M(24.0f), i2, i3 + 1);
            this.i0.l(canvas, rectF, 3, this.o0);
            canvas.restore();
        }
        canvas.restore();
        fp9 fp9Var = this.a;
        int h = fp9Var.y.h();
        int i4 = this.r0;
        Drawable drawable = this.q0;
        if (h != i4) {
            int h2 = fp9Var.y.h();
            this.r0 = h2;
            drawable.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
        }
        ct3.e(this.q0, fp9Var.C - pm.M(24.0f), pm.M(8.0f) + ((i3 - pm.M(16.0f)) - pm.M(2.0f)), pm.M(16.0f), pm.M(16.0f), 17);
        canvas.save();
        canvas.rotate(pm.Y1(this.o0, 180, 0), drawable.getBounds().exactCenterX(), drawable.getBounds().exactCenterY());
        drawable.draw(canvas);
        canvas.restore();
        if (i != 0) {
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        if (this.l0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.l0 = false;
            }
            return super.Z(motionEvent);
        }
        fp9 fp9Var = this.a;
        if (actionMasked == 0) {
            boolean Z = super.Z(motionEvent);
            this.l0 = Z;
            if (!Z) {
                this.k0 = true;
                a61 a61Var = this.j0;
                if (a61Var == null && (view = fp9Var.Q) != null) {
                    a61Var = new a61(view);
                    this.j0 = a61Var;
                }
                if (a61Var != null) {
                    a61Var.c(true);
                    return true;
                }
            }
        } else if (actionMasked == 1) {
            if (!this.k0) {
                return false;
            }
            this.k0 = false;
            a61 a61Var2 = this.j0;
            if (a61Var2 != null) {
                a61Var2.c(false);
            }
            View view2 = fp9Var.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            fp9Var.W();
            this.m0 = !this.m0;
            fp9Var.u = true;
            fp9Var.P();
            View view3 = fp9Var.Q;
            if (view3 != null) {
                view3.invalidate();
            }
            hc2 hc2Var = fp9Var.E;
            ac2 ac2Var = fp9Var.F;
            if (hc2Var != null && ac2Var != null) {
                ac2Var.r1(hc2Var, true, true);
            }
        } else {
            if (actionMasked == 3) {
                this.k0 = false;
                a61 a61Var3 = this.j0;
                if (a61Var3 != null) {
                    a61Var3.c(false);
                }
            }
            return this.k0;
        }
        return true;
    }

    @Override
    public final void e0() {
        super.e0();
        this.n0 = this.m0;
    }
}
