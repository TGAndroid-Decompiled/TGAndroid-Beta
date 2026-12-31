package defpackage;

import android.graphics.Bitmap;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicInteger;
public final class xba implements sw9 {
    public final sw9 a;
    public final int b;
    public long c;
    public final yba d;

    public xba(yba ybaVar, sw9 sw9Var, int i) {
        this.d = ybaVar;
        this.a = sw9Var;
        this.b = i;
    }

    @Override
    public final Surface a() {
        return this.a.a();
    }

    @Override
    public final ia3 b() {
        return this.a.b();
    }

    @Override
    public final int d() {
        return this.a.d();
    }

    @Override
    public final int e(Bitmap bitmap, vt2 vt2Var) {
        return this.a.e(bitmap, vt2Var.a());
    }

    @Override
    public final void f() {
        yba ybaVar = this.d;
        AtomicInteger atomicInteger = ybaVar.k;
        atomicInteger.decrementAndGet();
        if (ybaVar.j()) {
            this.a.f();
        } else if (atomicInteger.get() == 0) {
            ybaVar.f.f(new d5a(this, (byte) 13));
        }
    }

    @Override
    public final boolean g() {
        sw9 sw9Var = this.a;
        ia3 b = sw9Var.b();
        b.getClass();
        if (b.isEndOfStream()) {
            yba ybaVar = this.d;
            ybaVar.k.decrementAndGet();
            if (!ybaVar.j()) {
                if (this.b == 1 && ybaVar.p) {
                    a7i.q(sw9Var.g());
                } else {
                    b.clear();
                    b.e = 0L;
                }
                if (ybaVar.k.get() == 0) {
                    ybaVar.f.f(new d5a(this, (byte) 13));
                }
                return true;
            }
        }
        a7i.q(sw9Var.g());
        return true;
    }

    @Override
    public final boolean h(long j) {
        return this.a.h(j);
    }
}
