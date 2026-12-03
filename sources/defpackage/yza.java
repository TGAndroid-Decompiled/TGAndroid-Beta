package defpackage;

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class yza {
    public final Runnable a;
    public xza b;
    public xza c;
    public xza d;
    public int e;
    public float f;
    public final ArrayList g;
    public final xza h;
    public final xza i;
    public final float j;
    public final byte k;
    public int l;
    public final um m;
    public int n = -1;

    public yza(Runnable runnable, ArrayList arrayList, xza xzaVar, xza xzaVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = xzaVar;
        this.i = xzaVar2;
        this.j = f;
        this.k = i;
        um umVar = new um(runnable, 300L, k63.h);
        this.m = umVar;
        umVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = xzaVar;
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

    public final xza d(boolean z) {
        ArrayList arrayList;
        Object obj;
        if (z) {
            xza xzaVar = this.i;
            if (xzaVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return xzaVar;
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
            if (i2 != this.n && ((xza) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((xza) arrayList.get(i3)).b()) {
                    arrayList2.add(Integer.valueOf(i3));
                }
            }
            if (arrayList2.isEmpty()) {
                return this.h;
            }
        }
        Typeface typeface = pl.a;
        if (arrayList2.isEmpty()) {
            obj = null;
        } else {
            obj = arrayList2.get(Math.abs(((int) Utilities.c.nextLong()) % arrayList2.size()));
        }
        int intValue = ((Integer) obj).intValue();
        this.n = intValue;
        return (xza) arrayList.get(intValue);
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
        xza xzaVar;
        xza d;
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
        um umVar = this.m;
        umVar.g = j;
        if (i2 >= b) {
            z2 = true;
        } else {
            z2 = false;
        }
        float d2 = umVar.d(z2);
        if (b == 3) {
            f2 = 0.75f;
        } else {
            f2 = 2.0f;
        }
        float T1 = (f * pl.T1(f2, 7.5f, d2) * this.j) + this.f;
        this.f = T1;
        int i3 = (T1 > 0.0f ? 1 : (T1 == 0.0f ? 0 : -1));
        xza xzaVar2 = this.i;
        if (i3 >= 0) {
            double d3 = T1;
            if (Math.floor(d3) + 1.0d > this.e && (xzaVar = this.c) != xzaVar2) {
                this.b = xzaVar;
                xza xzaVar3 = this.d;
                this.c = xzaVar3;
                if (xzaVar3 == xzaVar2) {
                    d = null;
                } else {
                    d = d(z);
                }
                this.d = d;
                this.e = ((int) Math.floor(d3)) + 1;
            }
        }
        if (this.c == xzaVar2) {
            return Math.min(T1, this.e + 0.5f);
        }
        return T1;
    }
}
