package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class zsb extends atb {
    public Drawable E;
    public int F;
    public boolean G;
    public final nvb x;
    public ColorDrawable y;

    public zsb(Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.x = nvbVar;
    }

    public void setBackground(boolean z) {
        int i;
        Context context = getContext();
        if (z) {
            i = 2131231236;
        } else {
            i = 2131231235;
        }
        int i2 = svb.b7;
        nvb nvbVar = this.x;
        Drawable W0 = svb.W0(context, i, svb.w0(i2, nvbVar));
        ColorDrawable colorDrawable = new ColorDrawable(svb.w0(svb.a7, nvbVar));
        this.y = colorDrawable;
        this.E = W0;
        uo2 uo2Var = new uo2(colorDrawable, W0, 0, 0);
        uo2Var.x = true;
        setBackground(uo2Var);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            ColorDrawable colorDrawable = this.y;
            nvb nvbVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(svb.w0(svb.a7, nvbVar));
            }
            if (this.E != null) {
                int w0 = svb.w0(svb.b7, nvbVar);
                if (w0 != this.F || !this.G) {
                    this.F = w0;
                    this.G = true;
                    this.E.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
