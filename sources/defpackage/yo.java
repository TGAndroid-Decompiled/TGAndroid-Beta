package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
public final class yo extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public yo(Drawable.ConstantState constantState) {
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
        zo zoVar = new zo(null);
        Drawable newDrawable = this.a.newDrawable();
        zoVar.b = newDrawable;
        newDrawable.setCallback(zoVar.e);
        return zoVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        zo zoVar = new zo(null);
        Drawable newDrawable = this.a.newDrawable(resources);
        zoVar.b = newDrawable;
        newDrawable.setCallback(zoVar.e);
        return zoVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        zo zoVar = new zo(null);
        Drawable newDrawable = this.a.newDrawable(resources, theme);
        zoVar.b = newDrawable;
        newDrawable.setCallback(zoVar.e);
        return zoVar;
    }
}
