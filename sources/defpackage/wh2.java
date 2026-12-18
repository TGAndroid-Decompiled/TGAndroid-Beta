package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public final class wh2 extends an9 {
    public final f6c c;
    public ArrayList d;
    public WeakReference e;
    public final int h;
    public final boolean n;
    public final long r;
    public int f = -1;
    public final HashMap s = new HashMap();
    public final HashMap w = new HashMap();

    public wh2(int i, long j, f6c f6cVar, int i2) {
        this.n = i2;
        this.r = j;
        this.c = f6cVar;
        this.h = i;
    }

    @Override
    public final boolean D(co9 co9Var) {
        return false;
    }

    public final void E(int i) {
        q9c q9cVar;
        int i2 = this.f;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0) {
            g(i2);
            WeakReference weakReference = this.e;
            if (weakReference == null) {
                q9cVar = null;
            } else {
                q9cVar = (q9c) weakReference.get();
            }
            if (q9cVar != null) {
                q9cVar.setSelected(false);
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
    public final void t(defpackage.co9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh2.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new co9(new q9c(this.h, this.n ? 1 : 0, this.c, context));
    }
}
