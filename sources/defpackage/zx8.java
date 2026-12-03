package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;
public final class zx8 {
    public static final float[] m = new ColorMatrix().getArray();
    public static final float[] n;
    public static final lpf o;
    public final r15 a;
    public final q15 b;
    public final im0 c;
    public final im0 d;
    public final im0 e;
    public final y25 f;
    public final ae9 g;
    public final ae9 h;
    public int i;
    public boolean j;
    public float k;
    public float l;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        ol.i(colorMatrix, 0.65f);
        ol.m2(colorMatrix, 0.5f);
        n = colorMatrix.getArray();
        o = new lpf((byte) 23);
    }

    public zx8(d25 d25Var, ch0 ch0Var) {
        q15 q15Var;
        ae9 ae9Var = new ae9(0, false);
        this.g = ae9Var;
        ae9 ae9Var2 = new ae9(0, false);
        this.h = ae9Var2;
        if (Build.VERSION.SDK_INT >= 31) {
            ch0Var.l = true;
            r15 r15Var = ch0Var.g;
            this.a = r15Var;
            if (r15Var != null) {
                q15Var = r15Var.d(4);
            } else {
                q15Var = null;
            }
            this.b = q15Var;
        } else {
            this.a = null;
            this.b = null;
        }
        yx8 yx8Var = new yx8(this, null);
        yx8 yx8Var2 = new yx8(this, new xx8(ch0Var.c));
        im0 im0Var = new im0(yx8Var, yx8Var, yx8Var);
        im0Var.j = d25Var;
        im0Var.g = ae9Var;
        im0Var.f = ae9Var2;
        this.c = im0Var;
        im0 im0Var2 = new im0(yx8Var2, yx8Var2, yx8Var2);
        im0Var2.j = d25Var;
        im0Var2.g = ae9Var;
        im0Var2.f = ae9Var2;
        this.d = im0Var2;
        im0Var2.k = true;
        y25 y25Var = new y25(yx8Var2, new xx8(ch0Var.f));
        this.f = y25Var;
        im0 im0Var3 = new im0(y25Var, y25Var, y25Var);
        im0Var3.j = d25Var;
        im0Var3.g = ae9Var;
        im0Var3.f = ae9Var2;
        this.e = im0Var3;
        im0Var3.k = true;
    }

    public final void a() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ((gm0) it.next()).updateColors();
        }
        Iterator it2 = this.g.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void b(float f) {
        r15 r15Var;
        ColorMatrixColorFilter colorMatrixColorFilter;
        if (this.k != f) {
            this.k = f;
            if (Build.VERSION.SDK_INT >= 31 && (r15Var = this.a) != null) {
                if (f > 0.0f) {
                    float[] fArr = m;
                    int length = fArr.length;
                    float[] fArr2 = new float[length];
                    for (int i = 0; i < length; i++) {
                        fArr2[i] = ol.S1(fArr[i], n[i], f);
                    }
                    colorMatrixColorFilter = new ColorMatrixColorFilter(fArr2);
                } else {
                    colorMatrixColorFilter = null;
                }
                if (r15Var.k != colorMatrixColorFilter) {
                    r15Var.k = colorMatrixColorFilter;
                    for (int i2 = 0; i2 < r15Var.b; i2++) {
                        ((p15) r15Var.a.get(i2)).c(colorMatrixColorFilter);
                    }
                }
            }
            a();
        }
    }
}
