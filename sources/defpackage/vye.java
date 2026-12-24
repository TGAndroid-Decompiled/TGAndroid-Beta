package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class vye {
    public static final sr6 i = new sr6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final xsa a;
    public final p6e b;
    public final kzd c;
    public Long e;
    public nqc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public vye(Context context, hj4 hj4Var, xsa xsaVar, p6e p6eVar, kzd kzdVar) {
        this.a = xsaVar;
        this.b = p6eVar;
        this.c = kzdVar;
    }

    public final void a(final mwf mwfVar, final int i2) {
        this.f.execute(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.nre.run():void");
            }
        });
    }
}
