package defpackage;

import android.graphics.Bitmap;
import android.text.TextUtils;
import org.telegram.ui.m;
import org.telegram.ui.o;
public class wy0 {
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
    public vs0 K;
    public boolean L;
    public m7d a;
    public lw0 b;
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
    public xp w;
    public String x;
    public boolean y;
    public boolean z;

    public final void a() {
        try {
            lw0 lw0Var = this.b;
            if (lw0Var != null) {
                lw0Var.destroy();
                this.b = null;
            }
            o oVar = this.J;
            if (oVar != null) {
                oVar.p();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public String b() {
        if (this.J != null) {
            if (TextUtils.isEmpty(this.E)) {
                return ag6.M0(2131742425, null);
            }
            return this.E;
        }
        m7d m7dVar = this.a;
        if (m7dVar == null) {
            return "";
        }
        if (m7dVar.g == 6) {
            return m7dVar.e;
        }
        return bjc.r(kh7.s1(m7dVar.a).X1(Long.valueOf(this.a.c)));
    }
}
