package defpackage;

import android.content.Context;
import android.view.View;
public final class yca extends c38 {
    public final gmb c;
    public final Context d;
    public final bda e;

    public yca(bda bdaVar, gmb gmbVar, Context context) {
        this.e = bdaVar;
        this.c = gmbVar;
        this.d = context;
    }

    @Override
    public final void a(fsc fscVar, Object obj) {
        fscVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override
    public final int b() {
        return this.e.G.size();
    }

    @Override
    public final Object e(fsc fscVar, int i) {
        bda bdaVar = this.e;
        xca xcaVar = new xca(this, this.c, this.d, bdaVar.I, new kq9(this, (byte) 5));
        xcaVar.setTag(Integer.valueOf(i));
        xcaVar.setShadowDrawable(bdaVar.s);
        xcaVar.setPadding(0, bm.M(16.0f), 0, 0);
        xcaVar.f(bdaVar.E, (ada) bdaVar.G.get(i));
        xcaVar.setListBottomPadding(bdaVar.d);
        fscVar.addView(xcaVar);
        bdaVar.H.add(xcaVar);
        return xcaVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
