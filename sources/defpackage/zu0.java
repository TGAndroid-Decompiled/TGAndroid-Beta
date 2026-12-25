package defpackage;

import android.content.Context;
import java.io.File;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
public final class zu0 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object h;
    public final Object n;
    public final Object r;
    public final Object s;

    public zu0(ef efVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File[] fileArr, z6c z6cVar, ww0 ww0Var, o oVar) {
        this.d = efVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = tL_messages_preparedInlineMessage;
        this.h = fileArr;
        this.n = z6cVar;
        this.r = ww0Var;
        this.s = oVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zu0.run():void");
    }

    public zu0(ef efVar, TLObject tLObject, k5 k5Var, y86 y86Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = efVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = y86Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public zu0(bh5 bh5Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, ue5 ue5Var, String str, byte[] bArr, cj2 cj2Var, long j, int i) {
        this.d = bh5Var;
        this.e = tonconnectpending;
        this.f = tonconnectrequest;
        this.h = ue5Var;
        this.n = str;
        this.r = bArr;
        this.s = cj2Var;
        this.b = j;
        this.c = i;
    }

    public zu0(cxc cxcVar, TLObject tLObject, int i, Context context, z6c z6cVar, b61 b61Var, Boolean bool, long j, t88 t88Var) {
        this.d = cxcVar;
        this.f = tLObject;
        this.c = i;
        this.e = context;
        this.n = z6cVar;
        this.h = b61Var;
        this.r = bool;
        this.b = j;
        this.s = t88Var;
    }
}
