package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;
public final class x99 {
    public static final float[] n = new ColorMatrix().getArray();
    public static final float[] o;
    public static final ihh p;
    public final t95 a;
    public final s95 b;
    public final go0 c;
    public final go0 d;
    public final go0 e;
    public final cb5 f;
    public final go0 g;
    public final bq9 h = new bq9(0, false);
    public final bq9 i = new bq9(0, false);
    public int j;
    public boolean k;
    public float l;
    public float m;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        an.i(colorMatrix, 0.65f);
        an.p2(colorMatrix, 0.5f);
        o = colorMatrix.getArray();
        p = new ihh((byte) 24);
    }

    public x99(ea5 ea5Var, wi0 wi0Var) {
        s95 s95Var;
        if (Build.VERSION.SDK_INT >= 31) {
            wi0Var.m = true;
            t95 t95Var = wi0Var.h;
            this.a = t95Var;
            if (t95Var != null) {
                s95Var = t95Var.d(4);
            } else {
                s95Var = null;
            }
            this.b = s95Var;
        } else {
            this.a = null;
            this.b = null;
        }
        wa5 w99Var = new w99(this, null);
        wa5 w99Var2 = new w99(this, new v99(wi0Var.c));
        this.c = a(ea5Var, w99Var);
        go0 a = a(ea5Var, w99Var2);
        this.d = a;
        a.k = true;
        cb5 cb5Var = new cb5(w99Var2, new v99(wi0Var.g));
        this.f = cb5Var;
        go0 a2 = a(ea5Var, cb5Var);
        this.e = a2;
        a2.k = true;
        this.g = a(ea5Var, new v99(wi0Var.c));
    }

    public final go0 a(ea5 ea5Var, wa5 wa5Var) {
        go0 go0Var = new go0(wa5Var, wa5Var, wa5Var);
        go0Var.j = ea5Var;
        go0Var.g = this.h;
        go0Var.f = this.i;
        return go0Var;
    }

    public final void b() {
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((eo0) it.next()).updateColors();
        }
        Iterator it2 = this.h.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void c(float f) {
        t95 t95Var;
        ColorMatrixColorFilter colorMatrixColorFilter;
        if (this.l != f) {
            this.l = f;
            if (Build.VERSION.SDK_INT >= 31 && (t95Var = this.a) != null) {
                if (f > 0.0f) {
                    float[] fArr = n;
                    int length = fArr.length;
                    float[] fArr2 = new float[length];
                    for (int i = 0; i < length; i++) {
                        fArr2[i] = an.V1(fArr[i], o[i], f);
                    }
                    colorMatrixColorFilter = new ColorMatrixColorFilter(fArr2);
                } else {
                    colorMatrixColorFilter = null;
                }
                if (t95Var.k != colorMatrixColorFilter) {
                    t95Var.k = colorMatrixColorFilter;
                    for (int i2 = 0; i2 < t95Var.b; i2++) {
                        ((r95) t95Var.a.get(i2)).c(colorMatrixColorFilter);
                    }
                }
            }
            b();
        }
    }
}
