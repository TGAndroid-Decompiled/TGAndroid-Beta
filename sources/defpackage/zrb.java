package defpackage;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
public final class zrb implements gw9, ut7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public zrb(int i, boolean z) {
        this.a = i;
        this.b = z;
        yt7.f(i).a(this, yt7.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        xrb xrbVar = (xrb) this.c.get(Long.valueOf(j));
        if (!this.d && xrbVar != null && !xrbVar.e) {
            e(xrbVar);
            xrbVar.b = Math.max(xrbVar.b, j2 + j3);
            df4.H(this.a).o(file.getAbsolutePath(), this.b, xrbVar.b, 0L, null);
        }
    }

    public final synchronized void b(long j, long j2, File file) {
        xrb xrbVar = (xrb) this.c.get(Long.valueOf(j));
        if (!this.d && xrbVar != null && !xrbVar.e) {
            e(xrbVar);
            xrbVar.b = Math.max(xrbVar.b, j2);
            xrbVar.c = j2;
            df4.H(this.a).o(file.getAbsolutePath(), this.b, xrbVar.b, j2, null);
        }
    }

    public final synchronized void c(long j) {
        xrb xrbVar = (xrb) this.c.remove(Long.valueOf(j));
        if (xrbVar == null) {
            return;
        }
        xrbVar.e = true;
        if (xrbVar.d) {
            df4.H(this.a).b(xrbVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        yt7.f(this.a).n(this, yt7.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                xrb xrbVar = (xrb) it.next();
                if (xrbVar.d && !xrbVar.e) {
                    df4.H(this.a).b(xrbVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    @Override
    public final synchronized void didReceivedNotification(int r4, int r5, java.lang.Object... r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zrb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(xrb xrbVar) {
        if (xrbVar.d) {
            return;
        }
        xrbVar.d = true;
        df4.H(this.a).i0(xrbVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
