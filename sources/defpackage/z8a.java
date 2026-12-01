package defpackage;

import android.content.Context;
import android.view.View;
public final class z8a extends dz7 {
    public final ohb c;
    public final Context d;
    public final c9a e;

    public z8a(c9a c9aVar, ohb ohbVar, Context context) {
        this.e = c9aVar;
        this.c = ohbVar;
        this.d = context;
    }

    @Override
    public final void a(lnc lncVar, Object obj) {
        lncVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override
    public final int b() {
        return this.e.G.size();
    }

    @Override
    public final Object e(lnc lncVar, int i) {
        c9a c9aVar = this.e;
        y8a y8aVar = new y8a(this, this.c, this.d, c9aVar.I, new lm9(this, (byte) 5));
        y8aVar.setTag(Integer.valueOf(i));
        y8aVar.setShadowDrawable(c9aVar.s);
        y8aVar.setPadding(0, gl.M(16.0f), 0, 0);
        y8aVar.f(c9aVar.E, (b9a) c9aVar.G.get(i));
        y8aVar.setListBottomPadding(c9aVar.d);
        lncVar.addView(y8aVar);
        c9aVar.H.add(y8aVar);
        return y8aVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
