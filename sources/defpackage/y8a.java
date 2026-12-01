package defpackage;

import android.content.Context;
import android.view.View;
public final class y8a extends cz7 {
    public final nhb c;
    public final Context d;
    public final b9a e;

    public y8a(b9a b9aVar, nhb nhbVar, Context context) {
        this.e = b9aVar;
        this.c = nhbVar;
        this.d = context;
    }

    @Override
    public final void a(hnc hncVar, Object obj) {
        hncVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override
    public final int b() {
        return this.e.G.size();
    }

    @Override
    public final Object e(hnc hncVar, int i) {
        b9a b9aVar = this.e;
        x8a x8aVar = new x8a(this, this.c, this.d, b9aVar.I, new km9(this, (byte) 5));
        x8aVar.setTag(Integer.valueOf(i));
        x8aVar.setShadowDrawable(b9aVar.s);
        x8aVar.setPadding(0, gl.M(16.0f), 0, 0);
        x8aVar.f(b9aVar.E, (a9a) b9aVar.G.get(i));
        x8aVar.setListBottomPadding(b9aVar.d);
        hncVar.addView(x8aVar);
        b9aVar.H.add(x8aVar);
        return x8aVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
