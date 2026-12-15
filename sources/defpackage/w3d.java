package defpackage;
public final class w3d implements cnc {
    public final byte a;
    public final b4d b;

    public w3d(b4d b4dVar, byte b) {
        this.a = b;
        this.b = b4dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        b4d b4dVar = this.b;
        switch (b) {
            case 0:
                b4dVar.i0((cnc) obj);
                return;
            case 1:
                String str = (String) obj;
                if (str != null) {
                    m41.b0(b4dVar).f0(str, false);
                    return;
                }
                e41 I = m41.b0(b4dVar).I(2131623990, ki6.M0(2131742741, null), ki6.M0(2131742739, null));
                I.j = 5000;
                I.j();
                b4dVar.a.h3.O(true);
                return;
            default:
                b4dVar.f0((Boolean) obj);
                return;
        }
    }
}
