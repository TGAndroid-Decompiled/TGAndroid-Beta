package defpackage;
public final class vw5 implements v59, zaa {
    public final Object a;

    public vw5(Object obj) {
        this.a = obj;
    }

    public static vw5 a(Object obj) {
        if (obj != null) {
            return new vw5(obj);
        }
        oad.f("instance cannot be null");
        return null;
    }

    @Override
    public final Object mo21get() {
        return this.a;
    }
}
