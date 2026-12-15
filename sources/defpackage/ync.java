package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
public final class ync extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public ync(Drawable.ConstantState constantState) {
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
        znc zncVar = new znc();
        zncVar.b = (VectorDrawable) this.a.newDrawable();
        return zncVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        znc zncVar = new znc();
        zncVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return zncVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        znc zncVar = new znc();
        zncVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return zncVar;
    }
}
