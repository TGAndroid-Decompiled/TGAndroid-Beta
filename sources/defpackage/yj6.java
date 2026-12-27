package defpackage;

import android.graphics.RectF;
public final class yj6 implements Comparable {
    public final Object a;
    public int b;
    public final bie c;
    public final bie d;
    public final cie e;
    public final bie f;
    public boolean h = false;

    public yj6(int i, Object obj, boolean z) {
        float f;
        this.a = obj;
        this.b = i;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.d = new bie(f);
        this.c = new bie(i);
        this.e = new cie();
        this.f = new bie(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof cie) {
            ((cie) obj).c(z);
        }
    }

    public final RectF b() {
        cie cieVar = this.e;
        RectF rectF = cieVar.e;
        rectF.set(cieVar.a.a, cieVar.b.a, cieVar.c.a, cieVar.d.a);
        return rectF;
    }

    public final float c() {
        return x0h.a(this.d.a, 0.0f, 1.0f);
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((yj6) obj).b);
    }
}
