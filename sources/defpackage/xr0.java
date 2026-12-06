package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class xr0 extends tqc {
    public final byte W;
    public Object a0;
    public final FrameLayout b0;

    public xr0(FrameLayout frameLayout, Context context, nvb nvbVar, Object obj, byte b) {
        super(context, nvbVar);
        this.W = b;
        this.b0 = frameLayout;
        this.a0 = obj;
    }

    @Override
    public final void A(int i) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                lna lnaVar = (lna) frameLayout;
                String currentLang = lnaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    lnaVar.H.W0();
                    return;
                }
                return;
            case 1:
                ((mna) frameLayout).o();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    return;
                }
                return;
            default:
                ((pna) frameLayout).b.c0.get(i, -1);
                ((ona) this.a0).d.T0(1.0f);
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.W) {
            case 1:
                mna mnaVar = (mna) this.b0;
                sqc sqcVar = mnaVar.n;
                if (mnaVar.b() && sqcVar != null) {
                    SpannableStringBuilder spannableStringBuilder = mnaVar.L;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(fg6.M0(2131750050, null)));
                        ro2 ro2Var = new ro2(2131232584, 0);
                        ro2Var.H = 0.8f;
                        spannableStringBuilder.setSpan(ro2Var, 0, 1, 33);
                        mnaVar.L = spannableStringBuilder;
                    }
                    sqcVar.a(-1, spannableStringBuilder);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean c(MotionEvent motionEvent) {
        boolean z;
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                z = ((lna) frameLayout).H.F1;
                break;
            case 1:
                z = ((mna) frameLayout).h();
                break;
            default:
                return super.c(motionEvent);
        }
        return !z;
    }

    @Override
    public final void w(boolean z) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                lna lnaVar = (lna) frameLayout;
                String currentLang = lnaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    lnaVar.H.W0();
                    return;
                }
                return;
            case 1:
                mna mnaVar = (mna) frameLayout;
                mnaVar.o();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                mnaVar.s();
                return;
            default:
                ((ona) this.a0).d.T0(((pna) frameLayout).b.getAnimatingIndicatorProgress());
                return;
        }
    }

    @Override
    public final void y(int i) {
        switch (this.W) {
            case 0:
                lna lnaVar = (lna) this.b0;
                String currentLang = lnaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    lnaVar.H.W0();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void z(int i, boolean z) {
        switch (this.W) {
            case 2:
                int i2 = ((pna) this.b0).b.c0.get(i, -1);
                oqa oqaVar = ((ona) this.a0).d;
                if (i2 <= 0) {
                    oqaVar.b1(8, z);
                    return;
                } else {
                    oqaVar.b1(oqaVar.y1(i2).a, z);
                    return;
                }
            default:
                super.z(i, z);
                return;
        }
    }

    public xr0(lna lnaVar, Context context) {
        super(context, null);
        this.W = (byte) 0;
        this.b0 = lnaVar;
    }
}
