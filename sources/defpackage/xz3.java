package defpackage;
public final class xz3 extends awh {
    public final byte a;
    public final Object b;

    public xz3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a04) obj).m3 = false;
                return;
            case 1:
                ((t54) obj).j0 = false;
                return;
            case 2:
                ((st7) obj).m2();
                return;
            case 3:
                ((g89) obj).w = false;
                return;
            default:
                ((v9a) obj).B1 = false;
                return;
        }
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a04) obj).m3 = true;
                return;
            case 1:
                ((t54) obj).j0 = true;
                return;
            case 2:
            case 3:
            default:
                return;
            case 4:
                ((v9a) obj).B1 = true;
                return;
        }
    }
}
