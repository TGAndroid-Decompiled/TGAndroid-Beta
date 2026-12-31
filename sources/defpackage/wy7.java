package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class wy7 implements Runnable {
    public final yua H;
    public final Context a;
    public final int b;
    public final nxc c;
    public final long d;
    public final wue e;
    public final yjf f;
    public final j41 h;
    public final long n;
    public final TLRPC.TL_textWithEntities r;
    public final boolean s;
    public final Runnable w;
    public final Runnable x;
    public final nv8 y;

    public wy7(Context context, int i, nxc nxcVar, long j, wue wueVar, yjf yjfVar, j41 j41Var, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, Runnable runnable, Runnable runnable2, nv8 nv8Var, yua yuaVar) {
        this.a = context;
        this.b = i;
        this.c = nxcVar;
        this.d = j;
        this.e = wueVar;
        this.f = yjfVar;
        this.h = j41Var;
        this.n = j2;
        this.r = tL_textWithEntities;
        this.s = z;
        this.w = runnable;
        this.x = runnable2;
        this.y = nv8Var;
        this.H = yuaVar;
    }

    @Override
    public final void run() {
        Context context = this.a;
        int i = this.b;
        long j = this.n;
        TLRPC.TL_textWithEntities tL_textWithEntities = this.r;
        boolean z = this.s;
        wue wueVar = this.e;
        yjf yjfVar = this.f;
        j41 j41Var = this.h;
        cz7 cz7Var = new cz7(context, i, j, tL_textWithEntities, z, wueVar, yjfVar, j41Var, this.w, this.x, this.y, this.H);
        nxc nxcVar = this.c;
        Boolean valueOf = Boolean.valueOf(nxcVar.fixed_sale);
        yjfVar.a(Boolean.TRUE);
        ?? tLMethod = new TLMethod();
        tLMethod.slug = nxcVar.slug;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new j65(yjfVar, i, context, wueVar, j41Var, valueOf, this.d, cz7Var));
    }
}
