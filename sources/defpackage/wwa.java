package defpackage;

import java.util.ArrayList;
import java.util.Collections;
public final class wwa {
    public static final nna g = new nna((byte) 3);
    public static final nna h = new nna((byte) 4);
    public int d;
    public int e;
    public int f;
    public final vwa[] b = new vwa[5];
    public final ArrayList a = new ArrayList();
    public int c = -1;

    public final void a(float f, int i) {
        vwa vwaVar;
        int i2 = this.c;
        ArrayList arrayList = this.a;
        if (i2 != 1) {
            Collections.sort(arrayList, g);
            this.c = 1;
        }
        int i3 = this.f;
        vwa[] vwaVarArr = this.b;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.f = i4;
            vwaVar = vwaVarArr[i4];
        } else {
            vwaVar = new Object();
        }
        int i5 = this.d;
        this.d = i5 + 1;
        vwaVar.a = i5;
        vwaVar.b = i;
        vwaVar.c = f;
        arrayList.add(vwaVar);
        this.e += i;
        while (true) {
            int i6 = this.e;
            if (i6 > 2000) {
                int i7 = i6 - 2000;
                vwa vwaVar2 = (vwa) arrayList.get(0);
                int i8 = vwaVar2.b;
                if (i8 <= i7) {
                    this.e -= i8;
                    arrayList.remove(0);
                    int i9 = this.f;
                    if (i9 < 5) {
                        this.f = i9 + 1;
                        vwaVarArr[i9] = vwaVar2;
                    }
                } else {
                    vwaVar2.b = i8 - i7;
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
            vwa vwaVar = (vwa) arrayList.get(i3);
            i2 += vwaVar.b;
            if (i2 >= f) {
                return vwaVar.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((vwa) o40.h(1, arrayList)).c;
    }
}
