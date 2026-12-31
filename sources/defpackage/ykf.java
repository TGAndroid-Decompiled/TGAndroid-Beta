package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
public final class ykf extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public ykf(Drawable.ConstantState constantState) {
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
        zkf zkfVar = new zkf();
        zkfVar.b = (VectorDrawable) this.a.newDrawable();
        return zkfVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        zkf zkfVar = new zkf();
        zkfVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return zkfVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        zkf zkfVar = new zkf();
        zkfVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return zkfVar;
    }
}
