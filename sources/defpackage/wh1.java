package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
public final class wh1 extends yv1 {
    public final byte je = 0;
    public final KeyEvent.Callback ke;

    public wh1(u56 u56Var) {
        super(null);
        this.ke = u56Var;
    }

    @Override
    public final long a() {
        switch (this.je) {
            case 2:
                return 0L;
            default:
                return super.a();
        }
    }

    @Override
    public final boolean g8() {
        switch (this.je) {
            case 2:
                return false;
            default:
                return super.g8();
        }
    }

    @Override
    public final Activity getParentActivity() {
        switch (this.je) {
            case 2:
                return nm.X(((u56) this.ke).getContext());
            default:
                return super.getParentActivity();
        }
    }

    @Override
    public final ule getResourceProvider() {
        switch (this.je) {
            case 2:
                return ((u56) this.ke).v1;
            default:
                return super.getResourceProvider();
        }
    }

    @Override
    public final k2d i() {
        switch (this.je) {
            case 2:
                return t9f.h(this.currentAccount).f();
            default:
                return super.i();
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        switch (this.je) {
            case 2:
                return false;
            default:
                return super.isLightStatusBar();
        }
    }

    @Override
    public final void onFragmentDestroy() {
        switch (this.je) {
            case 0:
                super.onFragmentDestroy();
                dz0 dz0Var = (dz0) this.ke;
                dz0Var.U(null);
                dz0Var.show();
                return;
            default:
                super.onFragmentDestroy();
                return;
        }
    }

    @Override
    public final void setNavigationBarColor(int i) {
        switch (this.je) {
            case 1:
                return;
            default:
                super.setNavigationBarColor(i);
                return;
        }
    }

    @Override
    public final void va(boolean z) {
        switch (this.je) {
            case 1:
                ((gw1) this.ke).b(z);
                return;
            default:
                return;
        }
    }

    public wh1(Bundle bundle, dz0 dz0Var) {
        super(bundle);
        this.ke = dz0Var;
    }

    public wh1(gw1 gw1Var, Bundle bundle) {
        super(bundle);
        this.ke = gw1Var;
    }

    private final void ce(int i) {
    }
}
