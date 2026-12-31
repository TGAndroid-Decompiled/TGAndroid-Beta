package defpackage;

import java.util.ArrayList;
public final class x77 {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final boolean d;
    public float e;
    public final ArrayList f = new ArrayList();
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;

    public x77(defpackage.z77 r35, java.lang.CharSequence r36, android.text.TextPaint r37, int r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x77.<init>(z77, java.lang.CharSequence, android.text.TextPaint, int):void");
    }

    public final void a(x77 x77Var) {
        if (x77Var != null) {
            ArrayList arrayList = x77Var.f;
            int i = 0;
            while (true) {
                ArrayList arrayList2 = this.f;
                if (i < Math.min(arrayList2.size(), arrayList.size())) {
                    ((w77) arrayList2.get(i)).K = ((w77) arrayList.get(i)).K;
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final int b() {
        int i;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i2 < arrayList.size()) {
                int i4 = ((w77) arrayList.get(i2)).f;
                w77 w77Var = (w77) arrayList.get(i2);
                if (w77Var.N && w77Var.h()) {
                    i = w77Var.J;
                } else {
                    i = w77Var.w;
                }
                i3 += i + i4 + ((w77) arrayList.get(i2)).h;
                i2++;
            } else {
                return i3;
            }
        }
    }

    public final int c(nc2 nc2Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                i2 += ((w77) arrayList.get(i)).n(nc2Var) + ((w77) arrayList.get(i)).f + ((w77) arrayList.get(i)).h;
                i++;
            } else {
                return i2;
            }
        }
    }
}
