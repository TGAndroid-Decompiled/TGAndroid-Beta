package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;
public final class w19 {
    public static final float[] p = new ColorMatrix().getArray();
    public static final float[] q;
    public static final wtf r;
    public final b45 a;
    public final a45 b;
    public final tm0 c;
    public final tm0 d;
    public final tm0 e;
    public final k55 f;
    public final tm0 g;
    public final rh9 h = new rh9(0, false);
    public final rh9 i = new rh9(0, false);
    public int j;
    public boolean k;
    public lx8 l;
    public float m;
    public float n;
    public float o;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        bm.i(colorMatrix, 0.65f);
        bm.o2(colorMatrix, 0.5f);
        q = colorMatrix.getArray();
        r = new wtf((byte) 23);
    }

    public w19(m45 m45Var, oh0 oh0Var) {
        a45 a45Var;
        if (Build.VERSION.SDK_INT >= 31) {
            oh0Var.m = true;
            b45 b45Var = oh0Var.h;
            this.a = b45Var;
            if (b45Var != null) {
                a45Var = b45Var.d(4);
            } else {
                a45Var = null;
            }
            this.b = a45Var;
        } else {
            this.a = null;
            this.b = null;
        }
        e55 v19Var = new v19(this, null);
        e55 v19Var2 = new v19(this, new u19(oh0Var.c));
        this.c = a(m45Var, v19Var);
        tm0 a = a(m45Var, v19Var2);
        this.d = a;
        a.k = true;
        k55 k55Var = new k55(v19Var2, new u19(oh0Var.g));
        this.f = k55Var;
        tm0 a2 = a(m45Var, k55Var);
        this.e = a2;
        a2.k = true;
        this.g = a(m45Var, new yt4(this, new u19(oh0Var.c), false, (byte) 19));
    }

    public final tm0 a(m45 m45Var, e55 e55Var) {
        tm0 tm0Var = new tm0(e55Var, e55Var, e55Var);
        tm0Var.j = m45Var;
        tm0Var.g = this.h;
        tm0Var.f = this.i;
        return tm0Var;
    }

    public final void b() {
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((rm0) it.next()).updateColors();
        }
        Iterator it2 = this.h.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void c(float f) {
        b45 b45Var;
        ColorMatrixColorFilter colorMatrixColorFilter;
        if (this.m != f) {
            this.m = f;
            if (Build.VERSION.SDK_INT >= 31 && (b45Var = this.a) != null) {
                if (f > 0.0f) {
                    float[] fArr = p;
                    int length = fArr.length;
                    float[] fArr2 = new float[length];
                    for (int i = 0; i < length; i++) {
                        fArr2[i] = bm.U1(fArr[i], q[i], f);
                    }
                    colorMatrixColorFilter = new ColorMatrixColorFilter(fArr2);
                } else {
                    colorMatrixColorFilter = null;
                }
                if (b45Var.k != colorMatrixColorFilter) {
                    b45Var.k = colorMatrixColorFilter;
                    for (int i2 = 0; i2 < b45Var.b; i2++) {
                        ((z35) b45Var.a.get(i2)).c(colorMatrixColorFilter);
                    }
                }
            }
            b();
        }
    }
}
