package defpackage;
public final class y22 implements d32 {
    public final byte a;
    public final s8d b;

    public y22(s8d s8dVar, byte b) {
        this.a = b;
        this.b = s8dVar;
    }

    @Override
    public final String run() {
        oc8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        s8d s8dVar = this.b;
        switch (b) {
            case 0:
                g = oc8.g();
                sb = new StringBuilder("+");
                str = s8dVar.phone;
                break;
            default:
                g = oc8.g();
                sb = new StringBuilder("+");
                str = s8dVar.phone;
                break;
        }
        return loa.m(sb, str, g);
    }
}
