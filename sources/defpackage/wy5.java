package defpackage;

import java.util.ArrayList;
public final class wy5 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final boolean d;

    public wy5(int i, String str, boolean z) {
        this.c = i;
        this.b = str;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        int i = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                e38.f(i).k(142, str, Boolean.valueOf(z));
                return;
            default:
                r7f r7fVar = (r7f) v7f.a.get(str);
                if (r7fVar != null && r7fVar.v != null) {
                    if (v7f.g.contains(r7fVar)) {
                        r7fVar.M = i;
                        r7fVar.v.m(i);
                        return;
                    }
                    r7fVar.M = i;
                    r7fVar.N = z;
                    ArrayList arrayList = v7f.f;
                    arrayList.remove(r7fVar);
                    arrayList.add(r7fVar);
                    v7f.o();
                    return;
                }
                return;
        }
    }

    public wy5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
