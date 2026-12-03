package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class zw4 extends rw4 {
    public final byte n0 = 0;
    public final Object o0;

    public zw4(int i, Context context, w73 w73Var, float f, String str) {
        super(i, context, w73Var, null, true, f, false, false);
        this.o0 = str;
    }

    @Override
    public final void a() {
        switch (this.n0) {
            case 1:
                nhb nhbVar = (nhb) this.o0;
                nhbVar.N0.setTranslationY(nhbVar.n.getMeasuredHeight() - nhbVar.N0.h());
                zfb zfbVar = nhbVar.r2;
                if (zfbVar != null) {
                    zfbVar.run();
                    nhbVar.r2 = null;
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void c(boolean z) {
        switch (this.n0) {
            case 1:
                if (((nhb) this.o0).g0 == 0 && z) {
                    ol.d3(new ncb(this, (byte) 8));
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.n0) {
            case 1:
                if (motionEvent.getAction() == 0 && motionEvent.getY() < h()) {
                    nhb nhbVar = (nhb) this.o0;
                    nhbVar.M0 = true;
                    nhbVar.d(false);
                    return true;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final String getTitle() {
        switch (this.n0) {
            case 0:
                return (String) this.o0;
            default:
                return super.getTitle();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.n0) {
            case 1:
                super.setTranslationY(f);
                nhb nhbVar = (nhb) this.o0;
                if (nhbVar.l2) {
                    float i = Utilities.i(1.0f - (f / (nhbVar.n.getMeasuredHeight() - nhbVar.N0.h())), 1.0f, 0.0f);
                    nhbVar.r.b(ol.M(-32.0f) * i);
                    nhbVar.r.setAlpha(1.0f - (0.6f * i));
                    nhbVar.j0.setAlpha(1.0f - i);
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public zw4(nhb nhbVar, int i, Context context, w73 w73Var, as6 as6Var, boolean z, boolean z2, boolean z3) {
        super(i, context, w73Var, as6Var, z, 1.39f, z2, z3);
        this.o0 = nhbVar;
    }
}
