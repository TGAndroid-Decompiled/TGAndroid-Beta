package defpackage;

import android.media.MediaFormat;
public final class z74 implements jmf, vl8 {
    public jmf a;
    public z74 b;

    @Override
    public final void a(long j, long j2, qq4 qq4Var, MediaFormat mediaFormat) {
        jmf jmfVar = this.a;
        if (jmfVar != null) {
            jmfVar.a(j, j2, qq4Var, mediaFormat);
        }
    }

    public final void b() {
        z74 z74Var = this.b;
        if (z74Var != null) {
            z74Var.b();
        }
    }

    public final void c() {
        z74 z74Var = this.b;
        if (z74Var != null) {
            z74Var.c();
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i != 7) {
            if (i != 8) {
                if (i != 10000 || obj == null) {
                    return;
                }
                v8f.e();
                return;
            }
            this.b = (z74) obj;
            return;
        }
        this.a = (jmf) obj;
    }
}
