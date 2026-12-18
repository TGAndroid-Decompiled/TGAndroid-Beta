package defpackage;

import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Build;
import java.util.LinkedHashMap;
import java.util.concurrent.LinkedBlockingQueue;
public final class yl0 extends pu2 {
    public final LinkedBlockingQueue d;
    public final e85 e;
    public final boolean f;
    public lh3 h;
    public l85 n;
    public int r;
    public boolean s;
    public boolean w;

    public yl0(e85 e85Var, pyc pycVar, boolean z) {
        super(pycVar);
        this.e = e85Var;
        this.d = new LinkedBlockingQueue();
        this.f = z;
    }

    @Override
    public final void G() {
        ((pyc) this.a).f(new wl0(this, (byte) 1), true);
    }

    @Override
    public final void e() {
        this.d.clear();
        this.w = false;
        this.s = false;
        this.r = 0;
        l85 l85Var = this.n;
        if (l85Var != null) {
            try {
                l85Var.a();
                this.n = null;
            } catch (n85 e) {
                throw kyc.a(e, -9223372036854775807L);
            }
        }
        super.e();
    }

    @Override
    public final void i(final Bitmap bitmap, final kz4 kz4Var, final gx2 gx2Var) {
        ((pyc) this.a).f(new oyc() {
            @Override
            public final void run() {
                gx2 gx2Var2 = gx2Var;
                nif.e("Bitmap queued but no timestamps provided.", gx2Var2.b());
                yl0 yl0Var = yl0.this;
                yl0Var.d.add(new xl0(bitmap, kz4Var, gx2Var2));
                yl0Var.u();
                yl0Var.s = false;
            }
        }, true);
    }

    @Override
    public final void l() {
        ((pyc) this.a).f(new wl0(this, (byte) 2), true);
    }

    @Override
    public final void q(lh3 lh3Var) {
        this.r = 0;
        this.h = lh3Var;
    }

    @Override
    public final void s() {
        ((pyc) this.a).f(new wl0(this, (byte) 0), true);
    }

    public final void u() {
        boolean z;
        boolean z2;
        if (!this.d.isEmpty() && this.r != 0) {
            xl0 xl0Var = (xl0) this.d.element();
            kz4 kz4Var = xl0Var.b;
            gx2 gx2Var = xl0Var.c;
            nif.q(gx2Var.b());
            long j = xl0Var.b.b;
            nif.q(gx2Var.b());
            int i = gx2Var.e;
            gx2Var.e = i + 1;
            long round = Math.round(gx2Var.b * i);
            if (round >= 0) {
                z = true;
            } else {
                z = false;
            }
            nif.q(z);
            long j2 = round + j;
            if (!this.w) {
                this.w = true;
                Bitmap bitmap = xl0Var.a;
                try {
                    l85 l85Var = this.n;
                    if (l85Var != null) {
                        l85Var.a();
                    }
                    int[] iArr = new int[1];
                    GLES20.glGenTextures(1, iArr, 0);
                    c0e.d();
                    int i2 = iArr[0];
                    c0e.a(bitmap.getWidth(), bitmap.getHeight());
                    c0e.b(3553, i2, 9729);
                    GLUtils.texImage2D(3553, 0, bitmap, 0);
                    c0e.d();
                    ew4 ew4Var = kz4Var.a;
                    this.n = new l85(i2, -1, ew4Var.A, ew4Var.B);
                    if (Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                        lh3 lh3Var = this.h;
                        lh3Var.getClass();
                        Gainmap gainmap = bitmap.getGainmap();
                        gainmap.getClass();
                        lh3Var.m(gainmap);
                    }
                    if (this.f) {
                        lh3 lh3Var2 = this.h;
                        lh3Var2.getClass();
                        if (lh3Var2.a.c == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        nif.q(z2);
                        lh3Var2.u = true;
                        lh3Var2.v = false;
                    }
                } catch (n85 e) {
                    throw kyc.a(e, -9223372036854775807L);
                }
            }
            this.r--;
            lh3 lh3Var3 = this.h;
            lh3Var3.getClass();
            e85 e85Var = this.e;
            l85 l85Var2 = this.n;
            l85Var2.getClass();
            lh3Var3.c(e85Var, l85Var2, j2);
            ew4 ew4Var2 = kz4Var.a;
            int i3 = ew4Var2.A;
            int i4 = ew4Var2.B;
            LinkedHashMap linkedHashMap = nd3.a;
            synchronized (nd3.class) {
            }
            if (!xl0Var.c.b()) {
                this.w = false;
                ((xl0) this.d.remove()).a.recycle();
                if (this.d.isEmpty() && this.s) {
                    lh3 lh3Var4 = this.h;
                    lh3Var4.getClass();
                    lh3Var4.b();
                    nd3.c();
                    this.s = false;
                }
            }
        }
    }
}
