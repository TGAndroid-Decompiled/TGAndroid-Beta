package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class z80 implements Runnable {
    public final byte a;
    public final Object b;
    public final int c;
    public final long d;
    public final int e;
    public final Object f;

    public z80(int i, int i2, long j, wi7 wi7Var, ArrayList arrayList) {
        this.a = (byte) 5;
        this.b = wi7Var;
        this.d = j;
        this.f = arrayList;
        this.c = i;
        this.e = i2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z80.run():void");
    }

    public z80(l5 l5Var, TLObject tLObject, int i, long j, int i2, byte b) {
        this.a = b;
        this.b = l5Var;
        this.f = tLObject;
        this.c = i;
        this.d = j;
        this.e = i2;
    }

    public z80(dc6 dc6Var, int i, float[] fArr, int i2, long j) {
        this.a = (byte) 2;
        this.b = dc6Var;
        this.c = i;
        this.f = fArr;
        this.e = i2;
        this.d = j;
    }

    public z80(cw6 cw6Var, ArrayList arrayList, int i, int i2, long j) {
        this.a = (byte) 3;
        this.b = cw6Var;
        this.f = arrayList;
        this.c = i;
        this.e = i2;
        this.d = j;
    }

    public z80(wi7 wi7Var, int i, fyb fybVar, long j, int i2) {
        this.a = (byte) 4;
        this.b = wi7Var;
        this.c = i;
        this.f = fybVar;
        this.d = j;
        this.e = i2;
    }
}
