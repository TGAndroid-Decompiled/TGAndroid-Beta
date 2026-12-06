package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
public final class zzb {
    public int a;
    public boolean b;
    public c0c c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final zm k;
    public final e0c l;

    public zzb(e0c e0cVar) {
        this.l = e0cVar;
        this.k = new zm(360L, e0cVar, n63.h);
    }

    public final void a(boolean z) {
        e0c e0cVar = this.l;
        if (e0cVar.getMeasuredWidth() > 0) {
            c0c c0cVar = this.c;
            if (c0cVar != null) {
                if (z) {
                    c0cVar.a();
                    this.c = null;
                } else {
                    return;
                }
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = e0cVar.w1;
            int i2 = e0cVar.z1;
            int i3 = (i - i2) - i2;
            int M = ul.M(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new c0c(e0cVar, z2, str, i3, M, l, e0cVar.getMaxScrollDuration(), e0cVar.a1, e0cVar.b1, new wub(this, (byte) 5));
        }
    }

    public final void b() {
        e0c e0cVar = this.l;
        ArrayList arrayList = e0cVar.r;
        int i = this.a;
        if (i >= 0 && i < arrayList.size()) {
            xzb xzbVar = (xzb) arrayList.get(this.a);
            if (e0cVar.getMeasuredWidth() <= 0 || xzbVar != null) {
                return;
            }
            arrayList.set(this.a, new xzb(e0cVar, this.d, (e0cVar.getMeasuredWidth() - e0cVar.getPaddingLeft()) - e0cVar.getPaddingRight()));
        }
    }
}
