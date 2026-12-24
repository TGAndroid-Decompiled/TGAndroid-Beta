package defpackage;

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class w5b {
    public final Runnable a;
    public v5b b;
    public v5b c;
    public v5b d;
    public int e;
    public float f;
    public final ArrayList g;
    public final v5b h;
    public final v5b i;
    public final float j;
    public final byte k;
    public int l;
    public final gn m;
    public int n = -1;

    public w5b(Runnable runnable, ArrayList arrayList, v5b v5bVar, v5b v5bVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = v5bVar;
        this.i = v5bVar2;
        this.j = f;
        this.k = i;
        gn gnVar = new gn(runnable, 300L, a73.h);
        this.m = gnVar;
        gnVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = v5bVar;
        this.c = d(false);
        this.d = d(false);
    }

    public final void a() {
        this.h.a();
        this.i.a();
    }

    public final boolean b(float f) {
        if (this.c == this.i && this.f + f >= this.e + 0.5f) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        if (this.c == this.i && this.f >= this.e + 0.5f) {
            return true;
        }
        return false;
    }

    public final v5b d(boolean z) {
        ArrayList arrayList;
        Object obj;
        if (z) {
            v5b v5bVar = this.i;
            if (v5bVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return v5bVar;
                }
                this.l = i - 1;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (true) {
            arrayList = this.g;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (i2 != this.n && ((v5b) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((v5b) arrayList.get(i3)).b()) {
                    arrayList2.add(Integer.valueOf(i3));
                }
            }
            if (arrayList2.isEmpty()) {
                return this.h;
            }
        }
        Typeface typeface = bm.a;
        if (arrayList2.isEmpty()) {
            obj = null;
        } else {
            obj = arrayList2.get(Math.abs(((int) Utilities.c.nextLong()) % arrayList2.size()));
        }
        int intValue = ((Integer) obj).intValue();
        this.n = intValue;
        return (v5b) arrayList.get(intValue);
    }

    public final void e() {
        this.b = this.c;
        this.c = this.i;
        this.d = null;
        int i = this.e + 1;
        this.e = i;
        this.f = i + 0.5f;
    }

    public final float f(boolean z, float f) {
        int i;
        long j;
        boolean z2;
        float f2;
        v5b v5bVar;
        v5b d;
        int i2 = this.l;
        byte b = this.k;
        if (i2 >= b) {
            j = 450;
        } else {
            if (b == 3) {
                i = 4500;
            } else {
                i = 2500;
            }
            j = i;
        }
        gn gnVar = this.m;
        gnVar.g = j;
        if (i2 >= b) {
            z2 = true;
        } else {
            z2 = false;
        }
        float e = gnVar.e(z2);
        if (b == 3) {
            f2 = 0.75f;
        } else {
            f2 = 2.0f;
        }
        float V1 = (f * bm.V1(f2, 7.5f, e) * this.j) + this.f;
        this.f = V1;
        int i3 = (V1 > 0.0f ? 1 : (V1 == 0.0f ? 0 : -1));
        v5b v5bVar2 = this.i;
        if (i3 >= 0) {
            double d2 = V1;
            if (Math.floor(d2) + 1.0d > this.e && (v5bVar = this.c) != v5bVar2) {
                this.b = v5bVar;
                v5b v5bVar3 = this.d;
                this.c = v5bVar3;
                if (v5bVar3 == v5bVar2) {
                    d = null;
                } else {
                    d = d(z);
                }
                this.d = d;
                this.e = ((int) Math.floor(d2)) + 1;
            }
        }
        if (this.c == v5bVar2) {
            return Math.min(V1, this.e + 0.5f);
        }
        return V1;
    }
}
