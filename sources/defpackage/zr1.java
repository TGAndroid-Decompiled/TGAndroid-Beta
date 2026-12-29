package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.e;
public final class zr1 extends v92 {
    public final byte E0 = 1;
    public final e F0;

    public zr1(je7 je7Var, Context context) {
        super(context, null, false, null);
        this.F0 = je7Var;
    }

    @Override
    public final boolean a() {
        boolean z;
        switch (this.E0) {
            case 0:
                yv1 yv1Var = (yv1) this.F0;
                if (!yv1Var.yb && !yv1Var.isInPreviewMode()) {
                    z = ((e) yv1Var).inBubbleMode;
                    if (!z && yv1Var.o0 != null && !yv1Var.L3 && ((!yv1Var.u8() || yv1Var.B4) && !faf.B(yv1Var.f))) {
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
                k2d k2dVar = yv1Var.f;
                if (k2dVar != null && k2dVar.linked_community_id != 0) {
                    yv1Var.showDialog(new uq2(yv1Var, yv1Var.f.linked_community_id, null, null));
                    return true;
                }
                bxb bxbVar = yv1Var.e;
                if (bxbVar != null && bxbVar.linked_community_id != 0) {
                    yv1Var.showDialog(new uq2(yv1Var, yv1Var.e.linked_community_id, null, null));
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
                je7 je7Var = (je7) this.F0;
                je7Var.a0.g0(je7Var.f0.getAvatarImageView().getX(), je7Var.f0.getAvatarImageView().getY(), je7Var.f0.getAvatarImageView().getWidth(), je7Var.f0.getAvatarImageView().getHeight());
                if (je7Var.c0) {
                    canvas.save();
                    canvas.scale(0.9f, 0.9f, je7Var.a0.q(), je7Var.a0.r());
                    je7Var.a0.g(canvas);
                    canvas.restore();
                }
                if (je7Var.b0) {
                    int q = (int) (je7Var.a0.q() - (yle.R0.getIntrinsicWidth() / 2));
                    int r = (int) (je7Var.a0.r() - (yle.R0.getIntrinsicHeight() / 2));
                    Drawable drawable = yle.R0;
                    drawable.setBounds(q, r, drawable.getIntrinsicWidth() + q, yle.R0.getIntrinsicHeight() + r);
                    yle.R0.draw(canvas);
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
                ((je7) this.F0).a0.H();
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
                ((je7) this.F0).a0.J();
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    public zr1(yv1 yv1Var, Context context, yv1 yv1Var2, boolean z, ule uleVar) {
        super(context, yv1Var2, z, uleVar);
        this.F0 = yv1Var;
    }
}
