package defpackage;

import android.content.Context;
import j$.util.function.IntConsumer$CC;
import java.lang.ref.WeakReference;
import java.util.function.IntConsumer;
public final class y74 {
    public final WeakReference a;
    public final x74 b;
    public final z74 c;

    public y74(z74 z74Var, Context context) {
        this.c = z74Var;
        this.a = new WeakReference(context);
        ?? r0 = new IntConsumer() {
            @Override
            public final void accept(int i) {
                z74 z74Var2 = y74.this.c;
                if (z74Var2.i0) {
                    return;
                }
                z74Var2.m1(1, 19, Integer.valueOf(i));
            }

            public final IntConsumer andThen(IntConsumer intConsumer) {
                return IntConsumer$CC.$default$andThen(this, intConsumer);
            }
        };
        this.b = r0;
        context.registerDeviceIdChangeListener(new sf2(z74Var.v.a(z74Var.t, null), (byte) 1), r0);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
