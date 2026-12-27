package defpackage;
public final class zze implements qhe {
    public final byte a;
    public final f0f b;

    public zze(f0f f0fVar, byte b) {
        this.a = b;
        this.b = f0fVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        f0f f0fVar = this.b;
        switch (b) {
            case 0:
                f0fVar.p0((qhe) obj);
                return;
            case 1:
                String str = (String) obj;
                if (str != null) {
                    x51.b0(f0fVar).f0(str, false);
                    return;
                }
                q51 I = x51.b0(f0fVar).I(2131623990, qo6.M0(2131742632, null), qo6.M0(2131742630, null));
                I.j = 5000;
                I.j();
                f0fVar.a.j3.O(true);
                return;
            default:
                f0fVar.m0((Boolean) obj);
                return;
        }
    }
}
