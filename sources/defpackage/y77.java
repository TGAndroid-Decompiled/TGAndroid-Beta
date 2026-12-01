package defpackage;

import java.util.ArrayList;
public final class y77 {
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

    public y77(defpackage.a87 r37, java.lang.CharSequence r38, android.text.TextPaint r39, int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y77.<init>(a87, java.lang.CharSequence, android.text.TextPaint, int):void");
    }

    public final void a(y77 y77Var) {
        if (y77Var != null) {
            ArrayList arrayList = y77Var.e;
            int i = 0;
            while (true) {
                ArrayList arrayList2 = this.e;
                if (i < Math.min(arrayList2.size(), arrayList.size())) {
                    ((x77) arrayList2.get(i)).H = ((x77) arrayList.get(i)).H;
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
                int i4 = ((x77) arrayList.get(i2)).f;
                x77 x77Var = (x77) arrayList.get(i2);
                if (x77Var.K && x77Var.h()) {
                    i = x77Var.G;
                } else {
                    i = x77Var.w;
                }
                i3 += i + i4 + ((x77) arrayList.get(i2)).h;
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
                i2 += ((x77) arrayList.get(i)).l(fd2Var) + ((x77) arrayList.get(i)).f + ((x77) arrayList.get(i)).h;
                i++;
            } else {
                return i2;
            }
        }
    }
}
