package defpackage;

import android.graphics.Bitmap;
public final class zk0 extends yb3 {
    public Bitmap a;
    public final bl0 b;

    public zk0(bl0 bl0Var) {
        this.b = bl0Var;
    }

    @Override
    public final void clear() {
        this.a = null;
        super.clear();
    }

    @Override
    public final void release() {
        this.b.o(this);
    }
}
