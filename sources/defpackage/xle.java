package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class xle {
    public static final bl6 i = new bl6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final gja a;
    public final qtd b;
    public final imd c;
    public Long e;
    public ofc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public xle(Context context, pe4 pe4Var, gja gjaVar, qtd qtdVar, imd imdVar) {
        this.a = gjaVar;
        this.b = qtdVar;
        this.c = imdVar;
    }

    public final void a(final pjf pjfVar, final int i2) {
        this.f.execute(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.oee.run():void");
            }
        });
    }
}
