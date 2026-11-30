package defpackage;

import java.util.ArrayList;
public final class w57 {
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

    public w57(defpackage.y57 r37, java.lang.CharSequence r38, android.text.TextPaint r39, int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w57.<init>(y57, java.lang.CharSequence, android.text.TextPaint, int):void");
    }

    public final void a(w57 w57Var) {
        if (w57Var != null) {
            ArrayList arrayList = w57Var.e;
            int i = 0;
            while (true) {
                ArrayList arrayList2 = this.e;
                if (i < Math.min(arrayList2.size(), arrayList.size())) {
                    ((v57) arrayList2.get(i)).H = ((v57) arrayList.get(i)).H;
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
                int i4 = ((v57) arrayList.get(i2)).f;
                v57 v57Var = (v57) arrayList.get(i2);
                if (v57Var.K && v57Var.f()) {
                    i = v57Var.G;
                } else {
                    i = v57Var.w;
                }
                i3 += i + i4 + ((v57) arrayList.get(i2)).h;
                i2++;
            } else {
                return i3;
            }
        }
    }

    public final int c(lc2 lc2Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                i2 += ((v57) arrayList.get(i)).j(lc2Var) + ((v57) arrayList.get(i)).f + ((v57) arrayList.get(i)).h;
                i++;
            } else {
                return i2;
            }
        }
    }
}
