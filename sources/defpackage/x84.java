package defpackage;

import android.media.MediaFormat;
public final class x84 implements lnc, mo8 {
    public lnc a;
    public x84 b;

    public final void a() {
        x84 x84Var = this.b;
        if (x84Var != null) {
            x84Var.a();
        }
    }

    @Override
    public final void b(long j, long j2, ur4 ur4Var, MediaFormat mediaFormat) {
        lnc lncVar = this.a;
        if (lncVar != null) {
            lncVar.b(j, j2, ur4Var, mediaFormat);
        }
    }

    public final void c() {
        x84 x84Var = this.b;
        if (x84Var != null) {
            x84Var.c();
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i != 7) {
            if (i != 8) {
                if (i != 10000 || obj == null) {
                    return;
                }
                ffc.d();
                return;
            }
            this.b = (x84) obj;
            return;
        }
        this.a = (lnc) obj;
    }
}
