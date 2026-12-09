package defpackage;

import android.view.View;
public final class xga implements View.OnClickListener {
    public final fha a;

    public xga(fha fhaVar) {
        this.a = fhaVar;
    }

    @Override
    public final void onClick(View view) {
        la9 la9Var = this.a.j1;
        if (!la9Var.b() && la9Var.getAnimatedDrawable() != null) {
            la9Var.getAnimatedDrawable().I(40);
            la9Var.d();
        }
    }
}
