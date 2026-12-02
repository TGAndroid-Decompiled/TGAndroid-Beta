package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
public final class xn extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public xn(Drawable.ConstantState constantState) {
        this.a = constantState;
    }

    @Override
    public final boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override
    public final int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override
    public final Drawable newDrawable() {
        yn ynVar = new yn(null);
        Drawable newDrawable = this.a.newDrawable();
        ynVar.b = newDrawable;
        newDrawable.setCallback(ynVar.e);
        return ynVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        yn ynVar = new yn(null);
        Drawable newDrawable = this.a.newDrawable(resources);
        ynVar.b = newDrawable;
        newDrawable.setCallback(ynVar.e);
        return ynVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        yn ynVar = new yn(null);
        Drawable newDrawable = this.a.newDrawable(resources, theme);
        ynVar.b = newDrawable;
        newDrawable.setCallback(ynVar.e);
        return ynVar;
    }
}
