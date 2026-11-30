package defpackage;

import android.media.MediaFormat;
public final class x64 implements jhc, ni8 {
    public jhc a;
    public x64 b;

    public final void a() {
        x64 x64Var = this.b;
        if (x64Var != null) {
            x64Var.a();
        }
    }

    @Override
    public final void b(long j, long j2, ip4 ip4Var, MediaFormat mediaFormat) {
        jhc jhcVar = this.a;
        if (jhcVar != null) {
            jhcVar.b(j, j2, ip4Var, mediaFormat);
        }
    }

    public final void c() {
        x64 x64Var = this.b;
        if (x64Var != null) {
            x64Var.c();
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i != 7) {
            if (i != 8) {
                if (i != 10000 || obj == null) {
                    return;
                }
                wtb.o();
                return;
            }
            this.b = (x64) obj;
            return;
        }
        this.a = (jhc) obj;
    }
}
