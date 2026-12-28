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

    public wt0(ze zeVar, Context context, int i, long j, xcd xcdVar, File[] fileArr, wie wieVar, sv0 sv0Var, p pVar) {
        this.d = zeVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = xcdVar;
        this.h = fileArr;
        this.n = wieVar;
        this.r = sv0Var;
        this.s = pVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wt0.run():void");
    }

    public wt0(ze zeVar, TLObject tLObject, j5 j5Var, x26 x26Var, long j, Context context, e eVar, int i, cic cicVar) {
        this.d = zeVar;
        this.f = tLObject;
        this.h = j5Var;
        this.n = x26Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = cicVar;
    }

    public wt0(sc5 sc5Var, jjd jjdVar, rsc rscVar, oa5 oa5Var, String str, byte[] bArr, jg2 jg2Var, long j, int i) {
        this.d = sc5Var;
        this.e = jjdVar;
        this.f = rscVar;
        this.h = oa5Var;
        this.n = str;
        this.r = bArr;
        this.s = jg2Var;
        this.b = j;
        this.c = i;
    }

    public wt0(d8f d8fVar, TLObject tLObject, int i, Context context, wie wieVar, u41 u41Var, Boolean bool, long j, v18 v18Var) {
        this.d = d8fVar;
        this.f = tLObject;
        this.c = i;
        this.e = context;
        this.n = wieVar;
        this.h = u41Var;
        this.r = bool;
        this.b = j;
        this.s = v18Var;
    }
}
