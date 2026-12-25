package defpackage;

import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Build;
import java.util.LinkedHashMap;
import java.util.concurrent.LinkedBlockingQueue;
public final class ym0 extends qv2 {
    public final LinkedBlockingQueue d;
    public final l95 e;
    public final boolean f;
    public oi3 h;
    public s95 n;
    public int r;
    public boolean s;
    public boolean w;

    public ym0(l95 l95Var, ozc ozcVar, boolean z) {
        super(ozcVar);
        this.e = l95Var;
        this.d = new LinkedBlockingQueue();
        this.f = z;
    }

    @Override
    public final void J() {
        ((ozc) this.a).f(new wm0(this, (byte) 1), true);
    }

    @Override
    public final void e() {
        this.d.clear();
        this.w = false;
        this.s = false;
        this.r = 0;
        s95 s95Var = this.n;
        if (s95Var != null) {
            try {
                s95Var.a();
                this.n = null;
            } catch (u95 e) {
                throw jzc.a(e, -9223372036854775807L);
            }
        }
        super.e();
    }

    @Override
    public final void i(final Bitmap bitmap, final n05 n05Var, final hy2 hy2Var) {
        ((ozc) this.a).f(new nzc() {
            @Override
            public final void run() {
                hy2 hy2Var2 = hy2Var;
                tjf.e("Bitmap queued but no timestamps provided.", hy2Var2.b());
                ym0 ym0Var = ym0.this;
                ym0Var.d.add(new xm0(bitmap, n05Var, hy2Var2));
                ym0Var.u();
                ym0Var.s = false;
            }
        }, true);
    }

    @Override
    public final void l() {
        ((ozc) this.a).f(new wm0(this, (byte) 2), true);
    }

    @Override
    public final void q(oi3 oi3Var) {
        this.r = 0;
        this.h = oi3Var;
    }

    @Override
    public final void s() {
        ((ozc) this.a).f(new wm0(this, (byte) 0), true);
    }

    public final void u() {
        boolean z;
        boolean z2;
        if (!this.d.isEmpty() && this.r != 0) {
            xm0 xm0Var = (xm0) this.d.element();
            n05 n05Var = xm0Var.b;
            hy2 hy2Var = xm0Var.c;
            tjf.q(hy2Var.b());
            long j = xm0Var.b.b;
            tjf.q(hy2Var.b());
            int i = hy2Var.e;
            hy2Var.e = i + 1;
            long round = Math.round(hy2Var.b * i);
            if (round >= 0) {
                z = true;
            } else {
                z = false;
            }
            tjf.q(z);
            long j2 = round + j;
            if (!this.w) {
                this.w = true;
                Bitmap bitmap = xm0Var.a;
                try {
                    s95 s95Var = this.n;
                    if (s95Var != null) {
                        s95Var.a();
                    }
                    int[] iArr = new int[1];
                    GLES20.glGenTextures(1, iArr, 0);
                    i1e.d();
                    int i2 = iArr[0];
                    i1e.a(bitmap.getWidth(), bitmap.getHeight());
                    i1e.b(3553, i2, 9729);
                    GLUtils.texImage2D(3553, 0, bitmap, 0);
                    i1e.d();
                    gx4 gx4Var = n05Var.a;
                    this.n = new s95(i2, -1, gx4Var.A, gx4Var.B);
                    if (Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                        oi3 oi3Var = this.h;
                        oi3Var.getClass();
                        Gainmap gainmap = bitmap.getGainmap();
                        gainmap.getClass();
                        oi3Var.m(gainmap);
                    }
                    if (this.f) {
                        oi3 oi3Var2 = this.h;
                        oi3Var2.getClass();
                        if (oi3Var2.a.c == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        tjf.q(z2);
                        oi3Var2.u = true;
                        oi3Var2.v = false;
                    }
                } catch (u95 e) {
                    throw jzc.a(e, -9223372036854775807L);
                }
            }
            this.r--;
            oi3 oi3Var3 = this.h;
            oi3Var3.getClass();
            l95 l95Var = this.e;
            s95 s95Var2 = this.n;
            s95Var2.getClass();
            oi3Var3.c(l95Var, s95Var2, j2);
            gx4 gx4Var2 = n05Var.a;
            int i3 = gx4Var2.A;
            int i4 = gx4Var2.B;
            LinkedHashMap linkedHashMap = pe3.a;
            synchronized (pe3.class) {
            }
            if (!xm0Var.c.b()) {
                this.w = false;
                ((xm0) this.d.remove()).a.recycle();
                if (this.d.isEmpty() && this.s) {
                    oi3 oi3Var4 = this.h;
                    oi3Var4.getClass();
                    oi3Var4.b();
                    pe3.c();
                    this.s = false;
                }
            }
        }
    }
}
