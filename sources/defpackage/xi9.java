package defpackage;

import android.app.Activity;
import android.widget.ImageView;
public final class xi9 extends w31 {
    public final yi9 c;

    public xi9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        yi9 yi9Var = new yi9();
        this.c = yi9Var;
        imageView.setImageDrawable(yi9Var);
    }

    @Override
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        yi9 yi9Var = this.c;
        yi9Var.getClass();
        yi9Var.g = System.currentTimeMillis();
        yi9Var.invalidateSelf();
    }

    @Override
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        yi9 yi9Var = this.c;
        yi9Var.g = -1L;
        yi9Var.invalidateSelf();
    }
}
