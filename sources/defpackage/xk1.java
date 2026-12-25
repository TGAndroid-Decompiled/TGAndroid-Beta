package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public final class xk1 implements z6c {
    public final yk1 a;

    public xk1(yk1 yk1Var) {
        this.a = yk1Var;
    }

    @Override
    public final boolean a() {
        return this.a.N;
    }

    @Override
    public final ColorFilter b() {
        return d7c.p3;
    }

    @Override
    public final Paint c(String str) {
        if (str.equals("paintDivider")) {
            return this.a.C0;
        }
        return d7c.W0(str);
    }

    @Override
    public final mqa d() {
        return d7c.X;
    }

    @Override
    public final boolean e() {
        return xwa.B0;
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
        yk1 yk1Var = this.a;
        Drawable drawable = yk1Var.B0;
        Drawable drawable2 = yk1Var.A0;
        if (str.equals("drawableMsgIn")) {
            return yk1Var.w0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return yk1Var.x0;
        }
        if (str.equals("drawableMsgOut")) {
            return yk1Var.y0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return yk1Var.z0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(h(d7c.wb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        } else if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(h(d7c.wb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        } else {
            z6c z6cVar = yk1Var.u0;
            if (z6cVar != null) {
                return z6cVar.getDrawable(str);
            }
            return d7c.R0(str);
        }
    }

    @Override
    public final int h(int i) {
        yk1 yk1Var = this.a;
        SparseIntArray sparseIntArray = yk1Var.v0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        z6c z6cVar = yk1Var.u0;
        if (z6cVar != null) {
            return z6cVar.h(i);
        }
        return d7c.v0(null, i, false);
    }

    @Override
    public final int j(int i) {
        return h(i);
    }

    @Override
    public final void i(int i, int i2) {
    }
}
