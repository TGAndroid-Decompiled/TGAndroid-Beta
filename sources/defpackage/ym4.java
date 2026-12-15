package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class ym4 implements jmc {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public ym4(int i, c cVar, String str, byte[] bArr, byte[] bArr2, TL_wallet.sendTransfer sendtransfer, qb5 qb5Var) {
        this.b = i;
        this.c = cVar;
        this.d = str;
        this.e = bArr;
        this.f = bArr2;
        this.g = sendtransfer;
        this.h = qb5Var;
    }

    @Override
    public final void a(java.lang.Object r26, java.lang.Object r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ym4.a(java.lang.Object, java.lang.Object):void");
    }

    public ym4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, Runnable[] runnableArr, b53 b53Var, Context context, x76 x76Var, int i) {
        this.c = cancellationToken;
        this.d = taskCompletionSource;
        this.e = runnableArr;
        this.f = b53Var;
        this.g = context;
        this.h = x76Var;
        this.b = i;
    }
}
