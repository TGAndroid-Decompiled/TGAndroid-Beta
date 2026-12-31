package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
public final class wl3 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public wl3(int i, String str, boolean z, ibd ibdVar, v62 v62Var) {
        this.a = (byte) 8;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = ibdVar;
        this.e = v62Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wl3.run():void");
    }

    public wl3(g27 g27Var, h27 h27Var, int i, f27 f27Var, boolean z) {
        this.a = (byte) 2;
        this.f = g27Var;
        this.c = h27Var;
        this.b = i;
        this.e = f27Var;
        this.d = z;
    }

    public wl3(gg7 gg7Var, iqb iqbVar, boolean z, int i, in1 in1Var) {
        this.a = (byte) 3;
        this.f = gg7Var;
        this.c = iqbVar;
        this.d = z;
        this.b = i;
        this.e = in1Var;
    }

    public wl3(q38 q38Var, e78 e78Var, int i, boolean z, gt5 gt5Var) {
        this.a = (byte) 4;
        this.f = q38Var;
        this.c = e78Var;
        this.b = i;
        this.d = z;
        this.e = gt5Var;
    }

    public wl3(hba hbaVar, TLObject tLObject, waa waaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = hbaVar;
        this.e = tLObject;
        this.c = waaVar;
        this.d = z;
        this.b = i;
    }

    public wl3(c0b c0bVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = c0bVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public wl3(kgf kgfVar, int i, oee oeeVar, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = kgfVar;
        this.b = i;
        this.c = oeeVar;
        this.d = z;
        this.e = tLObject;
    }

    public wl3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 7;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
