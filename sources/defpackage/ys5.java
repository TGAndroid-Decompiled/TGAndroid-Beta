package defpackage;

import java.util.ArrayList;
public final class ys5 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final boolean d;

    public ys5(int i, String str, boolean z) {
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
                ov7.f(i).k(142, str, Boolean.valueOf(z));
                return;
            default:
                bbd bbdVar = (bbd) ebd.a.get(str);
                if (bbdVar != null && bbdVar.v != null) {
                    if (ebd.g.contains(bbdVar)) {
                        bbdVar.M = i;
                        bbdVar.v.m(i);
                        return;
                    }
                    bbdVar.M = i;
                    bbdVar.N = z;
                    ArrayList arrayList = ebd.f;
                    arrayList.remove(bbdVar);
                    arrayList.add(bbdVar);
                    ebd.o();
                    return;
                }
                return;
        }
    }

    public ys5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
