package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class zle {
    public static final cl6 i = new cl6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final hja a;
    public final std b;
    public final kmd c;
    public Long e;
    public qfc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public zle(Context context, qe4 qe4Var, hja hjaVar, std stdVar, kmd kmdVar) {
        this.a = hjaVar;
        this.b = stdVar;
        this.c = kmdVar;
    }

    public final void a(final rjf rjfVar, final int i2) {
        this.f.execute(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.qee.run():void");
            }
        });
    }
}
