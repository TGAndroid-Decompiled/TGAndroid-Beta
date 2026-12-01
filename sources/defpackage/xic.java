package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
public final class xic extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public xic(Drawable.ConstantState constantState) {
        this.a = constantState;
    }

    @Override
    public final boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override
    public int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override
    public final Drawable newDrawable() {
        yic yicVar = new yic();
        yicVar.b = (VectorDrawable) this.a.newDrawable();
        return yicVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        yic yicVar = new yic();
        yicVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return yicVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        yic yicVar = new yic();
        yicVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return yicVar;
    }
}
