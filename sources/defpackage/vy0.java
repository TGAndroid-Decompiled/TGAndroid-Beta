package defpackage;

import android.graphics.Bitmap;
import android.text.TextUtils;
import org.telegram.ui.m;
import org.telegram.ui.o;
public class vy0 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public String E;
    public Bitmap F;
    public boolean G;
    public String H;
    public float I;
    public o J;
    public us0 K;
    public boolean L;
    public w5d a;
    public kw0 b;
    public m c;
    public Object d;
    public boolean e;
    public String f;
    public int g;
    public int h;
    public int i;
    public boolean j;
    public float k = Float.MAX_VALUE;
    public boolean l = true;
    public Bitmap m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean t;
    public boolean u;
    public boolean v;
    public wp w;
    public String x;
    public boolean y;
    public boolean z;

    public final void a() {
        try {
            kw0 kw0Var = this.b;
            if (kw0Var != null) {
                kw0Var.destroy();
                this.b = null;
            }
            o oVar = this.J;
            if (oVar != null) {
                oVar.p();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public String b() {
        if (this.J != null) {
            if (TextUtils.isEmpty(this.E)) {
                return of6.M0(2131742470, null);
            }
            return this.E;
        }
        w5d w5dVar = this.a;
        if (w5dVar == null) {
            return "";
        }
        if (w5dVar.g == 6) {
            return w5dVar.e;
        }
        return lhc.r(yg7.s1(w5dVar.a).X1(Long.valueOf(this.a.c)));
    }
}
