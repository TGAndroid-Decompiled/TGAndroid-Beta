package defpackage;

import android.media.MediaFormat;
public final class z64 implements ric, vj8 {
    public ric a;
    public z64 b;

    public final void a() {
        z64 z64Var = this.b;
        if (z64Var != null) {
            z64Var.a();
        }
    }

    @Override
    public final void b(long j, long j2, np4 np4Var, MediaFormat mediaFormat) {
        ric ricVar = this.a;
        if (ricVar != null) {
            ricVar.b(j, j2, np4Var, mediaFormat);
        }
    }

    public final void c() {
        z64 z64Var = this.b;
        if (z64Var != null) {
            z64Var.c();
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i != 7) {
            if (i != 8) {
                if (i != 10000 || obj == null) {
                    return;
                }
                fhc.d();
                return;
            }
            this.b = (z64) obj;
            return;
        }
        this.a = (ric) obj;
    }
}
