package defpackage;

import java.util.ArrayList;
import java.util.Collections;
public final class xwa {
    public static final ona g = new ona((byte) 3);
    public static final ona h = new ona((byte) 4);
    public int d;
    public int e;
    public int f;
    public final wwa[] b = new wwa[5];
    public final ArrayList a = new ArrayList();
    public int c = -1;

    public final void a(float f, int i) {
        wwa wwaVar;
        int i2 = this.c;
        ArrayList arrayList = this.a;
        if (i2 != 1) {
            Collections.sort(arrayList, g);
            this.c = 1;
        }
        int i3 = this.f;
        wwa[] wwaVarArr = this.b;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.f = i4;
            wwaVar = wwaVarArr[i4];
        } else {
            wwaVar = new Object();
        }
        int i5 = this.d;
        this.d = i5 + 1;
        wwaVar.a = i5;
        wwaVar.b = i;
        wwaVar.c = f;
        arrayList.add(wwaVar);
        this.e += i;
        while (true) {
            int i6 = this.e;
            if (i6 > 2000) {
                int i7 = i6 - 2000;
                wwa wwaVar2 = (wwa) arrayList.get(0);
                int i8 = wwaVar2.b;
                if (i8 <= i7) {
                    this.e -= i8;
                    arrayList.remove(0);
                    int i9 = this.f;
                    if (i9 < 5) {
                        this.f = i9 + 1;
                        wwaVarArr[i9] = wwaVar2;
                    }
                } else {
                    wwaVar2.b = i8 - i7;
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
            wwa wwaVar = (wwa) arrayList.get(i3);
            i2 += wwaVar.b;
            if (i2 >= f) {
                return wwaVar.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((wwa) o40.h(1, arrayList)).c;
    }
}
