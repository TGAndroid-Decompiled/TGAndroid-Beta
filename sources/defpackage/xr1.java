package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.e;
public final class xr1 extends u92 {
    public final byte E0 = 1;
    public final e F0;

    public xr1(dd7 dd7Var, Context context) {
        super(context, null, false, null);
        this.F0 = dd7Var;
    }

    @Override
    public final boolean a() {
        boolean z;
        switch (this.E0) {
            case 0:
                yv1 yv1Var = (yv1) this.F0;
                if (!yv1Var.yb && !yv1Var.isInPreviewMode()) {
                    z = ((e) yv1Var).inBubbleMode;
                    if (!z && yv1Var.o0 != null && !yv1Var.L3 && ((!yv1Var.u8() || yv1Var.B4) && !n6f.B(yv1Var.f))) {
                        return true;
                    }
                }
                return false;
            default:
                return super.a();
        }
    }

    @Override
    public final boolean d() {
        switch (this.E0) {
            case 0:
                yv1 yv1Var = (yv1) this.F0;
                qzc qzcVar = yv1Var.f;
                if (qzcVar != null && qzcVar.linked_community_id != 0) {
                    yv1Var.showDialog(new tq2(yv1Var, yv1Var.f.linked_community_id, null, null));
                    return true;
                }
                tub tubVar = yv1Var.e;
                if (tubVar != null && tubVar.linked_community_id != 0) {
                    yv1Var.showDialog(new tq2(yv1Var, yv1Var.e.linked_community_id, null, null));
                    return true;
                }
                return false;
            default:
                return super.d();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.E0) {
            case 1:
                super.dispatchDraw(canvas);
                dd7 dd7Var = (dd7) this.F0;
                dd7Var.a0.g0(dd7Var.f0.getAvatarImageView().getX(), dd7Var.f0.getAvatarImageView().getY(), dd7Var.f0.getAvatarImageView().getWidth(), dd7Var.f0.getAvatarImageView().getHeight());
                if (dd7Var.c0) {
                    canvas.save();
                    canvas.scale(0.9f, 0.9f, dd7Var.a0.q(), dd7Var.a0.r());
                    dd7Var.a0.g(canvas);
                    canvas.restore();
                }
                if (dd7Var.b0) {
                    int q = (int) (dd7Var.a0.q() - (aje.R0.getIntrinsicWidth() / 2));
                    int r = (int) (dd7Var.a0.r() - (aje.R0.getIntrinsicHeight() / 2));
                    Drawable drawable = aje.R0;
                    drawable.setBounds(q, r, drawable.getIntrinsicWidth() + q, aje.R0.getIntrinsicHeight() + r);
                    aje.R0.draw(canvas);
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void f() {
        String str;
        switch (this.E0) {
            case 0:
                yv1 yv1Var = (yv1) this.F0;
                if (yv1Var.t8()) {
                    str = "";
                } else {
                    str = null;
                }
                yv1Var.Ma(str);
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean o() {
        switch (this.E0) {
            case 0:
                if (((yv1) this.F0).k4 == 3) {
                    return true;
                }
                return false;
            default:
                return super.o();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.E0) {
            case 1:
                super.onAttachedToWindow();
                ((dd7) this.F0).a0.H();
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.E0) {
            case 1:
                super.onDetachedFromWindow();
                ((dd7) this.F0).a0.J();
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    public xr1(yv1 yv1Var, Context context, yv1 yv1Var2, boolean z, wie wieVar) {
        super(context, yv1Var2, z, wieVar);
        this.F0 = yv1Var;
    }
}
