package defpackage;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
public final class vwb implements zz9, tw7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public vwb(int i, boolean z) {
        this.a = i;
        this.b = z;
        xw7.f(i).a(this, xw7.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        twb twbVar = (twb) this.c.get(Long.valueOf(j));
        if (!this.d && twbVar != null && !twbVar.e) {
            e(twbVar);
            twbVar.b = Math.max(twbVar.b, j2 + j3);
            uf4.I(this.a).p(file.getAbsolutePath(), this.b, twbVar.b, 0L, null);
        }
    }

    public final synchronized void b(long j, long j2, File file) {
        twb twbVar = (twb) this.c.get(Long.valueOf(j));
        if (!this.d && twbVar != null && !twbVar.e) {
            e(twbVar);
            twbVar.b = Math.max(twbVar.b, j2);
            twbVar.c = j2;
            uf4.I(this.a).p(file.getAbsolutePath(), this.b, twbVar.b, j2, null);
        }
    }

    public final synchronized void c(long j) {
        twb twbVar = (twb) this.c.remove(Long.valueOf(j));
        if (twbVar == null) {
            return;
        }
        twbVar.e = true;
        if (twbVar.d) {
            uf4.I(this.a).b(twbVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        xw7.f(this.a).n(this, xw7.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                twb twbVar = (twb) it.next();
                if (twbVar.d && !twbVar.e) {
                    uf4.I(this.a).b(twbVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    @Override
    public final synchronized void didReceivedNotification(int r4, int r5, java.lang.Object... r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vwb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(twb twbVar) {
        if (twbVar.d) {
            return;
        }
        twbVar.d = true;
        uf4.I(this.a).j0(twbVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
