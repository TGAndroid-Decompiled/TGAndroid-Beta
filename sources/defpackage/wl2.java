package defpackage;

import android.content.ComponentName;
public final class wl2 implements Comparable {
    public final b3b a;
    public final ComponentName b;

    public wl2(b3b b3bVar, ComponentName componentName) {
        this.a = b3bVar;
        this.b = componentName;
    }

    @Override
    public final int compareTo(Object obj) {
        return this.a.m - ((wl2) obj).a.m;
    }
}
