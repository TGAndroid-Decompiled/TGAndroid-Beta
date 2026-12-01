package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class zo9 extends vo9 {
    public final yp9 Z;
    public final yp9 a0;
    public final boolean b0;
    public final orb[] c0;

    public zo9(zp9 zp9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(zp9Var, rect, i);
        yp9 yp9Var;
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            yp9Var = new yp9(zp9Var, spannableStringBuilder, this.c);
        } else {
            yp9Var = null;
        }
        this.Z = yp9Var;
        yp9 yp9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new yp9(zp9Var, spannableStringBuilder2, this.c);
        this.a0 = yp9Var2;
        this.b0 = zp9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (yp9Var != null) {
            arrayList.add(yp9Var);
        }
        if (yp9Var2 != null) {
            arrayList.add(yp9Var2);
        }
        this.c0 = (orb[]) arrayList.toArray(new orb[0]);
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int i2 = rect.top;
        int i3 = 0;
        yp9 yp9Var = this.Z;
        if (yp9Var != null) {
            i = yp9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0() + i + i2;
        yp9 yp9Var2 = this.a0;
        if (yp9Var2 != null) {
            i3 = yp9Var2.b.getHeight();
        }
        return k0 + i3 + rect.bottom;
    }

    @Override
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        yp9 yp9Var = this.a0;
        if (yp9Var != null) {
            i = yp9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            yp9 yp9Var2 = this.Z;
            if (yp9Var2 != null) {
                return yp9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override
    public final int L() {
        int i = 0;
        yp9 yp9Var = this.Z;
        if (yp9Var != null) {
            i = Math.max(0, yp9Var.r());
        }
        yp9 yp9Var2 = this.a0;
        if (yp9Var2 != null) {
            i = Math.max(i, yp9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + i + rect.right;
    }

    @Override
    public final orb[] M() {
        return this.c0;
    }

    @Override
    public final void U() {
        yp9 yp9Var = this.Z;
        if (yp9Var != null) {
            yp9Var.k(this.Y);
        }
        yp9 yp9Var2 = this.a0;
        if (yp9Var2 != null) {
            yp9Var2.k(this.Y);
        }
    }

    @Override
    public final void W() {
        yp9 yp9Var = this.Z;
        if (yp9Var != null) {
            yp9Var.h(this.Y);
        }
        yp9 yp9Var2 = this.a0;
        if (yp9Var2 != null) {
            yp9Var2.h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        yp9 yp9Var = this.Z;
        if (yp9Var != null) {
            yp9Var.d(canvas, yp9Var.T);
        }
        yp9 yp9Var2 = this.a0;
        if (yp9Var2 != null) {
            canvas.save();
            float j0 = j0();
            if (yp9Var != null) {
                i = yp9Var.b.getHeight();
            } else {
                i = 0;
            }
            canvas.translate(j0, k0() + i);
            yp9Var2.d(canvas, yp9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        Rect rect;
        int i2;
        yp9 yp9Var = this.Z;
        if (yp9Var != null) {
            i = yp9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0();
        float y = motionEvent.getY();
        int i3 = this.b.top;
        float f = y - i3;
        if (yp9Var != null && f >= 0.0f && f < i) {
            motionEvent.offsetLocation(0.0f, -i3);
            boolean t = yp9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, rect.top);
            return t;
        }
        yp9 yp9Var2 = this.a0;
        if (yp9Var2 == null || f < i + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -i2);
        boolean t2 = yp9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i3 + i + k0);
        return t2;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        int i4;
        this.V = i;
        this.W = i2;
        this.X = i3;
        yp9 yp9Var = this.Z;
        if (yp9Var != null) {
            yp9Var.c = i - yp9Var.f;
            yp9Var.d = i2;
            yp9Var.e = i3;
        }
        yp9 yp9Var2 = this.a0;
        if (yp9Var2 != null) {
            yp9Var2.c = (j0() + i) - yp9Var2.f;
            if (yp9Var != null) {
                i4 = yp9Var.b.getHeight();
            } else {
                i4 = 0;
            }
            yp9Var2.d = k0() + i4 + i2;
            yp9Var2.e = i3;
        }
    }

    public final int j0() {
        yp9 yp9Var = this.a0;
        if (yp9Var == null || !this.b0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - yp9Var.r());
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
        vo9.n(spannableStringBuilder, this.Z, null);
        yp9 yp9Var = this.a0;
        if (yp9Var != null && (staticLayout = yp9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
