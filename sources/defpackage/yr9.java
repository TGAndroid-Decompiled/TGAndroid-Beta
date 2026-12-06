package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
public abstract class yr9 extends cr9 {
    public final fs9 Z;
    public final fs9 a0;
    public final fs9[] b0;
    public final boolean c0;

    public yr9(gs9 gs9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(gs9Var, rect, i);
        boolean z;
        fs9 fs9Var;
        if (alignment == Layout.Alignment.ALIGN_CENTER) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
        fs9 fs9Var2 = new fs9(gs9Var, spannableStringBuilder, this.c, alignment);
        this.Z = fs9Var2;
        if (!TextUtils.isEmpty(spannableStringBuilder2)) {
            fs9Var = new fs9(gs9Var, spannableStringBuilder2, this.c, alignment);
        } else {
            fs9Var = null;
        }
        this.a0 = fs9Var;
        this.b0 = fs9Var == null ? new fs9[]{fs9Var2} : new fs9[]{fs9Var2, fs9Var};
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int j0 = j0() + this.Z.b.getHeight() + rect.top;
        fs9 fs9Var = this.a0;
        if (fs9Var != null) {
            i = fs9Var.b.getHeight();
        } else {
            i = 0;
        }
        return j0 + i + rect.bottom;
    }

    @Override
    public final int K() {
        fs9 fs9Var = this.a0;
        if (fs9Var == null) {
            fs9Var = this.Z;
        }
        Rect rect = this.b;
        return fs9Var.q() + rect.left + rect.right;
    }

    @Override
    public final int L() {
        int i;
        Rect rect = this.b;
        int i2 = rect.left;
        int r = this.Z.r();
        fs9 fs9Var = this.a0;
        if (fs9Var != null) {
            i = fs9Var.r();
        } else {
            i = 0;
        }
        return Math.max(r, i) + i2 + rect.right;
    }

    @Override
    public final dub[] M() {
        return this.b0;
    }

    @Override
    public final void U() {
        this.Z.k(this.Y);
        fs9 fs9Var = this.a0;
        if (fs9Var != null) {
            fs9Var.k(this.Y);
        }
    }

    @Override
    public final void W() {
        this.Z.h(this.Y);
        fs9 fs9Var = this.a0;
        if (fs9Var != null) {
            fs9Var.h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        canvas.save();
        fs9 fs9Var = this.Z;
        canvas.translate(k0(fs9Var), 0.0f);
        fs9Var.d(canvas, fs9Var.T);
        canvas.restore();
        fs9 fs9Var2 = this.a0;
        if (fs9Var2 != null) {
            canvas.save();
            canvas.translate(k0(fs9Var2), j0() + fs9Var.b.getHeight());
            fs9Var2.d(canvas, fs9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        fs9 fs9Var = this.Z;
        int height = fs9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y >= 0.0f && y < height) {
            i = k0(fs9Var);
        } else {
            fs9Var = this.a0;
            if (fs9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(fs9Var);
            i2 = j0() + height;
            i = k0;
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = fs9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override
    public final Layout a() {
        return this.Z.b;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        fs9 fs9Var = this.Z;
        fs9Var.c = (k0(fs9Var) + i) - fs9Var.f;
        fs9Var.d = i2;
        fs9Var.e = i3;
        fs9 fs9Var2 = this.a0;
        if (fs9Var2 != null) {
            fs9Var2.c = (k0(fs9Var2) + i) - fs9Var2.f;
            fs9Var2.d = j0() + fs9Var.b.getHeight() + i2;
            fs9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.a0 != null) {
            return ul.M(2.0f);
        }
        return 0;
    }

    public final int k0(fs9 fs9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.c0;
        gs9 gs9Var = this.a;
        if (z) {
            M = (((gs9Var.C + gs9Var.T) - gs9Var.S) - fs9Var.r()) / 2;
            r = rect.left;
        } else if (!gs9Var.H()) {
            return 0;
        } else {
            M = (((gs9Var.C + gs9Var.T) - ul.M(14.0f)) - rect.right) - rect.left;
            r = fs9Var.r();
        }
        return M - r;
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        cr9.n(spannableStringBuilder, null, this.b0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, uq9 uq9Var) {
        fs9 fs9Var = this.Z;
        boolean o = fs9Var.o(characterStyle, uq9Var);
        Rect rect = this.b;
        if (o) {
            uq9Var.e = (k0(fs9Var) + rect.left) - fs9Var.f;
            uq9Var.f = i + rect.top;
            return true;
        }
        fs9 fs9Var2 = this.a0;
        if (fs9Var2 != null && fs9Var2.o(characterStyle, uq9Var)) {
            uq9Var.e = (k0(fs9Var2) + rect.left) - fs9Var2.f;
            int i2 = i + rect.top;
            uq9Var.f = j0() + fs9Var.b.getHeight() + i2;
            return true;
        }
        return false;
    }

    @Override
    public final boolean w() {
        return this.c0;
    }
}
