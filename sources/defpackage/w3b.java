package defpackage;

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class w3b {
    public final Runnable a;
    public v3b b;
    public v3b c;
    public v3b d;
    public int e;
    public float f;
    public final ArrayList g;
    public final v3b h;
    public final v3b i;
    public final float j;
    public final byte k;
    public int l;
    public final gn m;
    public int n = -1;

    public w3b(Runnable runnable, ArrayList arrayList, v3b v3bVar, v3b v3bVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = v3bVar;
        this.i = v3bVar2;
        this.j = f;
        this.k = i;
        gn gnVar = new gn(runnable, 300L, f73.h);
        this.m = gnVar;
        gnVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = v3bVar;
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

    public final v3b d(boolean z) {
        ArrayList arrayList;
        Object obj;
        if (z) {
            v3b v3bVar = this.i;
            if (v3bVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return v3bVar;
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
            if (i2 != this.n && ((v3b) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((v3b) arrayList.get(i3)).b()) {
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
        return (v3b) arrayList.get(intValue);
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
        v3b v3bVar;
        v3b d;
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
        float d2 = gnVar.d(z2);
        if (b == 3) {
            f2 = 0.75f;
        } else {
            f2 = 2.0f;
        }
        float U1 = (f * bm.U1(f2, 7.5f, d2) * this.j) + this.f;
        this.f = U1;
        int i3 = (U1 > 0.0f ? 1 : (U1 == 0.0f ? 0 : -1));
        v3b v3bVar2 = this.i;
        if (i3 >= 0) {
            double d3 = U1;
            if (Math.floor(d3) + 1.0d > this.e && (v3bVar = this.c) != v3bVar2) {
                this.b = v3bVar;
                v3b v3bVar3 = this.d;
                this.c = v3bVar3;
                if (v3bVar3 == v3bVar2) {
                    d = null;
                } else {
                    d = d(z);
                }
                this.d = d;
                this.e = ((int) Math.floor(d3)) + 1;
            }
        }
        if (this.c == v3bVar2) {
            return Math.min(U1, this.e + 0.5f);
        }
        return U1;
    }
}
