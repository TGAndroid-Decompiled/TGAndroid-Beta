package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class xaa implements Runnable {
    public final byte a;
    public final cda b;
    public final TLObject c;
    public final s87 d;
    public final String e;
    public final oca f;
    public final boolean h;
    public final oca n;
    public final Object r;
    public final HashMap s;
    public final boolean w;

    public xaa(cda cdaVar, TLObject tLObject, s87 s87Var, String str, oca ocaVar, boolean z, oca ocaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = cdaVar;
        this.c = tLObject;
        this.d = s87Var;
        this.e = str;
        this.f = ocaVar;
        this.h = z;
        this.n = ocaVar2;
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
