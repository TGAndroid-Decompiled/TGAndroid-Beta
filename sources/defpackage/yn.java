package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
public final class yn extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public yn(Drawable.ConstantState constantState) {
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
        zn znVar = new zn(null);
        Drawable newDrawable = this.a.newDrawable();
        znVar.b = newDrawable;
        newDrawable.setCallback(znVar.e);
        return znVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        zn znVar = new zn(null);
        Drawable newDrawable = this.a.newDrawable(resources);
        znVar.b = newDrawable;
        newDrawable.setCallback(znVar.e);
        return znVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        zn znVar = new zn(null);
        Drawable newDrawable = this.a.newDrawable(resources, theme);
        znVar.b = newDrawable;
        newDrawable.setCallback(znVar.e);
        return znVar;
    }
}
