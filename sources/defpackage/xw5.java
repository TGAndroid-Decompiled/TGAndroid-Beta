package defpackage;
public final class xw5 implements y59, cba {
    public final Object a;

    public xw5(Object obj) {
        this.a = obj;
    }

    public static xw5 a(Object obj) {
        if (obj != null) {
            return new xw5(obj);
        }
        xad.f("instance cannot be null");
        return null;
    }

    @Override
    public final Object mo22get() {
        return this.a;
    }
}
