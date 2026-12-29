package defpackage;

import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Build;
import java.util.LinkedHashMap;
import java.util.concurrent.LinkedBlockingQueue;
public final class zl0 extends ws2 {
    public final LinkedBlockingQueue d;
    public final g55 e;
    public final boolean f;
    public nf3 h;
    public n55 n;
    public int r;
    public boolean s;
    public boolean w;

    public zl0(g55 g55Var, mef mefVar, boolean z) {
        super(mefVar);
        this.e = g55Var;
        this.d = new LinkedBlockingQueue();
        this.f = z;
    }

    @Override
    public final void C() {
        ((mef) this.a).f(new xl0(this, (byte) 1), true);
    }

    @Override
    public final void e() {
        this.d.clear();
        this.w = false;
        this.s = false;
        this.r = 0;
        n55 n55Var = this.n;
        if (n55Var != null) {
            try {
                n55Var.a();
                this.n = null;
            } catch (p55 e) {
                throw hef.a(e, -9223372036854775807L);
            }
        }
        super.e();
    }

    @Override
    public final void i(final Bitmap bitmap, final kw4 kw4Var, final kv2 kv2Var) {
        ((mef) this.a).f(new lef() {
            @Override
            public final void run() {
                kv2 kv2Var2 = kv2Var;
                wyh.e("Bitmap queued but no timestamps provided.", kv2Var2.b());
                zl0 zl0Var = zl0.this;
                zl0Var.d.add(new yl0(bitmap, kw4Var, kv2Var2));
                zl0Var.u();
                zl0Var.s = false;
            }
        }, true);
    }

    @Override
    public final void l() {
        ((mef) this.a).f(new xl0(this, (byte) 2), true);
    }

    @Override
    public final void q(nf3 nf3Var) {
        this.r = 0;
        this.h = nf3Var;
    }

    @Override
    public final void s() {
        ((mef) this.a).f(new xl0(this, (byte) 0), true);
    }

    public final void u() {
        boolean z;
        boolean z2;
        if (!this.d.isEmpty() && this.r != 0) {
            yl0 yl0Var = (yl0) this.d.element();
            kw4 kw4Var = yl0Var.b;
            kv2 kv2Var = yl0Var.c;
            wyh.q(kv2Var.b());
            long j = yl0Var.b.b;
            wyh.q(kv2Var.b());
            int i = kv2Var.e;
            kv2Var.e = i + 1;
            long round = Math.round(kv2Var.b * i);
            if (round >= 0) {
                z = true;
            } else {
                z = false;
            }
            wyh.q(z);
            long j2 = round + j;
            if (!this.w) {
                this.w = true;
                Bitmap bitmap = yl0Var.a;
                try {
                    n55 n55Var = this.n;
                    if (n55Var != null) {
                        n55Var.a();
                    }
                    int[] iArr = new int[1];
                    GLES20.glGenTextures(1, iArr, 0);
                    agg.d();
                    int i2 = iArr[0];
                    agg.a(bitmap.getWidth(), bitmap.getHeight());
                    agg.b(3553, i2, 9729);
                    GLUtils.texImage2D(3553, 0, bitmap, 0);
                    agg.d();
                    et4 et4Var = kw4Var.a;
                    this.n = new n55(i2, -1, et4Var.A, et4Var.B);
                    if (Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                        nf3 nf3Var = this.h;
                        nf3Var.getClass();
                        Gainmap gainmap = bitmap.getGainmap();
                        gainmap.getClass();
                        nf3Var.m(gainmap);
                    }
                    if (this.f) {
                        nf3 nf3Var2 = this.h;
                        nf3Var2.getClass();
                        if (nf3Var2.a.c == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        wyh.q(z2);
                        nf3Var2.u = true;
                        nf3Var2.v = false;
                    }
                } catch (p55 e) {
                    throw hef.a(e, -9223372036854775807L);
                }
            }
            this.r--;
            nf3 nf3Var3 = this.h;
            nf3Var3.getClass();
            g55 g55Var = this.e;
            n55 n55Var2 = this.n;
            n55Var2.getClass();
            nf3Var3.c(g55Var, n55Var2, j2);
            et4 et4Var2 = kw4Var.a;
            int i3 = et4Var2.A;
            int i4 = et4Var2.B;
            LinkedHashMap linkedHashMap = nb3.a;
            synchronized (nb3.class) {
            }
            if (!yl0Var.c.b()) {
                this.w = false;
                ((yl0) this.d.remove()).a.recycle();
                if (this.d.isEmpty() && this.s) {
                    nf3 nf3Var4 = this.h;
                    nf3Var4.getClass();
                    nf3Var4.b();
                    nb3.c();
                    this.s = false;
                }
            }
        }
    }
}
