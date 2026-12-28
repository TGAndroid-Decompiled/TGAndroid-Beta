package defpackage;
public final class x95 implements w7f {
    public final byte a;
    public final w7f b;

    public x95(w7f w7fVar, byte b) {
        this.a = b;
        this.b = w7fVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        w7f w7fVar = this.b;
        switch (b) {
            case 0:
                w7fVar.a((oa5) obj, (String) obj2);
                return;
            default:
                w7fVar.a((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
