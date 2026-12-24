package defpackage;

import android.content.Context;
import j$.util.function.IntConsumer$CC;
import java.lang.ref.WeakReference;
import java.util.function.IntConsumer;
public final class zd4 {
    public final WeakReference a;
    public final xd4 b;
    public final ae4 c;

    public zd4(ae4 ae4Var, Context context) {
        this.c = ae4Var;
        this.a = new WeakReference(context);
        ?? r0 = new IntConsumer() {
            @Override
            public final void accept(int i) {
                ae4 ae4Var2 = zd4.this.c;
                if (ae4Var2.i0) {
                    return;
                }
                ae4Var2.n1(1, 19, Integer.valueOf(i));
            }

            public final IntConsumer andThen(IntConsumer intConsumer) {
                return IntConsumer$CC.$default$andThen(this, intConsumer);
            }
        };
        this.b = r0;
        context.registerDeviceIdChangeListener(new yd4(ae4Var.v.a(ae4Var.t, null), (byte) 0), r0);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
