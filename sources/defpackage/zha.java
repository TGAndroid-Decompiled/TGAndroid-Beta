package defpackage;

import android.view.View;
public final class zha implements View.OnClickListener {
    public final hia a;

    public zha(hia hiaVar) {
        this.a = hiaVar;
    }

    @Override
    public final void onClick(View view) {
        db9 db9Var = this.a.j1;
        if (!db9Var.b() && db9Var.getAnimatedDrawable() != null) {
            db9Var.getAnimatedDrawable().I(40);
            db9Var.d();
        }
    }
}
