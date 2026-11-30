package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class wn9 extends sn9 {
    public final vo9 Z;
    public final vo9 a0;
    public final boolean b0;
    public final iqb[] c0;

    public wn9(wo9 wo9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(wo9Var, rect, i);
        vo9 vo9Var;
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            vo9Var = new vo9(wo9Var, spannableStringBuilder, this.c);
        } else {
            vo9Var = null;
        }
        this.Z = vo9Var;
        vo9 vo9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new vo9(wo9Var, spannableStringBuilder2, this.c);
        this.a0 = vo9Var2;
        this.b0 = wo9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (vo9Var != null) {
            arrayList.add(vo9Var);
        }
        if (vo9Var2 != null) {
            arrayList.add(vo9Var2);
        }
        this.c0 = (iqb[]) arrayList.toArray(new iqb[0]);
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int i2 = rect.top;
        int i3 = 0;
        vo9 vo9Var = this.Z;
        if (vo9Var != null) {
            i = vo9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0() + i + i2;
        vo9 vo9Var2 = this.a0;
        if (vo9Var2 != null) {
            i3 = vo9Var2.b.getHeight();
        }
        return k0 + i3 + rect.bottom;
    }

    @Override
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        vo9 vo9Var = this.a0;
        if (vo9Var != null) {
            i = vo9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            vo9 vo9Var2 = this.Z;
            if (vo9Var2 != null) {
                return vo9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override
    public final int L() {
        int i = 0;
        vo9 vo9Var = this.Z;
        if (vo9Var != null) {
            i = Math.max(0, vo9Var.r());
        }
        vo9 vo9Var2 = this.a0;
        if (vo9Var2 != null) {
            i = Math.max(i, vo9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + i + rect.right;
    }

    @Override
    public final iqb[] N() {
        return this.c0;
    }

    @Override
    public final void U() {
        vo9 vo9Var = this.Z;
        if (vo9Var != null) {
            vo9Var.k(this.Y);
        }
        vo9 vo9Var2 = this.a0;
        if (vo9Var2 != null) {
            vo9Var2.k(this.Y);
        }
    }

    @Override
    public final void W() {
        vo9 vo9Var = this.Z;
        if (vo9Var != null) {
            vo9Var.h(this.Y);
        }
        vo9 vo9Var2 = this.a0;
        if (vo9Var2 != null) {
            vo9Var2.h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        vo9 vo9Var = this.Z;
        if (vo9Var != null) {
            vo9Var.d(canvas, vo9Var.T);
        }
        vo9 vo9Var2 = this.a0;
        if (vo9Var2 != null) {
            canvas.save();
            float j0 = j0();
            if (vo9Var != null) {
                i = vo9Var.b.getHeight();
            } else {
                i = 0;
            }
            canvas.translate(j0, k0() + i);
            vo9Var2.d(canvas, vo9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        Rect rect;
        int i2;
        vo9 vo9Var = this.Z;
        if (vo9Var != null) {
            i = vo9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0();
        float y = motionEvent.getY();
        int i3 = this.b.top;
        float f = y - i3;
        if (vo9Var != null && f >= 0.0f && f < i) {
            motionEvent.offsetLocation(0.0f, -i3);
            boolean t = vo9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, rect.top);
            return t;
        }
        vo9 vo9Var2 = this.a0;
        if (vo9Var2 == null || f < i + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -i2);
        boolean t2 = vo9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i3 + i + k0);
        return t2;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        int i4;
        this.V = i;
        this.W = i2;
        this.X = i3;
        vo9 vo9Var = this.Z;
        if (vo9Var != null) {
            vo9Var.c = i - vo9Var.f;
            vo9Var.d = i2;
            vo9Var.e = i3;
        }
        vo9 vo9Var2 = this.a0;
        if (vo9Var2 != null) {
            vo9Var2.c = (j0() + i) - vo9Var2.f;
            if (vo9Var != null) {
                i4 = vo9Var.b.getHeight();
            } else {
                i4 = 0;
            }
            vo9Var2.d = k0() + i4 + i2;
            vo9Var2.e = i3;
        }
    }

    public final int j0() {
        vo9 vo9Var = this.a0;
        if (vo9Var == null || !this.b0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - vo9Var.r());
    }

    public final int k0() {
        if (this.Z != null && this.a0 != null) {
            return hl.M(4.0f);
        }
        return 0;
    }

    @Override
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        sn9.n(spannableStringBuilder, this.Z, null);
        vo9 vo9Var = this.a0;
        if (vo9Var != null && (staticLayout = vo9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append(staticLayout.getText());
        }
    }

    @Override
    public final boolean w() {
        return false;
    }
}
