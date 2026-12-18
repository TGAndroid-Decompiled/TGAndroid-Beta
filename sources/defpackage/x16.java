package defpackage;
public final class x16 implements tc9, xia {
    public final Object a;

    public x16(Object obj) {
        this.a = obj;
    }

    public static x16 a(Object obj) {
        if (obj != null) {
            return new x16(obj);
        }
        ild.c("instance cannot be null");
        return null;
    }

    public final Object b() {
        if (n4e.b == null) {
            n4e.b = new Exception();
        }
        synchronized (n4e.a) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }

    @Override
    public final Object mo4get() {
        return this.a;
    }
}
