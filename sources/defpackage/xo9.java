package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
public abstract class xo9 extends bo9 {
    public final ep9 c0;
    public final ep9 d0;
    public final ep9[] e0;
    public final boolean f0;

    public xo9(fp9 fp9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(fp9Var, rect, i);
        boolean z;
        ep9 ep9Var;
        if (alignment == Layout.Alignment.ALIGN_CENTER) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        ep9 ep9Var2 = new ep9(fp9Var, spannableStringBuilder, this.c, alignment);
        this.c0 = ep9Var2;
        if (!TextUtils.isEmpty(spannableStringBuilder2)) {
            ep9Var = new ep9(fp9Var, spannableStringBuilder2, this.c, alignment);
        } else {
            ep9Var = null;
        }
        this.d0 = ep9Var;
        this.e0 = ep9Var == null ? new ep9[]{ep9Var2} : new ep9[]{ep9Var2, ep9Var};
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int j0 = j0() + this.c0.b.getHeight() + rect.top;
        ep9 ep9Var = this.d0;
        if (ep9Var != null) {
            i = ep9Var.b.getHeight();
        } else {
            i = 0;
        }
        return j0 + i + rect.bottom;
    }

    @Override
    public final int K() {
        ep9 ep9Var = this.d0;
        if (ep9Var == null) {
            ep9Var = this.c0;
        }
        Rect rect = this.b;
        return ep9Var.q() + rect.left + rect.right;
    }

    @Override
    public final int L() {
        int i;
        Rect rect = this.b;
        int i2 = rect.left;
        int r = this.c0.r();
        ep9 ep9Var = this.d0;
        if (ep9Var != null) {
            i = ep9Var.r();
        } else {
            i = 0;
        }
        return Math.max(r, i) + i2 + rect.right;
    }

    @Override
    public final kte[] M() {
        return this.e0;
    }

    @Override
    public final void U() {
        this.c0.k(this.b0);
        ep9 ep9Var = this.d0;
        if (ep9Var != null) {
            ep9Var.k(this.b0);
        }
    }

    @Override
    public final void W() {
        this.c0.h(this.b0);
        ep9 ep9Var = this.d0;
        if (ep9Var != null) {
            ep9Var.h(this.b0);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        canvas.save();
        ep9 ep9Var = this.c0;
        canvas.translate(k0(ep9Var), 0.0f);
        ep9Var.d(canvas, ep9Var.W);
        canvas.restore();
        ep9 ep9Var2 = this.d0;
        if (ep9Var2 != null) {
            canvas.save();
            canvas.translate(k0(ep9Var2), j0() + ep9Var.b.getHeight());
            ep9Var2.d(canvas, ep9Var2.W);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        ep9 ep9Var = this.c0;
        int height = ep9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y >= 0.0f && y < height) {
            i = k0(ep9Var);
        } else {
            ep9Var = this.d0;
            if (ep9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(ep9Var);
            i2 = j0() + height;
            i = k0;
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = ep9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override
    public final Layout a() {
        return this.c0.b;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        ep9 ep9Var = this.c0;
        ep9Var.c = (k0(ep9Var) + i) - ep9Var.f;
        ep9Var.d = i2;
        ep9Var.e = i3;
        ep9 ep9Var2 = this.d0;
        if (ep9Var2 != null) {
            ep9Var2.c = (k0(ep9Var2) + i) - ep9Var2.f;
            ep9Var2.d = j0() + ep9Var.b.getHeight() + i2;
            ep9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.d0 != null) {
            return pm.M(2.0f);
        }
        return 0;
    }

    public final int k0(ep9 ep9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.f0;
        fp9 fp9Var = this.a;
        if (z) {
            M = (((fp9Var.C + fp9Var.T) - fp9Var.S) - ep9Var.r()) / 2;
            r = rect.left;
        } else if (!fp9Var.H()) {
            return 0;
        } else {
            M = (((fp9Var.C + fp9Var.T) - pm.M(14.0f)) - rect.right) - rect.left;
            r = ep9Var.r();
        }
        return M - r;
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        bo9.n(spannableStringBuilder, null, this.e0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, un9 un9Var) {
        ep9 ep9Var = this.c0;
        boolean o = ep9Var.o(characterStyle, un9Var);
        Rect rect = this.b;
        if (o) {
            un9Var.e = (k0(ep9Var) + rect.left) - ep9Var.f;
            un9Var.f = i + rect.top;
            return true;
        }
        ep9 ep9Var2 = this.d0;
        if (ep9Var2 != null && ep9Var2.o(characterStyle, un9Var)) {
            un9Var.e = (k0(ep9Var2) + rect.left) - ep9Var2.f;
            int i2 = i + rect.top;
            un9Var.f = j0() + ep9Var.b.getHeight() + i2;
            return true;
        }
        return false;
    }

    @Override
    public final boolean w() {
        return this.f0;
    }
}
