package defpackage;
public final class yw5 implements z59, dba {
    public final Object a;

    public yw5(Object obj) {
        this.a = obj;
    }

    public static yw5 a(Object obj) {
        if (obj != null) {
            return new yw5(obj);
        }
        zad.f("instance cannot be null");
        return null;
    }

    @Override
    public final Object mo22get() {
        return this.a;
    }
}
