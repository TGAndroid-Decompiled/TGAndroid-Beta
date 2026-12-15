package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;
public final class y19 {
    public static final float[] p = new ColorMatrix().getArray();
    public static final float[] q;
    public static final ytf r;
    public final d45 a;
    public final c45 b;
    public final tm0 c;
    public final tm0 d;
    public final tm0 e;
    public final m55 f;
    public final tm0 g;
    public final th9 h = new th9(0, false);
    public final th9 i = new th9(0, false);
    public int j;
    public boolean k;
    public nx8 l;
    public float m;
    public float n;
    public float o;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        bm.i(colorMatrix, 0.65f);
        bm.o2(colorMatrix, 0.5f);
        q = colorMatrix.getArray();
        r = new ytf((byte) 23);
    }

    public y19(o45 o45Var, oh0 oh0Var) {
        c45 c45Var;
        if (Build.VERSION.SDK_INT >= 31) {
            oh0Var.m = true;
            d45 d45Var = oh0Var.h;
            this.a = d45Var;
            if (d45Var != null) {
                c45Var = d45Var.d(4);
            } else {
                c45Var = null;
            }
            this.b = c45Var;
        } else {
            this.a = null;
            this.b = null;
        }
        g55 x19Var = new x19(this, null);
        g55 x19Var2 = new x19(this, new w19(oh0Var.c));
        this.c = a(o45Var, x19Var);
        tm0 a = a(o45Var, x19Var2);
        this.d = a;
        a.k = true;
        m55 m55Var = new m55(x19Var2, new w19(oh0Var.g));
        this.f = m55Var;
        tm0 a2 = a(o45Var, m55Var);
        this.e = a2;
        a2.k = true;
        this.g = a(o45Var, new yt4(this, new w19(oh0Var.c), false, (byte) 19));
    }

    public final tm0 a(o45 o45Var, g55 g55Var) {
        tm0 tm0Var = new tm0(g55Var, g55Var, g55Var);
        tm0Var.j = o45Var;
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
        d45 d45Var;
        ColorMatrixColorFilter colorMatrixColorFilter;
        if (this.m != f) {
            this.m = f;
            if (Build.VERSION.SDK_INT >= 31 && (d45Var = this.a) != null) {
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
                if (d45Var.k != colorMatrixColorFilter) {
                    d45Var.k = colorMatrixColorFilter;
                    for (int i2 = 0; i2 < d45Var.b; i2++) {
                        ((b45) d45Var.a.get(i2)).c(colorMatrixColorFilter);
                    }
                }
            }
            b();
        }
    }
}
