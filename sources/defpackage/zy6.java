package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
public final class zy6 extends vb9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final az6 r;

    public zy6(az6 az6Var) {
        this.r = az6Var;
        Context context = az6Var.n;
        this.d = LayoutInflater.from(context);
        this.e = v3i.d(context, 2130968868);
        this.f = v3i.d(context, 2130968877);
        this.h = v3i.d(context, 2130968874);
        this.n = v3i.d(context, 2130968873);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        az6 az6Var = this.r;
        arrayList.add(new xy6(az6Var.n.getString(2131689641)));
        ArrayList arrayList2 = az6Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new xy6((xz6) obj));
        }
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((xy6) this.c.get(i)).b;
    }

    @Override
    public final void t(defpackage.rc9 r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zy6.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new yy6(this, layoutInflater.inflate(2131492934, viewGroup, false));
            }
            une.a();
            return null;
        }
        View inflate = layoutInflater.inflate(2131492933, viewGroup, false);
        ?? rc9Var = new rc9(inflate);
        rc9Var.v = (TextView) inflate.findViewById(2131296568);
        return rc9Var;
    }
}
