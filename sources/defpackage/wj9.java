package defpackage;

import android.app.Activity;
import android.widget.ImageView;
public final class wj9 extends w31 {
    public final xj9 c;

    public wj9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        xj9 xj9Var = new xj9();
        this.c = xj9Var;
        imageView.setImageDrawable(xj9Var);
    }

    @Override
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        xj9 xj9Var = this.c;
        xj9Var.getClass();
        xj9Var.g = System.currentTimeMillis();
        xj9Var.invalidateSelf();
    }

    @Override
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        xj9 xj9Var = this.c;
        xj9Var.g = -1L;
        xj9Var.invalidateSelf();
    }
}
