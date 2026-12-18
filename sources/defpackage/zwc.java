package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
public final class zwc extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public zwc(Drawable.ConstantState constantState) {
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
        axc axcVar = new axc();
        axcVar.b = (VectorDrawable) this.a.newDrawable();
        return axcVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        axc axcVar = new axc();
        axcVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return axcVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        axc axcVar = new axc();
        axcVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return axcVar;
    }
}
