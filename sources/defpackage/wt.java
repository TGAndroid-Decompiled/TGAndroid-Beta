package defpackage;

import android.content.Context;
import android.net.Uri;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;
public final class wt implements Runnable {
    public final byte a = 0;
    public final TLObject b;
    public final int c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public wt(p11 p11Var, wd[] wdVarArr, TLObject tLObject, int i, Uri uri, Context context, boolean z) {
        this.e = p11Var;
        this.f = wdVarArr;
        this.b = tLObject;
        this.c = i;
        this.h = uri;
        this.n = context;
        this.d = z;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wt.run():void");
    }

    public wt(o oVar, TLObject tLObject, int i, TLRPC.WebPage webPage, k97 k97Var, boolean z, String str) {
        this.e = oVar;
        this.b = tLObject;
        this.c = i;
        this.f = webPage;
        this.h = k97Var;
        this.d = z;
        this.n = str;
    }
}
