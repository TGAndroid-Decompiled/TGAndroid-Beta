package defpackage;

import java.util.ArrayList;
public final class x77 {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final float d;
    public final ArrayList e = new ArrayList();
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;

    public x77(defpackage.z77 r37, java.lang.CharSequence r38, android.text.TextPaint r39, int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x77.<init>(z77, java.lang.CharSequence, android.text.TextPaint, int):void");
    }

    public final void a(x77 x77Var) {
        if (x77Var != null) {
            ArrayList arrayList = x77Var.e;
            int i = 0;
            while (true) {
                ArrayList arrayList2 = this.e;
                if (i < Math.min(arrayList2.size(), arrayList.size())) {
                    ((w77) arrayList2.get(i)).H = ((w77) arrayList.get(i)).H;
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
            ArrayList arrayList = this.e;
            if (i2 < arrayList.size()) {
                int i4 = ((w77) arrayList.get(i2)).f;
                w77 w77Var = (w77) arrayList.get(i2);
                if (w77Var.K && w77Var.h()) {
                    i = w77Var.G;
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

    public final int c(fd2 fd2Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                i2 += ((w77) arrayList.get(i)).l(fd2Var) + ((w77) arrayList.get(i)).f + ((w77) arrayList.get(i)).h;
                i++;
            } else {
                return i2;
            }
        }
    }
}
