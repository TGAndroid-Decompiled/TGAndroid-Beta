package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;
public final class zm2 extends FrameLayout {
    public final zw a;
    public vm2 b;
    public mkc c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public zm2(Activity activity, un4 un4Var) {
        super(activity);
        zw zwVar = new zw(this, activity);
        this.a = zwVar;
        zwVar.setAdapter(new xm2(this, activity, un4Var, (byte) 0));
        zwVar.setLayoutManager(new l96(0, false));
        zwVar.setClipToPadding(false);
        zwVar.setVisibility(8);
        zwVar.setWillNotDraw(false);
        zwVar.setOnItemClickListener(new u(this, (byte) 14));
        addView(zwVar, n0f.c(56.0f, -1));
    }

    public final void a(boolean z, boolean z2) {
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.e == z) {
            return;
        }
        this.e = z;
        float f = 0.0f;
        int i = 0;
        zw zwVar = this.a;
        if (z2) {
            zwVar.setVisibility(0);
            float f2 = this.d;
            if (z) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.f = ofFloat;
            ofFloat.addUpdateListener(new lt1(this, (byte) 16));
            this.f.addListener(new a8((byte) 21, this, z));
            this.f.setInterpolator(n63.h);
            this.f.setDuration(340L);
            this.f.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        this.d = f;
        zwVar.invalidate();
        if (!z) {
            i = 8;
        }
        zwVar.setVisibility(i);
    }

    public void setOnLayoutClick(mkc mkcVar) {
        this.c = mkcVar;
    }

    public void setSelected(vm2 vm2Var) {
        this.b = vm2Var;
        ul.X3(this.a);
    }
}
