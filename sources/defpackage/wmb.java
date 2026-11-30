package defpackage;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
public final class wmb implements qr9, ap7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public wmb(int i, boolean z) {
        this.a = i;
        this.b = z;
        ep7.f(i).a(this, ep7.U1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        umb umbVar = (umb) this.c.get(Long.valueOf(j));
        if (!this.d && umbVar != null && !umbVar.e) {
            e(umbVar);
            umbVar.b = Math.max(umbVar.b, j2 + j3);
            tc4.H(this.a).o(file.getAbsolutePath(), this.b, umbVar.b, 0L, null);
        }
    }

    public final synchronized void b(long j, long j2, File file) {
        umb umbVar = (umb) this.c.get(Long.valueOf(j));
        if (!this.d && umbVar != null && !umbVar.e) {
            e(umbVar);
            umbVar.b = Math.max(umbVar.b, j2);
            umbVar.c = j2;
            tc4.H(this.a).o(file.getAbsolutePath(), this.b, umbVar.b, j2, null);
        }
    }

    public final synchronized void c(long j) {
        umb umbVar = (umb) this.c.remove(Long.valueOf(j));
        if (umbVar == null) {
            return;
        }
        umbVar.e = true;
        if (umbVar.d) {
            tc4.H(this.a).b(umbVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        ep7.f(this.a).n(this, ep7.U1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                umb umbVar = (umb) it.next();
                if (umbVar.d && !umbVar.e) {
                    tc4.H(this.a).b(umbVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    @Override
    public final synchronized void didReceivedNotification(int r4, int r5, java.lang.Object... r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wmb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(umb umbVar) {
        if (umbVar.d) {
            return;
        }
        umbVar.d = true;
        tc4.H(this.a).h0(umbVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
