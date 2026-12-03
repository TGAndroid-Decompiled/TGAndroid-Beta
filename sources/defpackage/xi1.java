package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public final class xi1 implements stb {
    public final yi1 a;

    public xi1(yi1 yi1Var) {
        this.a = yi1Var;
    }

    @Override
    public final boolean b() {
        return this.a.K;
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        wtb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter d() {
        return wtb.v3;
    }

    @Override
    public final Paint e(String str) {
        if (str.equals("paintDivider")) {
            return this.a.z0;
        }
        return wtb.T0(str);
    }

    @Override
    public final boolean f() {
        return mka.C0;
    }

    @Override
    public final int g(int i) {
        return i(i);
    }

    @Override
    public final Drawable getDrawable(String str) {
        yi1 yi1Var = this.a;
        Drawable drawable = yi1Var.y0;
        Drawable drawable2 = yi1Var.x0;
        if (str.equals("drawableMsgIn")) {
            return yi1Var.t0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return yi1Var.u0;
        }
        if (str.equals("drawableMsgOut")) {
            return yi1Var.v0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return yi1Var.w0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(i(wtb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        } else if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(i(wtb.Cb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        } else {
            stb stbVar = yi1Var.r0;
            if (stbVar != null) {
                return stbVar.getDrawable(str);
            }
            return wtb.P0(str);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final int i(int i) {
        yi1 yi1Var = this.a;
        SparseIntArray sparseIntArray = yi1Var.s0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        stb stbVar = yi1Var.r0;
        if (stbVar != null) {
            return stbVar.i(i);
        }
        return wtb.w0(null, i, false);
    }

    @Override
    public final int k(int i) {
        return i(i);
    }

    @Override
    public final void j(int i, int i2) {
    }
}
