package defpackage;
public final class x1d implements glc {
    public final byte a;
    public final c2d b;

    public x1d(c2d c2dVar, byte b) {
        this.a = b;
        this.b = c2dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        c2d c2dVar = this.b;
        switch (b) {
            case 0:
                c2dVar.h0((glc) obj);
                return;
            case 1:
                String str = (String) obj;
                if (str != null) {
                    m41.b0(c2dVar).f0(str, false);
                    return;
                }
                e41 I = m41.b0(c2dVar).I(2131623990, kh6.M0(2131742772, null), kh6.M0(2131742770, null));
                I.j = 5000;
                I.j();
                c2dVar.a.h3.O(true);
                return;
            default:
                c2dVar.e0((Boolean) obj);
                return;
        }
    }
}
