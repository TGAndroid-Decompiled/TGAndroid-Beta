package defpackage;

import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Build;
import java.util.LinkedHashMap;
import java.util.concurrent.LinkedBlockingQueue;
public final class zl0 extends vs2 {
    public final LinkedBlockingQueue d;
    public final f55 e;
    public final boolean f;
    public mf3 h;
    public m55 n;
    public int r;
    public boolean s;
    public boolean w;

    public zl0(f55 f55Var, qaf qafVar, boolean z) {
        super(qafVar);
        this.e = f55Var;
        this.d = new LinkedBlockingQueue();
        this.f = z;
    }

    @Override
    public final void C() {
        ((qaf) this.a).f(new xl0(this, (byte) 1), true);
    }

    @Override
    public final void e() {
        this.d.clear();
        this.w = false;
        this.s = false;
        this.r = 0;
        m55 m55Var = this.n;
        if (m55Var != null) {
            try {
                m55Var.a();
                this.n = null;
            } catch (o55 e) {
                throw laf.a(e, -9223372036854775807L);
            }
        }
        super.e();
    }

    @Override
    public final void i(final Bitmap bitmap, final jw4 jw4Var, final jv2 jv2Var) {
        ((qaf) this.a).f(new paf() {
            @Override
            public final void run() {
                jv2 jv2Var2 = jv2Var;
                evh.e("Bitmap queued but no timestamps provided.", jv2Var2.b());
                zl0 zl0Var = zl0.this;
                zl0Var.d.add(new yl0(bitmap, jw4Var, jv2Var2));
                zl0Var.u();
                zl0Var.s = false;
            }
        }, true);
    }

    @Override
    public final void l() {
        ((qaf) this.a).f(new xl0(this, (byte) 2), true);
    }

    @Override
    public final void q(mf3 mf3Var) {
        this.r = 0;
        this.h = mf3Var;
    }

    @Override
    public final void s() {
        ((qaf) this.a).f(new xl0(this, (byte) 0), true);
    }

    public final void u() {
        boolean z;
        boolean z2;
        if (!this.d.isEmpty() && this.r != 0) {
            yl0 yl0Var = (yl0) this.d.element();
            jw4 jw4Var = yl0Var.b;
            jv2 jv2Var = yl0Var.c;
            evh.q(jv2Var.b());
            long j = yl0Var.b.b;
            evh.q(jv2Var.b());
            int i = jv2Var.e;
            jv2Var.e = i + 1;
            long round = Math.round(jv2Var.b * i);
            if (round >= 0) {
                z = true;
            } else {
                z = false;
            }
            evh.q(z);
            long j2 = round + j;
            if (!this.w) {
                this.w = true;
                Bitmap bitmap = yl0Var.a;
                try {
                    m55 m55Var = this.n;
                    if (m55Var != null) {
                        m55Var.a();
                    }
                    int[] iArr = new int[1];
                    GLES20.glGenTextures(1, iArr, 0);
                    ncg.d();
                    int i2 = iArr[0];
                    ncg.a(bitmap.getWidth(), bitmap.getHeight());
                    ncg.b(3553, i2, 9729);
                    GLUtils.texImage2D(3553, 0, bitmap, 0);
                    ncg.d();
                    dt4 dt4Var = jw4Var.a;
                    this.n = new m55(i2, -1, dt4Var.A, dt4Var.B);
                    if (Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                        mf3 mf3Var = this.h;
                        mf3Var.getClass();
                        Gainmap gainmap = bitmap.getGainmap();
                        gainmap.getClass();
                        mf3Var.m(gainmap);
                    }
                    if (this.f) {
                        mf3 mf3Var2 = this.h;
                        mf3Var2.getClass();
                        if (mf3Var2.a.c == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        evh.q(z2);
                        mf3Var2.u = true;
                        mf3Var2.v = false;
                    }
                } catch (o55 e) {
                    throw laf.a(e, -9223372036854775807L);
                }
            }
            this.r--;
            mf3 mf3Var3 = this.h;
            mf3Var3.getClass();
            f55 f55Var = this.e;
            m55 m55Var2 = this.n;
            m55Var2.getClass();
            mf3Var3.c(f55Var, m55Var2, j2);
            dt4 dt4Var2 = jw4Var.a;
            int i3 = dt4Var2.A;
            int i4 = dt4Var2.B;
            LinkedHashMap linkedHashMap = mb3.a;
            synchronized (mb3.class) {
            }
            if (!yl0Var.c.b()) {
                this.w = false;
                ((yl0) this.d.remove()).a.recycle();
                if (this.d.isEmpty() && this.s) {
                    mf3 mf3Var4 = this.h;
                    mf3Var4.getClass();
                    mf3Var4.b();
                    mb3.c();
                    this.s = false;
                }
            }
        }
    }
}
