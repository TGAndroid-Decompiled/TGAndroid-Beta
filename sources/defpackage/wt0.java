package defpackage;

import android.content.Context;
import java.io.File;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class wt0 implements Runnable {
    public final byte a = 3;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object h;
    public final Object n;
    public final Object r;
    public final Object s;

    public wt0(ze zeVar, Context context, int i, long j, qfd qfdVar, File[] fileArr, ule uleVar, sv0 sv0Var, p pVar) {
        this.d = zeVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = qfdVar;
        this.h = fileArr;
        this.n = uleVar;
        this.r = sv0Var;
        this.s = pVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wt0.run():void");
    }

    public wt0(ze zeVar, TLObject tLObject, j5 j5Var, y26 y26Var, long j, Context context, e eVar, int i, ukc ukcVar) {
        this.d = zeVar;
        this.f = tLObject;
        this.h = j5Var;
        this.n = y26Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = ukcVar;
    }

    public wt0(uc5 uc5Var, dmd dmdVar, kvc kvcVar, pa5 pa5Var, String str, byte[] bArr, kg2 kg2Var, long j, int i) {
        this.d = uc5Var;
        this.e = dmdVar;
        this.f = kvcVar;
        this.h = pa5Var;
        this.n = str;
        this.r = bArr;
        this.s = kg2Var;
        this.b = j;
        this.c = i;
    }

    public wt0(ubf ubfVar, TLObject tLObject, int i, Context context, ule uleVar, v41 v41Var, Boolean bool, long j, n38 n38Var) {
        this.d = ubfVar;
        this.f = tLObject;
        this.c = i;
        this.e = context;
        this.n = uleVar;
        this.h = v41Var;
        this.r = bool;
        this.b = j;
        this.s = n38Var;
    }
}
