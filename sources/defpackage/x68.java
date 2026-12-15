package defpackage;

import android.net.Uri;
import java.io.IOException;
public final class x68 implements gh6 {
    public final long a;
    public final ia3 b;
    public final byte c;
    public final xbb d;
    public final w68 e;
    public volatile Object f;

    public x68(zha zhaVar) {
        this.d = new xbb((ca3) zhaVar.c);
        this.b = (ia3) zhaVar.d;
        this.c = (byte) 4;
        this.e = (w68) zhaVar.e;
        this.a = bh6.h.getAndIncrement();
    }

    @Override
    public final void a() {
        this.d.b = 0L;
        ga3 ga3Var = new ga3(this.d, this.b);
        try {
            ga3Var.a.open(ga3Var.b);
            ga3Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.s(uri, ga3Var);
            try {
                ga3Var.close();
            } catch (IOException unused) {
            }
        } finally {
            String str = nmc.a;
            try {
                ga3Var.close();
            } catch (IOException unused2) {
            }
        }
    }

    @Override
    public final void c() {
    }

    public x68(ca3 ca3Var, ia3 ia3Var, int i, w68 w68Var) {
        this.d = new xbb(ca3Var);
        this.b = ia3Var;
        this.c = i;
        this.e = w68Var;
        this.a = bh6.h.getAndIncrement();
    }
}
