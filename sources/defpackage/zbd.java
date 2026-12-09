package defpackage;
public final class zbd implements glc {
    public final byte a;
    public final Object b;

    public zbd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                bcd bcdVar = (bcd) obj2;
                if (((i36) obj) == i36.d && ((b = bcdVar.s) == 2 || b == 3)) {
                    bcdVar.s = (byte) 1;
                }
                bcdVar.h.run();
                return;
            default:
                Object[] objArr = (Object[]) obj;
                ((yh3) obj2).k0(true);
                return;
        }
    }
}
