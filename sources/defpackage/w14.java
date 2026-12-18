package defpackage;
public final class w14 extends ojf {
    public final byte a;
    public final Object b;

    public w14(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((z14) obj).n3 = false;
                return;
            case 1:
                ((pz7) obj).m2();
                return;
            case 2:
                ((rf9) obj).w = false;
                return;
            default:
                ((iia) obj).B1 = false;
                return;
        }
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((z14) obj).n3 = true;
                return;
            case 3:
                ((iia) obj).B1 = true;
                return;
            default:
                return;
        }
    }
}
