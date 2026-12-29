package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zt7 implements Runnable {
    public final byte a = 3;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public zt7(int i, w61 w61Var, itc itcVar, TLObject tLObject, boolean z, boolean z2, dz0[] dz0VarArr) {
        this.e = w61Var;
        this.h = dz0VarArr;
        this.d = i;
        this.b = z;
        this.n = itcVar;
        this.c = z2;
        this.f = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zt7.run():void");
    }

    public zt7(xu7 xu7Var, TLObject tLObject, tu7 tu7Var, int i, boolean z, String str, boolean z2) {
        this.e = xu7Var;
        this.f = tLObject;
        this.h = tu7Var;
        this.d = i;
        this.b = z;
        this.n = str;
        this.c = z2;
    }

    public zt7(iz9 iz9Var, cy9 cy9Var, boolean z, File file, boolean z2, int i, fz9 fz9Var) {
        this.e = iz9Var;
        this.f = cy9Var;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = fz9Var;
    }

    public zt7(oha ohaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = ohaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
