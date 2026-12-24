package defpackage;
public final class z06 extends u06 {
    @Override
    public final v06 a(Object obj) {
        c(obj);
        return this;
    }

    public final void f(Object... objArr) {
        int length = objArr.length;
        ljf.a(length, objArr);
        e(length);
        System.arraycopy(objArr, 0, this.a, this.b, length);
        this.b += length;
    }

    public final zq9 g() {
        this.c = true;
        return b16.o(this.b, this.a);
    }
}
