package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class yn9 extends sn9 {
    public final TL_iv.pageBlockDetails Z;
    public final vo9 a0;
    public final vo9[] b0;
    public final AnimatedArrowDrawable c0;
    public final Paint d0;
    public w41 e0;
    public boolean f0;
    public float g0;
    public float h0;

    public yn9(wo9 wo9Var, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(wo9Var, rect, i);
        int i2;
        float f;
        this.d0 = new Paint(1);
        this.Z = pageblockdetails;
        vo9 vo9Var = new vo9(wo9Var, spannableStringBuilder, b00.d(16.0f, this.c - hl.M(53.0f), 0));
        this.a0 = vo9Var;
        this.b0 = new vo9[]{vo9Var};
        if (wo9Var.D()) {
            i2 = xrb.vl;
        } else {
            i2 = xrb.ul;
        }
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(xrb.v0(i2, wo9Var.D));
        this.c0 = animatedArrowDrawable;
        if (pageblockdetails.open) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        animatedArrowDrawable.setAnimationProgress(f);
    }

    @Override
    public final void C(int i, Rect rect) {
        Rect rect2 = this.b;
        int i2 = ((int) this.P) + rect2.top;
        int i3 = rect2.left;
        wo9 wo9Var = this.a;
        rect.set(i3 - wo9Var.S, i2, (wo9Var.C + wo9Var.T) - rect2.right, j0() + i2);
    }

    @Override
    public final int D() {
        return 1;
    }

    @Override
    public final CharSequence E() {
        int i;
        if (this.Z.open) {
            i = 2131754878;
        } else {
            i = 2131754888;
        }
        return xd6.M0(i, null);
    }

    @Override
    public final CharSequence F(int i) {
        CharSequence charSequence;
        int i2;
        CharSequence concat;
        StaticLayout staticLayout = this.a0.b;
        if (staticLayout != null) {
            charSequence = sn9.i0(staticLayout.getText());
        } else {
            charSequence = null;
        }
        String M0 = xd6.M0(2131753972, null);
        if (this.Z.open) {
            i2 = 2131754878;
        } else {
            i2 = 2131754888;
        }
        String M02 = xd6.M0(i2, null);
        if (TextUtils.isEmpty(charSequence)) {
            concat = "";
        } else {
            concat = TextUtils.concat(", ", charSequence);
        }
        return TextUtils.concat(M0, ", ", M02, concat);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return j0() + rect.top + rect.bottom;
    }

    @Override
    public final int K() {
        return L();
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        int i = rect.left;
        int r = this.a0.r();
        return hl.M(16.0f) + r + hl.M(53.0f) + i + rect.right;
    }

    @Override
    public final iqb[] N() {
        return this.b0;
    }

    @Override
    public final void U() {
        this.a0.k(this.Y);
    }

    @Override
    public final boolean V(int i, View view) {
        k0();
        return true;
    }

    @Override
    public final void W() {
        this.a0.h(this.Y);
    }

    @Override
    public final void X(Canvas canvas) {
        float f;
        int i;
        int i2;
        w41 w41Var = this.e0;
        if (w41Var != null) {
            f = w41Var.a(0.02f);
        } else {
            f = 1.0f;
        }
        wo9 wo9Var = this.a;
        float f2 = -wo9Var.S;
        int i3 = wo9Var.C + wo9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i4 != 0) {
            canvas.save();
            canvas.scale(f, f, (f2 + f3) / 2.0f, j0() / 2.0f);
        }
        if (wo9Var.D()) {
            i = xrb.vl;
        } else {
            i = xrb.ul;
        }
        int v0 = xrb.v0(i, wo9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.c0;
        animatedArrowDrawable.a.setColor(v0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(hl.O(22.6f) + f2, hl.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(hl.M(53.0f) + f2, hl.M(14.0f));
        vo9 vo9Var = this.a0;
        vo9Var.d(canvas, vo9Var.T);
        canvas.restore();
        if (i4 != 0) {
            canvas.restore();
        }
        if (!this.Z.open && !wo9Var.s) {
            if (wo9Var.D()) {
                i2 = xrb.xl;
            } else {
                i2 = xrb.wl;
            }
            int v02 = xrb.v0(i2, wo9Var.D);
            Paint paint = this.d0;
            paint.setColor(v02);
            canvas.drawRect(f2, j0() - 1.0f, f3, j0(), paint);
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        wo9 wo9Var = this.a;
        if (actionMasked == 0) {
            this.f0 = true;
            w41 w41Var = this.e0;
            if (w41Var == null && (view = wo9Var.Q) != null) {
                w41Var = new w41(view);
                this.e0 = w41Var;
            }
            if (w41Var != null) {
                w41Var.c(true);
            }
            return true;
        } else if (actionMasked == 1) {
            if (!this.f0) {
                return false;
            }
            this.f0 = false;
            w41 w41Var2 = this.e0;
            if (w41Var2 != null) {
                w41Var2.c(false);
            }
            View view2 = wo9Var.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            k0();
            return true;
        } else {
            if (actionMasked == 3) {
                this.f0 = false;
                w41 w41Var3 = this.e0;
                if (w41Var3 != null) {
                    w41Var3.c(false);
                }
            }
            return this.f0;
        }
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        int i4 = i - this.a.S;
        vo9 vo9Var = this.a0;
        vo9Var.c = (hl.M(53.0f) + i4) - vo9Var.f;
        vo9Var.d = hl.M(14.0f) + i2;
        vo9Var.e = i3;
    }

    public final int j0() {
        return uv6.e(12.66f, this.a0.b.getHeight() + hl.M(14.0f), hl.M(27.82f));
    }

    public final void k0() {
        float f;
        wo9 wo9Var = this.a;
        wo9Var.W();
        TL_iv.pageBlockDetails pageblockdetails = this.Z;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        if (!z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.c0.a(f);
        wo9Var.s = true;
        wo9Var.P();
        View view = wo9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        fc2 fc2Var = wo9Var.E;
        zb2 zb2Var = wo9Var.F;
        if (fc2Var != null && zb2Var != null) {
            zb2Var.r1(fc2Var, true, true);
        }
    }

    @Override
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        sn9.n(spannableStringBuilder, this.a0, this.b0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, kn9 kn9Var) {
        vo9 vo9Var = this.a0;
        if (vo9Var.o(characterStyle, kn9Var)) {
            Rect rect = this.b;
            kn9Var.e = (hl.M(53.0f) + (rect.left - this.a.S)) - vo9Var.f;
            kn9Var.f = hl.M(14.0f) + i + rect.top;
            return true;
        }
        return false;
    }
}
