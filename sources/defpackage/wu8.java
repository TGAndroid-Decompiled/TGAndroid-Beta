package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;
public final class wu8 {
    public static final float[] m = new ColorMatrix().getArray();
    public static final float[] n;
    public static final rlf o;
    public final gz4 a;
    public final fz4 b;
    public final ll0 c;
    public final ll0 d;
    public final ll0 e;
    public final m05 f;
    public final za9 g;
    public final za9 h;
    public int i;
    public boolean j;
    public float k;
    public float l;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        gl.i(colorMatrix, 0.65f);
        gl.m2(colorMatrix, 0.5f);
        n = colorMatrix.getArray();
        o = new rlf((byte) 23);
    }

    public wu8(sz4 sz4Var, eg0 eg0Var) {
        fz4 fz4Var;
        za9 za9Var = new za9(0, false);
        this.g = za9Var;
        za9 za9Var2 = new za9(0, false);
        this.h = za9Var2;
        if (Build.VERSION.SDK_INT >= 31) {
            eg0Var.l = true;
            gz4 gz4Var = eg0Var.g;
            this.a = gz4Var;
            if (gz4Var != null) {
                fz4Var = gz4Var.d(4);
            } else {
                fz4Var = null;
            }
            this.b = fz4Var;
        } else {
            this.a = null;
            this.b = null;
        }
        vu8 vu8Var = new vu8(this, null);
        vu8 vu8Var2 = new vu8(this, new uu8(eg0Var.c));
        ll0 ll0Var = new ll0(vu8Var, vu8Var, vu8Var);
        ll0Var.j = sz4Var;
        ll0Var.g = za9Var;
        ll0Var.f = za9Var2;
        this.c = ll0Var;
        ll0 ll0Var2 = new ll0(vu8Var2, vu8Var2, vu8Var2);
        ll0Var2.j = sz4Var;
        ll0Var2.g = za9Var;
        ll0Var2.f = za9Var2;
        this.d = ll0Var2;
        ll0Var2.k = true;
        m05 m05Var = new m05(vu8Var2, new uu8(eg0Var.f));
        this.f = m05Var;
        ll0 ll0Var3 = new ll0(m05Var, m05Var, m05Var);
        ll0Var3.j = sz4Var;
        ll0Var3.g = za9Var;
        ll0Var3.f = za9Var2;
        this.e = ll0Var3;
        ll0Var3.k = true;
    }

    public final void a() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ((jl0) it.next()).updateColors();
        }
        Iterator it2 = this.g.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void b(float f) {
        gz4 gz4Var;
        ColorMatrixColorFilter colorMatrixColorFilter;
        if (this.k != f) {
            this.k = f;
            if (Build.VERSION.SDK_INT >= 31 && (gz4Var = this.a) != null) {
                if (f > 0.0f) {
                    float[] fArr = m;
                    int length = fArr.length;
                    float[] fArr2 = new float[length];
                    for (int i = 0; i < length; i++) {
                        fArr2[i] = gl.S1(fArr[i], n[i], f);
                    }
                    colorMatrixColorFilter = new ColorMatrixColorFilter(fArr2);
                } else {
                    colorMatrixColorFilter = null;
                }
                if (gz4Var.k != colorMatrixColorFilter) {
                    gz4Var.k = colorMatrixColorFilter;
                    for (int i2 = 0; i2 < gz4Var.b; i2++) {
                        ((ez4) gz4Var.a.get(i2)).c(colorMatrixColorFilter);
                    }
                }
            }
            a();
        }
    }
}
