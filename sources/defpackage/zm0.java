package defpackage;

import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Build;
import java.util.LinkedHashMap;
import java.util.concurrent.LinkedBlockingQueue;
public final class zm0 extends sv2 {
    public final LinkedBlockingQueue d;
    public final n95 e;
    public final boolean f;
    public qi3 h;
    public u95 n;
    public int r;
    public boolean s;
    public boolean w;

    public zm0(n95 n95Var, a1d a1dVar, boolean z) {
        super(a1dVar);
        this.e = n95Var;
        this.d = new LinkedBlockingQueue();
        this.f = z;
    }

    @Override
    public final void J() {
        ((a1d) this.a).f(new xm0(this, (byte) 1), true);
    }

    @Override
    public final void e() {
        this.d.clear();
        this.w = false;
        this.s = false;
        this.r = 0;
        u95 u95Var = this.n;
        if (u95Var != null) {
            try {
                u95Var.a();
                this.n = null;
            } catch (w95 e) {
                throw v0d.a(e, -9223372036854775807L);
            }
        }
        super.e();
    }

    @Override
    public final void i(final Bitmap bitmap, final p05 p05Var, final jy2 jy2Var) {
        ((a1d) this.a).f(new z0d() {
            @Override
            public final void run() {
                jy2 jy2Var2 = jy2Var;
                alf.e("Bitmap queued but no timestamps provided.", jy2Var2.b());
                zm0 zm0Var = zm0.this;
                zm0Var.d.add(new ym0(bitmap, p05Var, jy2Var2));
                zm0Var.u();
                zm0Var.s = false;
            }
        }, true);
    }

    @Override
    public final void l() {
        ((a1d) this.a).f(new xm0(this, (byte) 2), true);
    }

    @Override
    public final void q(qi3 qi3Var) {
        this.r = 0;
        this.h = qi3Var;
    }

    @Override
    public final void s() {
        ((a1d) this.a).f(new xm0(this, (byte) 0), true);
    }

    public final void u() {
        boolean z;
        boolean z2;
        if (!this.d.isEmpty() && this.r != 0) {
            ym0 ym0Var = (ym0) this.d.element();
            p05 p05Var = ym0Var.b;
            jy2 jy2Var = ym0Var.c;
            alf.q(jy2Var.b());
            long j = ym0Var.b.b;
            alf.q(jy2Var.b());
            int i = jy2Var.e;
            jy2Var.e = i + 1;
            long round = Math.round(jy2Var.b * i);
            if (round >= 0) {
                z = true;
            } else {
                z = false;
            }
            alf.q(z);
            long j2 = round + j;
            if (!this.w) {
                this.w = true;
                Bitmap bitmap = ym0Var.a;
                try {
                    u95 u95Var = this.n;
                    if (u95Var != null) {
                        u95Var.a();
                    }
                    int[] iArr = new int[1];
                    GLES20.glGenTextures(1, iArr, 0);
                    q2e.d();
                    int i2 = iArr[0];
                    q2e.a(bitmap.getWidth(), bitmap.getHeight());
                    q2e.b(3553, i2, 9729);
                    GLUtils.texImage2D(3553, 0, bitmap, 0);
                    q2e.d();
                    ix4 ix4Var = p05Var.a;
                    this.n = new u95(i2, -1, ix4Var.A, ix4Var.B);
                    if (Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                        qi3 qi3Var = this.h;
                        qi3Var.getClass();
                        Gainmap gainmap = bitmap.getGainmap();
                        gainmap.getClass();
                        qi3Var.m(gainmap);
                    }
                    if (this.f) {
                        qi3 qi3Var2 = this.h;
                        qi3Var2.getClass();
                        if (qi3Var2.a.c == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        alf.q(z2);
                        qi3Var2.u = true;
                        qi3Var2.v = false;
                    }
                } catch (w95 e) {
                    throw v0d.a(e, -9223372036854775807L);
                }
            }
            this.r--;
            qi3 qi3Var3 = this.h;
            qi3Var3.getClass();
            n95 n95Var = this.e;
            u95 u95Var2 = this.n;
            u95Var2.getClass();
            qi3Var3.c(n95Var, u95Var2, j2);
            ix4 ix4Var2 = p05Var.a;
            int i3 = ix4Var2.A;
            int i4 = ix4Var2.B;
            LinkedHashMap linkedHashMap = re3.a;
            synchronized (re3.class) {
            }
            if (!ym0Var.c.b()) {
                this.w = false;
                ((ym0) this.d.remove()).a.recycle();
                if (this.d.isEmpty() && this.s) {
                    qi3 qi3Var4 = this.h;
                    qi3Var4.getClass();
                    qi3Var4.b();
                    re3.c();
                    this.s = false;
                }
            }
        }
    }
}
