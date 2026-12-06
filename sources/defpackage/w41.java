package defpackage;
public final class w41 {
    public final Object a;
    public final String b;

    public w41(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final String a() {
        return "[" + this.b + ", " + z41.i(this.a.getClass()) + "]";
    }

    public final String toString() {
        return a();
    }
}
