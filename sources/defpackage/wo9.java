package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class wo9 extends so9 {
    public final vp9 Z;
    public final vp9 a0;
    public final boolean b0;
    public final lrb[] c0;

    public wo9(wp9 wp9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(wp9Var, rect, i);
        vp9 vp9Var;
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            vp9Var = new vp9(wp9Var, spannableStringBuilder, this.c);
        } else {
            vp9Var = null;
        }
        this.Z = vp9Var;
        vp9 vp9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new vp9(wp9Var, spannableStringBuilder2, this.c);
        this.a0 = vp9Var2;
        this.b0 = wp9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (vp9Var != null) {
            arrayList.add(vp9Var);
        }
        if (vp9Var2 != null) {
            arrayList.add(vp9Var2);
        }
        this.c0 = (lrb[]) arrayList.toArray(new lrb[0]);
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int i2 = rect.top;
        int i3 = 0;
        vp9 vp9Var = this.Z;
        if (vp9Var != null) {
            i = vp9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0() + i + i2;
        vp9 vp9Var2 = this.a0;
        if (vp9Var2 != null) {
            i3 = vp9Var2.b.getHeight();
        }
        return k0 + i3 + rect.bottom;
    }

    @Override
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        vp9 vp9Var = this.a0;
        if (vp9Var != null) {
            i = vp9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            vp9 vp9Var2 = this.Z;
            if (vp9Var2 != null) {
                return vp9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override
    public final int L() {
        int i = 0;
        vp9 vp9Var = this.Z;
        if (vp9Var != null) {
            i = Math.max(0, vp9Var.r());
        }
        vp9 vp9Var2 = this.a0;
        if (vp9Var2 != null) {
            i = Math.max(i, vp9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + i + rect.right;
    }

    @Override
    public final lrb[] M() {
        return this.c0;
    }

    @Override
    public final void U() {
        vp9 vp9Var = this.Z;
        if (vp9Var != null) {
            vp9Var.k(this.Y);
        }
        vp9 vp9Var2 = this.a0;
        if (vp9Var2 != null) {
            vp9Var2.k(this.Y);
        }
    }

    @Override
    public final void W() {
        vp9 vp9Var = this.Z;
        if (vp9Var != null) {
            vp9Var.h(this.Y);
        }
        vp9 vp9Var2 = this.a0;
        if (vp9Var2 != null) {
            vp9Var2.h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        vp9 vp9Var = this.Z;
        if (vp9Var != null) {
            vp9Var.d(canvas, vp9Var.T);
        }
        vp9 vp9Var2 = this.a0;
        if (vp9Var2 != null) {
            canvas.save();
            float j0 = j0();
            if (vp9Var != null) {
                i = vp9Var.b.getHeight();
            } else {
                i = 0;
            }
            canvas.translate(j0, k0() + i);
            vp9Var2.d(canvas, vp9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        Rect rect;
        int i2;
        vp9 vp9Var = this.Z;
        if (vp9Var != null) {
            i = vp9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0();
        float y = motionEvent.getY();
        int i3 = this.b.top;
        float f = y - i3;
        if (vp9Var != null && f >= 0.0f && f < i) {
            motionEvent.offsetLocation(0.0f, -i3);
            boolean t = vp9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, rect.top);
            return t;
        }
        vp9 vp9Var2 = this.a0;
        if (vp9Var2 == null || f < i + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -i2);
        boolean t2 = vp9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i3 + i + k0);
        return t2;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        int i4;
        this.V = i;
        this.W = i2;
        this.X = i3;
        vp9 vp9Var = this.Z;
        if (vp9Var != null) {
            vp9Var.c = i - vp9Var.f;
            vp9Var.d = i2;
            vp9Var.e = i3;
        }
        vp9 vp9Var2 = this.a0;
        if (vp9Var2 != null) {
            vp9Var2.c = (j0() + i) - vp9Var2.f;
            if (vp9Var != null) {
                i4 = vp9Var.b.getHeight();
            } else {
                i4 = 0;
            }
            vp9Var2.d = k0() + i4 + i2;
            vp9Var2.e = i3;
        }
    }

    public final int j0() {
        vp9 vp9Var = this.a0;
        if (vp9Var == null || !this.b0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - vp9Var.r());
    }

    public final int k0() {
        if (this.Z != null && this.a0 != null) {
            return gl.M(4.0f);
        }
        return 0;
    }

    @Override
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        so9.n(spannableStringBuilder, this.Z, null);
        vp9 vp9Var = this.a0;
        if (vp9Var != null && (staticLayout = vp9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
