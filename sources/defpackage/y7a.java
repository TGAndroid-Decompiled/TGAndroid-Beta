package defpackage;

import android.content.Context;
import android.view.View;
public final class y7a extends y08 {
    public final efb c;
    public final Context d;
    public final b8a e;

    public y7a(b8a b8aVar, efb efbVar, Context context) {
        this.e = b8aVar;
        this.c = efbVar;
        this.d = context;
    }

    @Override
    public final void a(erf erfVar, Object obj) {
        erfVar.removeView((View) obj);
        this.e.K.remove(obj);
    }

    @Override
    public final int b() {
        return this.e.J.size();
    }

    @Override
    public final Object e(erf erfVar, int i) {
        b8a b8aVar = this.e;
        x7a x7aVar = new x7a(this, this.c, this.d, b8aVar.L, new pk9(this, (byte) 6));
        x7aVar.setTag(Integer.valueOf(i));
        x7aVar.setShadowDrawable(b8aVar.s);
        x7aVar.setPadding(0, pm.M(16.0f), 0, 0);
        x7aVar.f(b8aVar.H, (a8a) b8aVar.J.get(i));
        x7aVar.setListBottomPadding(b8aVar.d);
        erfVar.addView(x7aVar);
        b8aVar.K.add(x7aVar);
        return x7aVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
