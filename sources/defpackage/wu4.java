package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class wu4 extends tu4 {
    public final byte l0 = 0;
    public final Object m0;

    public wu4(int i, Context context, g63 g63Var, float f, String str) {
        super(i, context, g63Var, null, true, f, false, false);
        this.m0 = str;
    }

    @Override
    public final void a() {
        switch (this.l0) {
            case 1:
                jeb jebVar = (jeb) this.m0;
                jebVar.N0.setTranslationY(jebVar.n.getMeasuredHeight() - jebVar.N0.g());
                cdb cdbVar = jebVar.r2;
                if (cdbVar != null) {
                    cdbVar.run();
                    jebVar.r2 = null;
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void c(boolean z) {
        switch (this.l0) {
            case 1:
                if (((jeb) this.m0).g0 == 0 && z) {
                    gl.d3(new ibb(this, (byte) 5));
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.l0) {
            case 1:
                if (motionEvent.getAction() == 0 && motionEvent.getY() < g()) {
                    jeb jebVar = (jeb) this.m0;
                    jebVar.M0 = true;
                    jebVar.d(false);
                    return true;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final String getTitle() {
        switch (this.l0) {
            case 0:
                return (String) this.m0;
            default:
                return super.getTitle();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.l0) {
            case 1:
                super.setTranslationY(f);
                jeb jebVar = (jeb) this.m0;
                if (jebVar.l2) {
                    float i = Utilities.i(1.0f - (f / (jebVar.n.getMeasuredHeight() - jebVar.N0.g())), 1.0f, 0.0f);
                    jebVar.r.b(gl.M(-32.0f) * i);
                    jebVar.r.setAlpha(1.0f - (0.6f * i));
                    jebVar.j0.setAlpha(1.0f - i);
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public wu4(jeb jebVar, int i, Context context, g63 g63Var, hp6 hp6Var, boolean z, boolean z2, boolean z3) {
        super(i, context, g63Var, hp6Var, z, 1.39f, z2, z3);
        this.m0 = jebVar;
    }
}
