package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public final class zk1 implements h8c {
    public final al1 a;

    public zk1(al1 al1Var) {
        this.a = al1Var;
    }

    @Override
    public final boolean a() {
        return this.a.N;
    }

    @Override
    public final ColorFilter b() {
        return l8c.p3;
    }

    @Override
    public final Paint c(String str) {
        if (str.equals("paintDivider")) {
            return this.a.C0;
        }
        return l8c.W0(str);
    }

    @Override
    public final mra d() {
        return l8c.X;
    }

    @Override
    public final boolean e() {
        return yxa.B0;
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
        al1 al1Var = this.a;
        Drawable drawable = al1Var.B0;
        Drawable drawable2 = al1Var.A0;
        if (str.equals("drawableMsgIn")) {
            return al1Var.w0;
        }
        if (str.equals("drawableMsgInSelected")) {
            return al1Var.x0;
        }
        if (str.equals("drawableMsgOut")) {
            return al1Var.y0;
        }
        if (str.equals("drawableMsgOutSelected")) {
            return al1Var.z0;
        }
        if (str.equals("drawableMsgOutCheckRead")) {
            drawable2.setColorFilter(h(l8c.wb), PorterDuff.Mode.MULTIPLY);
            return drawable2;
        } else if (str.equals("drawableMsgOutHalfCheck")) {
            drawable.setColorFilter(h(l8c.wb), PorterDuff.Mode.MULTIPLY);
            return drawable;
        } else {
            h8c h8cVar = al1Var.u0;
            if (h8cVar != null) {
                return h8cVar.getDrawable(str);
            }
            return l8c.R0(str);
        }
    }

    @Override
    public final int h(int i) {
        al1 al1Var = this.a;
        SparseIntArray sparseIntArray = al1Var.v0;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        h8c h8cVar = al1Var.u0;
        if (h8cVar != null) {
            return h8cVar.h(i);
        }
        return l8c.v0(null, i, false);
    }

    @Override
    public final int j(int i) {
        return h(i);
    }

    @Override
    public final void i(int i, int i2) {
    }
}
