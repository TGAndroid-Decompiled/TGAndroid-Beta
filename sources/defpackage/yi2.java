package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public final class yi2 extends tn9 {
    public final z6c c;
    public ArrayList d;
    public WeakReference e;
    public final int h;
    public final boolean n;
    public final long r;
    public int f = -1;
    public final HashMap s = new HashMap();
    public final HashMap w = new HashMap();

    public yi2(int i, long j, z6c z6cVar, int i2) {
        this.n = i2;
        this.r = j;
        this.c = z6cVar;
        this.h = i;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return false;
    }

    public final void E(int i) {
        jac jacVar;
        int i2 = this.f;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0) {
            g(i2);
            WeakReference weakReference = this.e;
            if (weakReference == null) {
                jacVar = null;
            } else {
                jacVar = (jac) weakReference.get();
            }
            if (jacVar != null) {
                jacVar.setSelected(false);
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
    public final void t(defpackage.vo9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi2.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new vo9(new jac(this.h, this.n ? 1 : 0, this.c, context));
    }
}
