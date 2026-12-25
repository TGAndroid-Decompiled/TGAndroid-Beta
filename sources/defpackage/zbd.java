package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class zbd extends az7 {
    public final ViewGroup V1;
    public final View[] W1;
    public final Context X1;

    public zbd(Context context, ViewGroup viewGroup, z6c z6cVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, z6cVar);
        this.V1 = viewGroup2;
        this.W1 = viewArr;
        this.X1 = context2;
    }

    @Override
    public final void K0(float f) {
        super.K0(f);
        if (this.V1 instanceof o4d) {
            this.t0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override
    public final boolean Q0() {
        return !(this.V1 instanceof o4d);
    }

    @Override
    public final int U0() {
        return d7c.u0(d7c.X5, this.K0);
    }

    @Override
    public final void show() {
        super.show();
        if (this.V1 instanceof o4d) {
            View[] viewArr = this.W1;
            if (viewArr[0] == null) {
                ama amaVar = new ama(this, this.X1);
                viewArr[0] = amaVar;
                this.b.addView(amaVar, 0, eff.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.m1.setPadding(0, 0, 0, 0);
        }
    }
}
