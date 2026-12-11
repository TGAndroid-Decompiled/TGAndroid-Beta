package defpackage;

import android.media.MediaFormat;
public final class w84 implements anc, co8 {
    public anc a;
    public w84 b;

    public final void a() {
        w84 w84Var = this.b;
        if (w84Var != null) {
            w84Var.a();
        }
    }

    @Override
    public final void b(long j, long j2, sr4 sr4Var, MediaFormat mediaFormat) {
        anc ancVar = this.a;
        if (ancVar != null) {
            ancVar.b(j, j2, sr4Var, mediaFormat);
        }
    }

    public final void c() {
        w84 w84Var = this.b;
        if (w84Var != null) {
            w84Var.c();
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i != 7) {
            if (i != 8) {
                if (i != 10000 || obj == null) {
                    return;
                }
                odc.d();
                return;
            }
            this.b = (w84) obj;
            return;
        }
        this.a = (anc) obj;
    }
}
