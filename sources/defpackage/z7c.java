package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;
public final class z7c {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public z6c f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public c8c n;
    public d8c o;

    public final boolean a() {
        WeakReference weakReference = this.e;
        if (weakReference != null && weakReference.get() == null) {
            return true;
        }
        return false;
    }

    public final int b() {
        int i = this.a;
        int i2 = this.b;
        byte b = this.c;
        float f = this.d;
        z6c z6cVar = this.f;
        if (z6cVar == null) {
            WeakReference weakReference = this.e;
            if (weakReference != null) {
                z6cVar = (z6c) weakReference.get();
            } else {
                z6cVar = null;
            }
        }
        return f8c.P(i, i2, b, f, z6cVar);
    }

    public final void c(int i, int i2, int i3, float f, z6c z6cVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (z6cVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = z6cVar.getClass();
        if (!cls.isSynthetic() && !cls.getName().contains("$$Lambda") && !cls.getName().contains("$$ExternalSynthetic")) {
            this.e = new WeakReference(z6cVar);
            this.f = null;
            return;
        }
        this.e = null;
        this.f = z6cVar;
    }
}
