package defpackage;

import java.util.ArrayList;
import java.util.Collections;
public final class yya {
    public static final jla g = new jla((byte) 5);
    public static final jla h = new jla((byte) 6);
    public int d;
    public int e;
    public int f;
    public final xya[] b = new xya[5];
    public final ArrayList a = new ArrayList();
    public int c = -1;

    public final void a(float f, int i) {
        xya xyaVar;
        int i2 = this.c;
        ArrayList arrayList = this.a;
        if (i2 != 1) {
            Collections.sort(arrayList, g);
            this.c = 1;
        }
        int i3 = this.f;
        xya[] xyaVarArr = this.b;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.f = i4;
            xyaVar = xyaVarArr[i4];
        } else {
            xyaVar = new Object();
        }
        int i5 = this.d;
        this.d = i5 + 1;
        xyaVar.a = i5;
        xyaVar.b = i;
        xyaVar.c = f;
        arrayList.add(xyaVar);
        this.e += i;
        while (true) {
            int i6 = this.e;
            if (i6 > 2000) {
                int i7 = i6 - 2000;
                xya xyaVar2 = (xya) arrayList.get(0);
                int i8 = xyaVar2.b;
                if (i8 <= i7) {
                    this.e -= i8;
                    arrayList.remove(0);
                    int i9 = this.f;
                    if (i9 < 5) {
                        this.f = i9 + 1;
                        xyaVarArr[i9] = xyaVar2;
                    }
                } else {
                    xyaVar2.b = i8 - i7;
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
            xya xyaVar = (xya) arrayList.get(i3);
            i2 += xyaVar.b;
            if (i2 >= f) {
                return xyaVar.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((xya) o40.h(1, arrayList)).c;
    }
}
