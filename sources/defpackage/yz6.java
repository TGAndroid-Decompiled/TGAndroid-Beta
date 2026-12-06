package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
public final class yz6 extends ie9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final zz6 r;

    public yz6(zz6 zz6Var) {
        this.r = zz6Var;
        Context context = zz6Var.n;
        this.d = LayoutInflater.from(context);
        this.e = d2f.d(context, 2130968868);
        this.f = d2f.d(context, 2130968877);
        this.h = d2f.d(context, 2130968874);
        this.n = d2f.d(context, 2130968873);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        zz6 zz6Var = this.r;
        arrayList.add(new wz6(zz6Var.n.getString(2131689641)));
        ArrayList arrayList2 = zz6Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new wz6((x07) obj));
        }
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((wz6) this.c.get(i)).b;
    }

    @Override
    public final void t(defpackage.ef9 r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz6.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new xz6(this, layoutInflater.inflate(2131492934, viewGroup, false));
            }
            fpb.b();
            return null;
        }
        View inflate = layoutInflater.inflate(2131492933, viewGroup, false);
        ?? ef9Var = new ef9(inflate);
        ef9Var.v = (TextView) inflate.findViewById(2131296568);
        return ef9Var;
    }
}
