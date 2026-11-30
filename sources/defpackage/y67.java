package defpackage;

import java.util.ArrayList;
public final class y67 {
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

    public y67(defpackage.a77 r37, java.lang.CharSequence r38, android.text.TextPaint r39, int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y67.<init>(a77, java.lang.CharSequence, android.text.TextPaint, int):void");
    }

    public final void a(y67 y67Var) {
        if (y67Var != null) {
            ArrayList arrayList = y67Var.e;
            int i = 0;
            while (true) {
                ArrayList arrayList2 = this.e;
                if (i < Math.min(arrayList2.size(), arrayList.size())) {
                    ((x67) arrayList2.get(i)).H = ((x67) arrayList.get(i)).H;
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
                int i4 = ((x67) arrayList.get(i2)).f;
                x67 x67Var = (x67) arrayList.get(i2);
                if (x67Var.K && x67Var.h()) {
                    i = x67Var.G;
                } else {
                    i = x67Var.w;
                }
                i3 += i + i4 + ((x67) arrayList.get(i2)).h;
                i2++;
            } else {
                return i3;
            }
        }
    }

    public final int c(mc2 mc2Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                i2 += ((x67) arrayList.get(i)).l(mc2Var) + ((x67) arrayList.get(i)).f + ((x67) arrayList.get(i)).h;
                i++;
            } else {
                return i2;
            }
        }
    }
}
