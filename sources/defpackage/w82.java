package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
public final class w82 {
    public long i;
    public s82 k;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public y2c u;
    public long v;
    public final sf7 x;
    public final rf7 y;
    public final x82 z;
    public float a = 0.0f;
    public int b = 0;
    public long c = 0;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public final ArrayList h = new ArrayList();
    public final i83 j = i83.j;
    public final int l = cm.M(4.0f);
    public final int m = cm.M(2.0f) / 2;
    public final RectF t = new RectF();
    public final Paint w = new Paint(1);

    public w82(x82 x82Var) {
        Drawable drawable;
        this.z = x82Var;
        f6c f6cVar = x82Var.T.M;
        if (f6cVar != null) {
            drawable = f6cVar.getDrawable("drawableMsgOutMedia");
        } else {
            drawable = null;
        }
        this.x = (sf7) (drawable == null ? j6c.P0("drawableMsgOutMedia") : drawable);
        this.y = new rf7();
    }

    public final float a() {
        y82 y82Var = this.z.T;
        float d0 = y82.d0(y82Var);
        float f = this.g;
        float f2 = this.e;
        float min = Math.min(1.0f, ((float) (SystemClock.elapsedRealtime() - this.c)) / 200.0f);
        return y82Var.getPreviewScale() * cm.U1(f, f2, this.j.getInterpolation(min)) * d0;
    }

    public final void b(s82 s82Var, boolean z) {
        long j;
        ArrayList arrayList;
        this.k = s82Var;
        if (s82Var == null) {
            return;
        }
        HashMap hashMap = (HashMap) s82Var.g;
        s82Var.a();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = elapsedRealtime - this.c;
        long j3 = 200;
        if (j2 < 200) {
            float f = ((float) j2) / 200.0f;
            this.g = cm.U1(this.g, this.e, f);
            this.f = cm.U1(this.f, this.d, f);
        } else {
            this.g = this.e;
            this.f = this.d;
        }
        this.d = s82Var.b / 1000.0f;
        this.e = s82Var.a;
        if (z) {
            j = elapsedRealtime;
        } else {
            j = 0;
        }
        this.c = j;
        this.i = 0L;
        ArrayList arrayList2 = new ArrayList(hashMap.keySet());
        int size = arrayList2.size();
        int i = 0;
        while (true) {
            v82 v82Var = null;
            arrayList = this.h;
            if (i >= size) {
                break;
            }
            p07 p07Var = (p07) arrayList2.get(i);
            mg7 mg7Var = (mg7) hashMap.get(p07Var);
            long j4 = j3;
            int i2 = i;
            this.i = Math.max(this.i, p07Var.N);
            int size2 = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    break;
                }
                v82 v82Var2 = (v82) arrayList.get(i3);
                if (v82Var2.b == p07Var) {
                    v82Var = v82Var2;
                    break;
                }
                i3++;
            }
            if (v82Var == null) {
                v82 v82Var3 = new v82(this);
                v82Var3.f(p07Var);
                v82Var3.d(s82Var, mg7Var, z);
                arrayList.add(v82Var3);
            } else {
                v82Var.d(s82Var, mg7Var, z);
            }
            i = i2 + 1;
            j3 = j4;
        }
        long j5 = j3;
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            v82 v82Var4 = (v82) arrayList.get(i4);
            if (!hashMap.containsKey(v82Var4.b)) {
                if (v82Var4.k <= 0.0f && v82Var4.h + j5 <= elapsedRealtime) {
                    a7b a7bVar = v82Var4.s;
                    if (a7bVar != null) {
                        a7bVar.b(v82Var4.O.z);
                        v82Var4.s = null;
                    }
                    arrayList.remove(i4);
                    i4--;
                    size3--;
                } else {
                    v82Var4.d(null, null, z);
                }
            }
            i4++;
        }
        this.z.invalidate();
    }
}
