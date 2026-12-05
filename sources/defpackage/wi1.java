package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public final class wi1 implements hvb {
    public final xi1 a;

    public wi1(xi1 xi1Var) {
        this.a = xi1Var;
    }

    @Override
    public final boolean b() {
        return this.a.K;
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        lvb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter d() {
        return lvb.v3;
    }

    @Override
    public final Paint e(String str) {
        if (str.equals("paintDivider")) {
            return this.a.z0;
        }
        return lvb.T0(str);
    }

    @Override
    public final boolean f() {
        return tla.C0;
    }

    @Override
    public final int g(int i) {
        return i(i);
    }

    @Override
    public final Drawable getDrawable(String str) {
        xi1 xi1Var = this.a;
        Drawable drawable = xi1Var.y0;
        Drawable drawable2 = xi1Var.x0;
        if (str.equals("drawableMsgIn")) {
            return xi1Var.t0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return xi1Var.u0;
        }
        if (str.equals("drawableMsgOut")) {
            return xi1Var.v0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return xi1Var.w0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(i(lvb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        } else if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(i(lvb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        } else {
            hvb hvbVar = xi1Var.r0;
            if (hvbVar != null) {
                return hvbVar.getDrawable(str);
            }
            return lvb.P0(str);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final int i(int i) {
        xi1 xi1Var = this.a;
        SparseIntArray sparseIntArray = xi1Var.s0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        hvb hvbVar = xi1Var.r0;
        if (hvbVar != null) {
            return hvbVar.i(i);
        }
        return lvb.w0(null, i, false);
    }

    @Override
    public final int k(int i) {
        return i(i);
    }

    @Override
    public final void j(int i, int i2) {
    }
}
