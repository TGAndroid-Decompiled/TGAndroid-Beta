package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
public final class w27 extends gh9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final x27 r;

    public w27(x27 x27Var) {
        this.r = x27Var;
        Context context = x27Var.n;
        this.d = LayoutInflater.from(context);
        this.e = vvh.d(context, 2130968868);
        this.f = vvh.d(context, 2130968877);
        this.h = vvh.d(context, 2130968874);
        this.n = vvh.d(context, 2130968873);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        x27 x27Var = this.r;
        arrayList.add(new u27(x27Var.n.getString(2131689641)));
        ArrayList arrayList2 = x27Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new u27((v37) obj));
        }
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((u27) this.c.get(i)).b;
    }

    @Override
    public final void t(defpackage.ci9 r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w27.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new v27(this, layoutInflater.inflate(2131492934, viewGroup, false));
            }
            rfe.a();
            return null;
        }
        View inflate = layoutInflater.inflate(2131492933, viewGroup, false);
        ?? ci9Var = new ci9(inflate);
        ci9Var.v = (TextView) inflate.findViewById(2131296568);
        return ci9Var;
    }
}
