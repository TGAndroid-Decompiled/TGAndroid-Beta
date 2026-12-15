package defpackage;
public final class zy3 extends i8f {
    public final byte a;
    public final Object b;

    public zy3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((dz3) obj).k3 = false;
                return;
            case 1:
                ((jt7) obj).f2();
                return;
            case 2:
                ((q89) obj).w = false;
                return;
            default:
                ((jaa) obj).y1 = false;
                return;
        }
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((dz3) obj).k3 = true;
                return;
            case 3:
                ((jaa) obj).y1 = true;
                return;
            default:
                return;
        }
    }
}
