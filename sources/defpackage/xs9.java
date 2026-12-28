package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
public abstract class xs9 extends bs9 {
    public final et9 c0;
    public final et9 d0;
    public final et9[] e0;
    public final boolean f0;

    public xs9(ft9 ft9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(ft9Var, rect, i);
        boolean z;
        et9 et9Var;
        if (alignment == Layout.Alignment.ALIGN_CENTER) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        et9 et9Var2 = new et9(ft9Var, spannableStringBuilder, this.c, alignment);
        this.c0 = et9Var2;
        if (!TextUtils.isEmpty(spannableStringBuilder2)) {
            et9Var = new et9(ft9Var, spannableStringBuilder2, this.c, alignment);
        } else {
            et9Var = null;
        }
        this.d0 = et9Var;
        this.e0 = et9Var == null ? new et9[]{et9Var2} : new et9[]{et9Var2, et9Var};
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int j0 = j0() + this.c0.b.getHeight() + rect.top;
        et9 et9Var = this.d0;
        if (et9Var != null) {
            i = et9Var.b.getHeight();
        } else {
            i = 0;
        }
        return j0 + i + rect.bottom;
    }

    @Override
    public final int K() {
        et9 et9Var = this.d0;
        if (et9Var == null) {
            et9Var = this.c0;
        }
        Rect rect = this.b;
        return et9Var.q() + rect.left + rect.right;
    }

    @Override
    public final int L() {
        int i;
        Rect rect = this.b;
        int i2 = rect.left;
        int r = this.c0.r();
        et9 et9Var = this.d0;
        if (et9Var != null) {
            i = et9Var.r();
        } else {
            i = 0;
        }
        return Math.max(r, i) + i2 + rect.right;
    }

    @Override
    public final mhe[] M() {
        return this.e0;
    }

    @Override
    public final void U() {
        this.c0.k(this.b0);
        et9 et9Var = this.d0;
        if (et9Var != null) {
            et9Var.k(this.b0);
        }
    }

    @Override
    public final void W() {
        this.c0.h(this.b0);
        et9 et9Var = this.d0;
        if (et9Var != null) {
            et9Var.h(this.b0);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        canvas.save();
        et9 et9Var = this.c0;
        canvas.translate(k0(et9Var), 0.0f);
        et9Var.d(canvas, et9Var.W);
        canvas.restore();
        et9 et9Var2 = this.d0;
        if (et9Var2 != null) {
            canvas.save();
            canvas.translate(k0(et9Var2), j0() + et9Var.b.getHeight());
            et9Var2.d(canvas, et9Var2.W);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        et9 et9Var = this.c0;
        int height = et9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y >= 0.0f && y < height) {
            i = k0(et9Var);
        } else {
            et9Var = this.d0;
            if (et9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(et9Var);
            i2 = j0() + height;
            i = k0;
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = et9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override
    public final Layout a() {
        return this.c0.b;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        et9 et9Var = this.c0;
        et9Var.c = (k0(et9Var) + i) - et9Var.f;
        et9Var.d = i2;
        et9Var.e = i3;
        et9 et9Var2 = this.d0;
        if (et9Var2 != null) {
            et9Var2.c = (k0(et9Var2) + i) - et9Var2.f;
            et9Var2.d = j0() + et9Var.b.getHeight() + i2;
            et9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.d0 != null) {
            return nm.M(2.0f);
        }
        return 0;
    }

    public final int k0(et9 et9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.f0;
        ft9 ft9Var = this.a;
        if (z) {
            M = (((ft9Var.C + ft9Var.T) - ft9Var.S) - et9Var.r()) / 2;
            r = rect.left;
        } else if (!ft9Var.H()) {
            return 0;
        } else {
            M = (((ft9Var.C + ft9Var.T) - nm.M(14.0f)) - rect.right) - rect.left;
            r = et9Var.r();
        }
        return M - r;
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        bs9.m(spannableStringBuilder, null, this.e0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, tr9 tr9Var) {
        et9 et9Var = this.c0;
        boolean o = et9Var.o(characterStyle, tr9Var);
        Rect rect = this.b;
        if (o) {
            tr9Var.e = (k0(et9Var) + rect.left) - et9Var.f;
            tr9Var.f = i + rect.top;
            return true;
        }
        et9 et9Var2 = this.d0;
        if (et9Var2 != null && et9Var2.o(characterStyle, tr9Var)) {
            tr9Var.e = (k0(et9Var2) + rect.left) - et9Var2.f;
            int i2 = i + rect.top;
            tr9Var.f = j0() + et9Var.b.getHeight() + i2;
            return true;
        }
        return false;
    }

    @Override
    public final boolean w() {
        return this.f0;
    }
}
