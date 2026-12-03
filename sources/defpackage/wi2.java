package defpackage;

import android.content.ComponentName;
public final class wi2 implements Comparable {
    public final xpa a;
    public final ComponentName b;

    public wi2(xpa xpaVar, ComponentName componentName) {
        this.a = xpaVar;
        this.b = componentName;
    }

    @Override
    public final int compareTo(Object obj) {
        return this.a.m - ((wi2) obj).a.m;
    }
}
