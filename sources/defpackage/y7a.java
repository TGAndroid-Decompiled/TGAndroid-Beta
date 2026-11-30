package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class y7a implements Runnable {
    public final byte a;
    public final eaa b;
    public final TLObject c;
    public final y57 d;
    public final String e;
    public final p9a f;
    public final boolean h;
    public final p9a n;
    public final Object r;
    public final HashMap s;
    public final boolean w;

    public y7a(eaa eaaVar, TLObject tLObject, y57 y57Var, String str, p9a p9aVar, boolean z, p9a p9aVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = eaaVar;
        this.c = tLObject;
        this.d = y57Var;
        this.e = str;
        this.f = p9aVar;
        this.h = z;
        this.n = p9aVar2;
        this.r = obj;
        this.s = hashMap;
        this.w = z2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.N(this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w);
                return;
            case 1:
                this.b.N(this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w);
                return;
            default:
                this.b.N(this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w);
                return;
        }
    }
}
