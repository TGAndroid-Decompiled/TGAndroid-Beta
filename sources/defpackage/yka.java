package defpackage;

import android.content.Context;
import android.view.View;
public final class yka extends x98 {
    public final kub c;
    public final Context d;
    public final bla e;

    public yka(bla blaVar, kub kubVar, Context context) {
        this.e = blaVar;
        this.c = kubVar;
        this.d = context;
    }

    @Override
    public final void a(z2d z2dVar, Object obj) {
        z2dVar.removeView((View) obj);
        this.e.K.remove(obj);
    }

    @Override
    public final int b() {
        return this.e.J.size();
    }

    @Override
    public final Object e(z2d z2dVar, int i) {
        bla blaVar = this.e;
        xka xkaVar = new xka(this, this.c, this.d, blaVar.L, new nx9(this, (byte) 5));
        xkaVar.setTag(Integer.valueOf(i));
        xkaVar.setShadowDrawable(blaVar.s);
        xkaVar.setPadding(0, cm.M(16.0f), 0, 0);
        xkaVar.f(blaVar.H, (ala) blaVar.J.get(i));
        xkaVar.setListBottomPadding(blaVar.d);
        z2dVar.addView(xkaVar);
        blaVar.K.add(xkaVar);
        return xkaVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
