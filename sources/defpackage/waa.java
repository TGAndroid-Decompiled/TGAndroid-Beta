package defpackage;

import android.content.Context;
import android.view.View;
public final class waa extends a18 {
    public final ujb c;
    public final Context d;
    public final zaa e;

    public waa(zaa zaaVar, ujb ujbVar, Context context) {
        this.e = zaaVar;
        this.c = ujbVar;
        this.d = context;
    }

    @Override
    public final void a(vpc vpcVar, Object obj) {
        vpcVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override
    public final int b() {
        return this.e.G.size();
    }

    @Override
    public final Object e(vpc vpcVar, int i) {
        zaa zaaVar = this.e;
        vaa vaaVar = new vaa(this, this.c, this.d, zaaVar.I, new pw9(this, (byte) 4));
        vaaVar.setTag(Integer.valueOf(i));
        vaaVar.setShadowDrawable(zaaVar.s);
        vaaVar.setPadding(0, pl.M(16.0f), 0, 0);
        vaaVar.f(zaaVar.E, (yaa) zaaVar.G.get(i));
        vaaVar.setListBottomPadding(zaaVar.d);
        vpcVar.addView(vaaVar);
        zaaVar.H.add(vaaVar);
        return vaaVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
