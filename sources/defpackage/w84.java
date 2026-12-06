package defpackage;

import android.content.Context;
import j$.util.function.IntConsumer$CC;
import java.lang.ref.WeakReference;
import java.util.function.IntConsumer;
public final class w84 {
    public final WeakReference a;
    public final v84 b;
    public final x84 c;

    public w84(x84 x84Var, Context context) {
        this.c = x84Var;
        this.a = new WeakReference(context);
        ?? r0 = new IntConsumer() {
            @Override
            public final void accept(int i) {
                x84 x84Var2 = w84.this.c;
                if (x84Var2.i0) {
                    return;
                }
                x84Var2.m1(1, 19, Integer.valueOf(i));
            }

            public final IntConsumer andThen(IntConsumer intConsumer) {
                return IntConsumer$CC.$default$andThen(this, intConsumer);
            }
        };
        this.b = r0;
        context.registerDeviceIdChangeListener(new kg2(x84Var.v.a(x84Var.t, null), (byte) 1), r0);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
