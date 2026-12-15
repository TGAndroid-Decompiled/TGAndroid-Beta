package defpackage;

import java.util.ArrayList;
import java.util.Collections;
public final class zwa {
    public static final qna g = new qna((byte) 3);
    public static final qna h = new qna((byte) 4);
    public int d;
    public int e;
    public int f;
    public final ywa[] b = new ywa[5];
    public final ArrayList a = new ArrayList();
    public int c = -1;

    public final void a(float f, int i) {
        ywa ywaVar;
        int i2 = this.c;
        ArrayList arrayList = this.a;
        if (i2 != 1) {
            Collections.sort(arrayList, g);
            this.c = 1;
        }
        int i3 = this.f;
        ywa[] ywaVarArr = this.b;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.f = i4;
            ywaVar = ywaVarArr[i4];
        } else {
            ywaVar = new Object();
        }
        int i5 = this.d;
        this.d = i5 + 1;
        ywaVar.a = i5;
        ywaVar.b = i;
        ywaVar.c = f;
        arrayList.add(ywaVar);
        this.e += i;
        while (true) {
            int i6 = this.e;
            if (i6 > 2000) {
                int i7 = i6 - 2000;
                ywa ywaVar2 = (ywa) arrayList.get(0);
                int i8 = ywaVar2.b;
                if (i8 <= i7) {
                    this.e -= i8;
                    arrayList.remove(0);
                    int i9 = this.f;
                    if (i9 < 5) {
                        this.f = i9 + 1;
                        ywaVarArr[i9] = ywaVar2;
                    }
                } else {
                    ywaVar2.b = i8 - i7;
                    this.e -= i7;
                }
            } else {
                return;
            }
        }
    }

    public final float b() {
        int i = this.c;
        ArrayList arrayList = this.a;
        if (i != 0) {
            Collections.sort(arrayList, h);
            this.c = 0;
        }
        float f = 0.5f * this.e;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ywa ywaVar = (ywa) arrayList.get(i3);
            i2 += ywaVar.b;
            if (i2 >= f) {
                return ywaVar.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((ywa) o40.h(1, arrayList)).c;
    }
}
