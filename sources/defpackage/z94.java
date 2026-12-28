package defpackage;

import android.media.MediaFormat;
public final class z94 implements kaf, xo8 {
    public kaf a;
    public z94 b;

    @Override
    public final void a(long j, long j2, dt4 dt4Var, MediaFormat mediaFormat) {
        kaf kafVar = this.a;
        if (kafVar != null) {
            kafVar.a(j, j2, dt4Var, mediaFormat);
        }
    }

    public final void b() {
        z94 z94Var = this.b;
        if (z94Var != null) {
            z94Var.b();
        }
    }

    public final void c() {
        z94 z94Var = this.b;
        if (z94Var != null) {
            z94Var.c();
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i != 7) {
            if (i != 8) {
                if (i != 10000 || obj == null) {
                    return;
                }
                wte.g();
                return;
            }
            this.b = (z94) obj;
            return;
        }
        this.a = (kaf) obj;
    }
}
