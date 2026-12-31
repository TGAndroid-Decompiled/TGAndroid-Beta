package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class zd4 implements Runnable {
    public final byte a = 0;
    public final long b;
    public final boolean c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public zd4(le4 le4Var, boolean z, String str, long j, long j2, Float f) {
        this.e = le4Var;
        this.c = z;
        this.f = str;
        this.b = j;
        this.d = j2;
        this.h = f;
    }

    @Override
    public final void run() {
        eg4 eg4Var;
        switch (this.a) {
            case 0:
                le4 le4Var = (le4) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                long j = this.b;
                long j2 = this.d;
                Float f = (Float) this.h;
                if (z) {
                    eg4Var = (eg4) le4Var.n.get(str);
                } else {
                    eg4Var = (eg4) le4Var.h.get(str);
                }
                eg4 eg4Var2 = eg4Var;
                if (eg4Var2 != null) {
                    Utilities.d.b(new k50(eg4Var2, f, j2, j, (byte) 3));
                    return;
                } else if (j2 != 0) {
                    le4Var.y.put(str, Long.valueOf(j2));
                    return;
                } else {
                    return;
                }
            default:
                t8b t8bVar = (t8b) this.e;
                long j3 = this.b;
                boolean z2 = this.c;
                qnc qncVar = (qnc) this.f;
                long j4 = this.d;
                TLObject tLObject = (TLObject) this.h;
                t8bVar.D.remove(Long.valueOf(j3));
                if (!z2) {
                    qncVar = t8bVar.x(j4);
                }
                if (qncVar != null) {
                    if (tLObject instanceof itd) {
                        itd itdVar = (itd) tLObject;
                        for (int i = 0; i < itdVar.stories.size(); i++) {
                            for (int i2 = 0; i2 < qncVar.stories.size(); i2++) {
                                if (qncVar.stories.get(i2).id == itdVar.stories.get(i).id) {
                                    qncVar.stories.set(i2, itdVar.stories.get(i));
                                    t8bVar.Y(j4, itdVar.stories.get(i));
                                }
                            }
                        }
                        if (!z2) {
                            e9b e9bVar = t8bVar.k;
                            e9bVar.b.a.b(new d9b(e9bVar, qncVar, (byte) 0));
                        }
                    }
                    ws7.f(t8bVar.a).k(334, new Object[0]);
                    return;
                }
                return;
        }
    }

    public zd4(t8b t8bVar, long j, boolean z, qnc qncVar, long j2, TLObject tLObject) {
        this.e = t8bVar;
        this.b = j;
        this.c = z;
        this.f = qncVar;
        this.d = j2;
        this.h = tLObject;
    }
}
