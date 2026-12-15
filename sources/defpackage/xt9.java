package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
public abstract class xt9 extends bt9 {
    public final fu9 Z;
    public final fu9 a0;
    public final fu9[] b0;
    public final boolean c0;

    public xt9(gu9 gu9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(gu9Var, rect, i);
        boolean z;
        fu9 fu9Var;
        if (alignment == Layout.Alignment.ALIGN_CENTER) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
        fu9 fu9Var2 = new fu9(gu9Var, spannableStringBuilder, this.c, alignment);
        this.Z = fu9Var2;
        if (!TextUtils.isEmpty(spannableStringBuilder2)) {
            fu9Var = new fu9(gu9Var, spannableStringBuilder2, this.c, alignment);
        } else {
            fu9Var = null;
        }
        this.a0 = fu9Var;
        this.b0 = fu9Var == null ? new fu9[]{fu9Var2} : new fu9[]{fu9Var2, fu9Var};
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int j0 = j0() + this.Z.b.getHeight() + rect.top;
        fu9 fu9Var = this.a0;
        if (fu9Var != null) {
            i = fu9Var.b.getHeight();
        } else {
            i = 0;
        }
        return j0 + i + rect.bottom;
    }

    @Override
    public final int K() {
        fu9 fu9Var = this.a0;
        if (fu9Var == null) {
            fu9Var = this.Z;
        }
        Rect rect = this.b;
        return fu9Var.q() + rect.left + rect.right;
    }

    @Override
    public final int L() {
        int i;
        Rect rect = this.b;
        int i2 = rect.left;
        int r = this.Z.r();
        fu9 fu9Var = this.a0;
        if (fu9Var != null) {
            i = fu9Var.r();
        } else {
            i = 0;
        }
        return Math.max(r, i) + i2 + rect.right;
    }

    @Override
    public final twb[] M() {
        return this.b0;
    }

    @Override
    public final void U() {
        this.Z.k(this.Y);
        fu9 fu9Var = this.a0;
        if (fu9Var != null) {
            fu9Var.k(this.Y);
        }
    }

    @Override
    public final void W() {
        this.Z.h(this.Y);
        fu9 fu9Var = this.a0;
        if (fu9Var != null) {
            fu9Var.h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        canvas.save();
        fu9 fu9Var = this.Z;
        canvas.translate(k0(fu9Var), 0.0f);
        fu9Var.d(canvas, fu9Var.T);
        canvas.restore();
        fu9 fu9Var2 = this.a0;
        if (fu9Var2 != null) {
            canvas.save();
            canvas.translate(k0(fu9Var2), j0() + fu9Var.b.getHeight());
            fu9Var2.d(canvas, fu9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        fu9 fu9Var = this.Z;
        int height = fu9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y >= 0.0f && y < height) {
            i = k0(fu9Var);
        } else {
            fu9Var = this.a0;
            if (fu9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(fu9Var);
            i2 = j0() + height;
            i = k0;
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = fu9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override
    public final Layout a() {
        return this.Z.b;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        fu9 fu9Var = this.Z;
        fu9Var.c = (k0(fu9Var) + i) - fu9Var.f;
        fu9Var.d = i2;
        fu9Var.e = i3;
        fu9 fu9Var2 = this.a0;
        if (fu9Var2 != null) {
            fu9Var2.c = (k0(fu9Var2) + i) - fu9Var2.f;
            fu9Var2.d = j0() + fu9Var.b.getHeight() + i2;
            fu9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.a0 != null) {
            return bm.M(2.0f);
        }
        return 0;
    }

    public final int k0(fu9 fu9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.c0;
        gu9 gu9Var = this.a;
        if (z) {
            M = (((gu9Var.C + gu9Var.T) - gu9Var.S) - fu9Var.r()) / 2;
            r = rect.left;
        } else if (!gu9Var.H()) {
            return 0;
        } else {
            M = (((gu9Var.C + gu9Var.T) - bm.M(14.0f)) - rect.right) - rect.left;
            r = fu9Var.r();
        }
        return M - r;
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        bt9.n(spannableStringBuilder, null, this.b0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, ts9 ts9Var) {
        fu9 fu9Var = this.Z;
        boolean o = fu9Var.o(characterStyle, ts9Var);
        Rect rect = this.b;
        if (o) {
            ts9Var.e = (k0(fu9Var) + rect.left) - fu9Var.f;
            ts9Var.f = i + rect.top;
            return true;
        }
        fu9 fu9Var2 = this.a0;
        if (fu9Var2 != null && fu9Var2.o(characterStyle, ts9Var)) {
            ts9Var.e = (k0(fu9Var2) + rect.left) - fu9Var2.f;
            int i2 = i + rect.top;
            ts9Var.f = j0() + fu9Var.b.getHeight() + i2;
            return true;
        }
        return false;
    }

    @Override
    public final boolean w() {
        return this.c0;
    }
}
