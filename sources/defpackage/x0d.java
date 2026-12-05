package defpackage;
public final class x0d implements fkc {
    public final byte a;
    public final c1d b;

    public x0d(c1d c1dVar, byte b) {
        this.a = b;
        this.b = c1dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        c1d c1dVar = this.b;
        switch (b) {
            case 0:
                c1dVar.h0((fkc) obj);
                return;
            case 1:
                String str = (String) obj;
                if (str != null) {
                    c41.b0(c1dVar).f0(str, false);
                    return;
                }
                u31 I = c41.b0(c1dVar).I(2131623990, ag6.M0(2131742780, null), ag6.M0(2131742778, null));
                I.j = 5000;
                I.j();
                c1dVar.a.g3.O(true);
                return;
            default:
                c1dVar.e0((Boolean) obj);
                return;
        }
    }
}
