package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class zs9 extends vs9 {
    public final yt9 Z;
    public final yt9 a0;
    public final boolean b0;
    public final iwb[] c0;

    public zs9(zt9 zt9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(zt9Var, rect, i);
        yt9 yt9Var;
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            yt9Var = new yt9(zt9Var, spannableStringBuilder, this.c);
        } else {
            yt9Var = null;
        }
        this.Z = yt9Var;
        yt9 yt9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new yt9(zt9Var, spannableStringBuilder2, this.c);
        this.a0 = yt9Var2;
        this.b0 = zt9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (yt9Var != null) {
            arrayList.add(yt9Var);
        }
        if (yt9Var2 != null) {
            arrayList.add(yt9Var2);
        }
        this.c0 = (iwb[]) arrayList.toArray(new iwb[0]);
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int i2 = rect.top;
        int i3 = 0;
        yt9 yt9Var = this.Z;
        if (yt9Var != null) {
            i = yt9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0() + i + i2;
        yt9 yt9Var2 = this.a0;
        if (yt9Var2 != null) {
            i3 = yt9Var2.b.getHeight();
        }
        return k0 + i3 + rect.bottom;
    }

    @Override
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        yt9 yt9Var = this.a0;
        if (yt9Var != null) {
            i = yt9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            yt9 yt9Var2 = this.Z;
            if (yt9Var2 != null) {
                return yt9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override
    public final int L() {
        int i = 0;
        yt9 yt9Var = this.Z;
        if (yt9Var != null) {
            i = Math.max(0, yt9Var.r());
        }
        yt9 yt9Var2 = this.a0;
        if (yt9Var2 != null) {
            i = Math.max(i, yt9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + i + rect.right;
    }

    @Override
    public final iwb[] M() {
        return this.c0;
    }

    @Override
    public final void U() {
        yt9 yt9Var = this.Z;
        if (yt9Var != null) {
            yt9Var.k(this.Y);
        }
        yt9 yt9Var2 = this.a0;
        if (yt9Var2 != null) {
            yt9Var2.k(this.Y);
        }
    }

    @Override
    public final void W() {
        yt9 yt9Var = this.Z;
        if (yt9Var != null) {
            yt9Var.h(this.Y);
        }
        yt9 yt9Var2 = this.a0;
        if (yt9Var2 != null) {
            yt9Var2.h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        yt9 yt9Var = this.Z;
        if (yt9Var != null) {
            yt9Var.d(canvas, yt9Var.T);
        }
        yt9 yt9Var2 = this.a0;
        if (yt9Var2 != null) {
            canvas.save();
            float j0 = j0();
            if (yt9Var != null) {
                i = yt9Var.b.getHeight();
            } else {
                i = 0;
            }
            canvas.translate(j0, k0() + i);
            yt9Var2.d(canvas, yt9Var2.T);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        Rect rect;
        int i2;
        yt9 yt9Var = this.Z;
        if (yt9Var != null) {
            i = yt9Var.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0();
        float y = motionEvent.getY();
        int i3 = this.b.top;
        float f = y - i3;
        if (yt9Var != null && f >= 0.0f && f < i) {
            motionEvent.offsetLocation(0.0f, -i3);
            boolean t = yt9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, rect.top);
            return t;
        }
        yt9 yt9Var2 = this.a0;
        if (yt9Var2 == null || f < i + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -i2);
        boolean t2 = yt9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i3 + i + k0);
        return t2;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        int i4;
        this.V = i;
        this.W = i2;
        this.X = i3;
        yt9 yt9Var = this.Z;
        if (yt9Var != null) {
            yt9Var.c = i - yt9Var.f;
            yt9Var.d = i2;
            yt9Var.e = i3;
        }
        yt9 yt9Var2 = this.a0;
        if (yt9Var2 != null) {
            yt9Var2.c = (j0() + i) - yt9Var2.f;
            if (yt9Var != null) {
                i4 = yt9Var.b.getHeight();
            } else {
                i4 = 0;
            }
            yt9Var2.d = k0() + i4 + i2;
            yt9Var2.e = i3;
        }
    }

    public final int j0() {
        yt9 yt9Var = this.a0;
        if (yt9Var == null || !this.b0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - yt9Var.r());
    }

    public final int k0() {
        if (this.Z != null && this.a0 != null) {
            return bm.M(4.0f);
        }
        return 0;
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        vs9.n(spannableStringBuilder, this.Z, null);
        yt9 yt9Var = this.a0;
        if (yt9Var != null && (staticLayout = yt9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
