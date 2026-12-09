package defpackage;

import android.net.Uri;
public final class wi8 implements glc {
    public final byte a;
    public final bj8 b;
    public final boolean c;

    public wi8(bj8 bj8Var, boolean z, byte b) {
        this.a = b;
        this.b = bj8Var;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        bj8 bj8Var = this.b;
        Uri uri = (Uri) obj;
        switch (b) {
            case 0:
                m41.F(bj8Var.b.f0, z).j();
                return;
            default:
                m41.F(bj8Var.b.f0, z).j();
                return;
        }
    }
}
