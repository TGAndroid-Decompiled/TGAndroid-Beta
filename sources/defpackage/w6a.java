package defpackage;

import android.view.Surface;
public final class w6a implements c8a {
    public final x6a a;
    public final c8a b;

    public w6a(x6a x6aVar, c8a c8aVar) {
        this.a = x6aVar;
        this.b = c8aVar;
    }

    @Override
    public final void a(int i, int i2) {
        if (this.a.Z != i || this.a.a0 != i2) {
            this.a.Z = i;
            this.a.a0 = i2;
            cm.f3(new w0a(this, (byte) 9));
        }
        this.b.a(i, i2);
    }

    @Override
    public final boolean b() {
        return this.b.b();
    }

    @Override
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}
