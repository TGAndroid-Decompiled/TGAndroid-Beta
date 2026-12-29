package defpackage;

import android.graphics.RectF;
public final class xd6 implements Comparable {
    public final Object a;
    public int b;
    public final fcf c;
    public final fcf d;
    public final gcf e;
    public final fcf f;
    public boolean h = false;

    public xd6(int i, Object obj, boolean z) {
        float f;
        this.a = obj;
        this.b = i;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.d = new fcf(f);
        this.c = new fcf(i);
        this.e = new gcf();
        this.f = new fcf(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof gcf) {
            ((gcf) obj).c(z);
        }
    }

    public final RectF b() {
        gcf gcfVar = this.e;
        RectF rectF = gcfVar.e;
        rectF.set(gcfVar.a.a, gcfVar.b.a, gcfVar.c.a, gcfVar.d.a);
        return rectF;
    }

    public final float c() {
        return mvh.a(this.d.a, 0.0f, 1.0f);
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((xd6) obj).b);
    }
}
