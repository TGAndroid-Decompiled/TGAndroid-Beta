package defpackage;

import java.util.ArrayList;
public final class xn3 {
    public final zn3 a;
    public final un3 b;
    public final String c;
    public final cg d;
    public volatile int[] g;
    public int i;
    public boolean j;
    public volatile boolean k;
    public volatile boolean l;
    public volatile String n;
    public ap3 o;
    public final StringBuilder e = new StringBuilder();
    public final ArrayList f = new ArrayList();
    public String h = "";
    public volatile int m = -1;

    public xn3(zn3 zn3Var, wn3 wn3Var, cg cgVar) {
        this.a = zn3Var;
        this.b = (un3) wn3Var.b;
        this.c = (String) wn3Var.c;
        this.d = cgVar;
    }

    public final void a(java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn3.a(java.lang.String):void");
    }

    public final void b(Runnable runnable) {
        String sb = this.e.toString();
        String str = this.h;
        boolean z = this.j;
        int i = this.i;
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        hm.c3(new eu(this, iArr, sb, str, z, i, runnable));
    }
}
