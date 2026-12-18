package defpackage;

import java.util.ArrayList;
public final class yx5 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final boolean d;

    public yx5(int i, String str, boolean z) {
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
                v18.f(i).k(142, str, Boolean.valueOf(z));
                return;
            default:
                xld xldVar = (xld) amd.a.get(str);
                if (xldVar != null && xldVar.v != null) {
                    if (amd.g.contains(xldVar)) {
                        xldVar.M = i;
                        xldVar.v.m(i);
                        return;
                    }
                    xldVar.M = i;
                    xldVar.N = z;
                    ArrayList arrayList = amd.f;
                    arrayList.remove(xldVar);
                    arrayList.add(xldVar);
                    amd.o();
                    return;
                }
                return;
        }
    }

    public yx5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
