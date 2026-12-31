package defpackage;

import android.content.Context;
import android.net.Uri;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.l;
public final class yu implements RequestDelegate {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public yu(t11 t11Var, bf[] bfVarArr, int i, Uri uri, Context context, boolean z) {
        this.d = t11Var;
        this.e = bfVarArr;
        this.b = i;
        this.f = uri;
        this.g = context;
        this.c = z;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                pm.h3(new qu((l) obj4, tLObject, this.b, (tcd) obj3, (z77) obj2, this.c, (String) obj));
                return;
            default:
                pm.h3(new qu((t11) obj4, (bf[]) obj3, tLObject, this.b, (Uri) obj2, (Context) obj, this.c));
                return;
        }
    }

    public yu(l lVar, int i, tcd tcdVar, z77 z77Var, boolean z, String str) {
        this.d = lVar;
        this.b = i;
        this.e = tcdVar;
        this.f = z77Var;
        this.c = z;
        this.g = str;
    }
}
