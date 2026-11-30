package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class yj4 implements zec {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public yj4(int i, c cVar, String str, byte[] bArr, byte[] bArr2, TL_wallet.sendTransfer sendtransfer, k65 k65Var) {
        this.b = i;
        this.c = cVar;
        this.d = str;
        this.e = bArr;
        this.f = bArr2;
        this.g = sendtransfer;
        this.h = k65Var;
    }

    @Override
    public final void a(java.lang.Object r28, java.lang.Object r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj4.a(java.lang.Object, java.lang.Object):void");
    }

    public yj4(gfc gfcVar, Context context, int i, kqb kqbVar, e31 e31Var, Boolean bool, zec zecVar) {
        this.c = gfcVar;
        this.g = context;
        this.b = i;
        this.d = kqbVar;
        this.e = e31Var;
        this.f = bool;
        this.h = zecVar;
    }

    public yj4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, Runnable[] runnableArr, vj0 vj0Var, Context context, c76 c76Var, int i) {
        this.c = cancellationToken;
        this.d = taskCompletionSource;
        this.e = runnableArr;
        this.f = vj0Var;
        this.g = context;
        this.h = c76Var;
        this.b = i;
    }
}
