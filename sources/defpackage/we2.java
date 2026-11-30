package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public final class we2 extends qa9 {
    public final trb c;
    public ArrayList d;
    public WeakReference e;
    public final int h;
    public final boolean n;
    public final long r;
    public int f = -1;
    public final HashMap s = new HashMap();
    public final HashMap w = new HashMap();

    public we2(int i, long j, trb trbVar, int i2) {
        this.n = i2;
        this.r = j;
        this.c = trbVar;
        this.h = i;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return false;
    }

    public final void E(int i) {
        xub xubVar;
        int i2 = this.f;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0) {
            g(i2);
            WeakReference weakReference = this.e;
            if (weakReference == null) {
                xubVar = null;
            } else {
                xubVar = (xub) weakReference.get();
            }
            if (xubVar != null) {
                xubVar.setSelected(false);
            }
        }
        this.f = i;
        g(i);
    }

    @Override
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override
    public final void t(defpackage.ub9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.we2.t(ub9, int):void");
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new ub9(new xub(this.h, this.n ? 1 : 0, this.c, context));
    }
}
