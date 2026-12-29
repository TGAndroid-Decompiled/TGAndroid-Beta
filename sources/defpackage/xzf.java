package defpackage;

import org.telegram.tgnet.RequestTimeDelegate;
public final class xzf implements RequestTimeDelegate {
    public final zzf a;
    public final yzf b;

    public xzf(zzf zzfVar, yzf yzfVar) {
        this.a = zzfVar;
        this.b = yzfVar;
    }

    @Override
    public final void run(long j) {
        nm.h3(new l3a(this.a, this.b, j, (byte) 21));
    }
}
