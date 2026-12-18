package defpackage;

import java.util.Iterator;
public final class yu4 extends zu4 {
    public final Iterable[] a;

    public yu4(Iterable[] iterableArr) {
        this.a = iterableArr;
    }

    @Override
    public final Iterator iterator() {
        xu4 xu4Var = new xu4(this, this.a.length);
        ?? obj = new Object();
        obj.b = i66.e;
        obj.c = xu4Var;
        return obj;
    }
}
