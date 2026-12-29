package defpackage;

import android.graphics.Bitmap;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicLong;
public final class zdf implements jd5 {
    public final aff a;
    public final int b;
    public final long c;
    public final AtomicLong d = new AtomicLong();

    public zdf(aff affVar, int i, long j) {
        this.a = affVar;
        this.b = i;
        this.c = j;
    }

    @Override
    public final Surface a() {
        return this.a.j(this.b);
    }

    @Override
    public final xb3 b() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void c(ky3 ky3Var, long j, et4 et4Var, boolean z) {
        boolean z2;
        int i;
        String scheme;
        p07 p07Var = ky3Var.a.b;
        if (p07Var == null || (scheme = p07Var.a.getScheme()) == null) {
            z2 = false;
        } else {
            z2 = scheme.equals("transformer_surface_asset");
        }
        long b = ky3Var.b(j);
        AtomicLong atomicLong = this.d;
        if (et4Var != null) {
            if (et4Var.G % 180 != 0) {
                dt4 a = et4Var.a();
                a.z = et4Var.B;
                a.A = et4Var.A;
                a.F = 0;
                et4Var = new et4(a);
            }
            et4 et4Var2 = et4Var;
            if (z2) {
                i = 4;
            } else {
                String str = et4Var2.t;
                str.getClass();
                if (xn7.k(str)) {
                    i = 2;
                } else if (str.equals("video/raw")) {
                    i = 3;
                } else if (xn7.m(str)) {
                    i = 1;
                } else {
                    ej6.j("MIME type not supported ".concat(str));
                    return;
                }
            }
            this.a.l(this.b, i, et4Var2, ky3Var.f.b, atomicLong.get() + this.c);
        }
        atomicLong.addAndGet(b);
    }

    @Override
    public final int d() {
        return this.a.g(this.b);
    }

    @Override
    public final int e(Bitmap bitmap, kv2 kv2Var) {
        if (this.a.n(this.b, bitmap, kv2Var)) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void f() {
        this.a.q(this.b);
    }

    @Override
    public final boolean g() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean h(long j) {
        return this.a.f(this.b);
    }
}
