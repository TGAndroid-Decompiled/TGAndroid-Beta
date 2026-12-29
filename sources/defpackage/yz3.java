package defpackage;
public final class yz3 extends rzh {
    public final byte a;
    public final Object b;

    public yz3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((b04) obj).m3 = false;
                return;
            case 1:
                ((u54) obj).j0 = false;
                return;
            case 2:
                ((xu7) obj).m2();
                return;
            case 3:
                ((z99) obj).w = false;
                return;
            default:
                ((qba) obj).B1 = false;
                return;
        }
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((b04) obj).m3 = true;
                return;
            case 1:
                ((u54) obj).j0 = true;
                return;
            case 2:
            case 3:
            default:
                return;
            case 4:
                ((qba) obj).B1 = true;
                return;
        }
    }
}
