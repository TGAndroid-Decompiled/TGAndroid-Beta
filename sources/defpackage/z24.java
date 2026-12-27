package defpackage;
public final class z24 extends i5h {
    public final byte a;
    public final Object b;

    public z24(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((c34) obj).m3 = false;
                return;
            case 1:
                ((y08) obj).m2();
                return;
            case 2:
                ((fh9) obj).w = false;
                return;
            default:
                ((pja) obj).B1 = false;
                return;
        }
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((c34) obj).m3 = true;
                return;
            case 3:
                ((pja) obj).B1 = true;
                return;
            default:
                return;
        }
    }
}
