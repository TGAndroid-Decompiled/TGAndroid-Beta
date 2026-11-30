package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public final class xh1 implements trb {
    public final yh1 a;

    public xh1(yh1 yh1Var) {
        this.a = yh1Var;
    }

    @Override
    public final boolean a() {
        return this.a.K;
    }

    @Override
    public final void b(float f, float f2, int i, int i2) {
        xrb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter c() {
        return xrb.v3;
    }

    @Override
    public final Paint d(String str) {
        if (str.equals("paintDivider")) {
            return this.a.z0;
        }
        return xrb.T0(str);
    }

    @Override
    public final boolean e() {
        return qia.D0;
    }

    @Override
    public final int f(int i) {
        return h(i);
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final Drawable getDrawable(String str) {
        yh1 yh1Var = this.a;
        Drawable drawable = yh1Var.y0;
        Drawable drawable2 = yh1Var.x0;
        if (str.equals("drawableMsgIn")) {
            return yh1Var.t0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return yh1Var.u0;
        }
        if (str.equals("drawableMsgOut")) {
            return yh1Var.v0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return yh1Var.w0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(h(xrb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        } else if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(h(xrb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        } else {
            trb trbVar = yh1Var.r0;
            if (trbVar != null) {
                return trbVar.getDrawable(str);
            }
            return xrb.P0(str);
        }
    }

    @Override
    public final int h(int i) {
        yh1 yh1Var = this.a;
        SparseIntArray sparseIntArray = yh1Var.s0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        trb trbVar = yh1Var.r0;
        if (trbVar != null) {
            return trbVar.h(i);
        }
        return xrb.w0(null, i, false);
    }

    @Override
    public final int j(int i) {
        return h(i);
    }

    @Override
    public final void i(int i, int i2) {
    }
}
