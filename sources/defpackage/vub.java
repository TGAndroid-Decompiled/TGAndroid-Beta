package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
public final class vub {
    public int a;
    public boolean b;
    public yub c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final lm k;
    public final avb l;

    public vub(avb avbVar) {
        this.l = avbVar;
        this.k = new lm(360L, avbVar, t43.h);
    }

    public final void a(boolean z) {
        avb avbVar = this.l;
        if (avbVar.getMeasuredWidth() > 0) {
            yub yubVar = this.c;
            if (yubVar != null) {
                if (z) {
                    yubVar.a();
                    this.c = null;
                } else {
                    return;
                }
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = avbVar.w1;
            int i2 = avbVar.z1;
            int i3 = (i - i2) - i2;
            int M = gl.M(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new yub(avbVar, z2, str, i3, M, l, avbVar.getMaxScrollDuration(), avbVar.a1, avbVar.b1, new ibb(this, (byte) 26));
        }
    }

    public final void b() {
        avb avbVar = this.l;
        ArrayList arrayList = avbVar.r;
        int i = this.a;
        if (i >= 0 && i < arrayList.size()) {
            tub tubVar = (tub) arrayList.get(this.a);
            if (avbVar.getMeasuredWidth() <= 0 || tubVar != null) {
                return;
            }
            arrayList.set(this.a, new tub(avbVar, this.d, (avbVar.getMeasuredWidth() - avbVar.getPaddingLeft()) - avbVar.getPaddingRight()));
        }
    }
}
