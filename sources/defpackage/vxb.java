package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class vxb extends wxb {
    public Drawable E;
    public int F;
    public boolean G;
    public final k0c x;
    public ColorDrawable y;

    public vxb(Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.x = k0cVar;
    }

    public void setBackground(boolean z) {
        int i;
        Context context = getContext();
        if (z) {
            i = 2131231238;
        } else {
            i = 2131231237;
        }
        int i2 = p0c.V6;
        k0c k0cVar = this.x;
        Drawable W0 = p0c.W0(context, i, p0c.u0(i2, k0cVar));
        ColorDrawable colorDrawable = new ColorDrawable(p0c.u0(p0c.U6, k0cVar));
        this.y = colorDrawable;
        this.E = W0;
        jp2 jp2Var = new jp2(colorDrawable, W0, 0, 0);
        jp2Var.x = true;
        setBackground(jp2Var);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            ColorDrawable colorDrawable = this.y;
            k0c k0cVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(p0c.u0(p0c.U6, k0cVar));
            }
            if (this.E != null) {
                int u0 = p0c.u0(p0c.V6, k0cVar);
                if (u0 != this.F || !this.G) {
                    this.F = u0;
                    this.G = true;
                    this.E.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
