package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
public final class ylc extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public ylc(Drawable.ConstantState constantState) {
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
        zlc zlcVar = new zlc();
        zlcVar.b = (VectorDrawable) this.a.newDrawable();
        return zlcVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources) {
        zlc zlcVar = new zlc();
        zlcVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return zlcVar;
    }

    @Override
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        zlc zlcVar = new zlc();
        zlcVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return zlcVar;
    }
}
