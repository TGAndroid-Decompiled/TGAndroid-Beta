package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
public final class zf7 implements Consumer {
    public final xi7 a;
    public final long b;

    public zf7(xi7 xi7Var, long j) {
        this.a = xi7Var;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        xi7 xi7Var = this.a;
        xi7Var.getClass();
        bm.f3(new qd7(xi7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
