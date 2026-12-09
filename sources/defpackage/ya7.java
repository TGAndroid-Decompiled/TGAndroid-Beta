package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class ya7 extends FrameLayout implements fwb {
    public final iwb a;
    public final ho b;
    public final ho c;

    public ya7(Context context, iwb iwbVar) {
        super(context);
        this.a = iwbVar;
        ho hoVar = new ho(true, true, true);
        this.b = hoVar;
        t63 t63Var = t63.h;
        hoVar.n(0.3f, 430L, t63Var);
        hoVar.x(bm.o());
        hoVar.u(nwb.w0(nwb.A8, iwbVar));
        hoVar.w(bm.M(18.0f));
        hoVar.q(!kh6.a0);
        hoVar.setCallback(this);
        Point point = bm.q;
        hoVar.N = point.x;
        ho hoVar2 = new ho(true, true, true);
        this.c = hoVar2;
        hoVar2.n(0.3f, 430L, t63Var);
        hoVar2.u(nwb.w0(nwb.B8, iwbVar));
        hoVar2.w(bm.M(14.0f));
        hoVar2.q(!kh6.a0);
        hoVar2.setCallback(this);
        hoVar2.N = point.x;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        if (z && !kh6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c.t(charSequence, z2, true);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.B8));
    }

    public final void b(CharSequence charSequence, boolean z) {
        boolean z2;
        if (z && !kh6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.t(charSequence, z2, true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = bm.M(29.0f);
        int M2 = bm.M(18.83f);
        ho hoVar = this.c;
        int paddingLeft = getPaddingLeft();
        int M3 = r0 - bm.M(32.0f);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int M4 = bm.M(32.0f) + r0;
        ho hoVar2 = this.b;
        hoVar2.setBounds(paddingLeft, M3, measuredWidth, M4);
        hoVar2.draw(canvas);
        hoVar.setBounds(getPaddingLeft(), r0 - bm.M(32.0f), getMeasuredWidth() - getPaddingRight(), bm.M(32.0f) + r0);
        hoVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), 1073741824));
        setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
    }

    @Override
    public final void updateColors() {
        try {
            ho hoVar = this.b;
            iwb iwbVar = this.a;
            if (hoVar != null) {
                hoVar.u(nwb.w0(nwb.A8, iwbVar));
            }
            ho hoVar2 = this.c;
            if (hoVar2 != null) {
                hoVar2.u(nwb.w0(nwb.B8, iwbVar));
            }
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.b != drawable && this.c != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
