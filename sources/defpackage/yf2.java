package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;
public final class yf2 extends e76 {
    public final byte I;
    public final Object J;

    public yf2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override
    public final void R(xh2 xh2Var, rb9 rb9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(xh2Var, rb9Var, v4Var);
                if (!((vi4) obj).isEnabled()) {
                    v4Var.p(false);
                    return;
                }
                return;
            case 9:
                super.R(xh2Var, rb9Var, v4Var);
                if (((tmc) obj).W) {
                    v4Var.p(false);
                    return;
                }
                return;
            default:
                super.R(xh2Var, rb9Var, v4Var);
                return;
        }
    }

    @Override
    public final int V0(rb9 rb9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (((odc) obj).i3) {
                    return hl.q.y;
                }
                return super.V0(rb9Var);
            case 8:
                if (((x4c) obj).i3) {
                    return hl.q.y;
                }
                return super.V0(rb9Var);
            default:
                return super.V0(rb9Var);
        }
    }

    @Override
    public final void j1(boolean z) {
        int i;
        switch (this.I) {
            case 3:
                super.j1(z);
                g47 g47Var = ((h47) this.J).b;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                g47Var.setTranslationY(hl.M(6.0f) * i);
                return;
            default:
                super.j1(z);
                return;
        }
    }

    @Override
    public final int l0(int i, xh2 xh2Var, rb9 rb9Var) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = this.I;
        Object obj = this.J;
        boolean z4 = false;
        switch (b) {
            case 1:
                if (((ih4) obj).K.i()) {
                    i = 0;
                }
                return super.l0(i, xh2Var, rb9Var);
            case 4:
                w79 w79Var = (w79) obj;
                fu fuVar = w79Var.b;
                if (i < 0 && w79Var.C0 != 0.0f) {
                    float pullingLeftProgress = w79Var.getPullingLeftProgress();
                    w79Var.C0 += i;
                    float pullingLeftProgress2 = w79Var.getPullingLeftProgress();
                    if (pullingLeftProgress > 1.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (pullingLeftProgress2 > 1.0f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z2 != z3) {
                        try {
                            fuVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f2 = w79Var.C0;
                    if (f2 < 0.0f) {
                        i = (int) f2;
                        w79Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    st stVar = w79Var.T;
                    if (stVar != null) {
                        stVar.invalidate();
                    }
                    fuVar.invalidate();
                }
                int l0 = super.l0(i, xh2Var, rb9Var);
                if (i > 0 && l0 == 0 && fuVar.getScrollState() == 1 && w79Var.n()) {
                    ValueAnimator valueAnimator = w79Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        w79Var.z0.cancel();
                    }
                    int i2 = (w79Var.getPullingLeftProgress() > 1.0f ? 1 : (w79Var.getPullingLeftProgress() == 1.0f ? 0 : -1));
                    if (i2 > 0) {
                        f = 0.05f;
                    } else {
                        f = 0.6f;
                    }
                    w79Var.C0 = (i * f) + w79Var.C0;
                    float pullingLeftProgress3 = w79Var.getPullingLeftProgress();
                    if (i2 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (pullingLeftProgress3 > 1.0f) {
                        z4 = true;
                    }
                    if (z != z4) {
                        try {
                            fuVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    st stVar2 = w79Var.T;
                    if (stVar2 != null) {
                        stVar2.invalidate();
                    }
                    fuVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, xh2Var, rb9Var);
        }
    }

    @Override
    public final int n0(int i, xh2 xh2Var, rb9 rb9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                lg2 lg2Var = (lg2) obj;
                if (!lg2Var.R && lg2Var.O == 0 && lg2Var.F.size() == 0) {
                    return 0;
                }
                return super.n0(i, xh2Var, rb9Var);
            case 5:
                poa poaVar = (poa) obj;
                if (i > 0 && poaVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((poaVar.getHeight() - poaVar.V) * 0.5f)));
                        float p = poaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - poaVar.V)));
                        }
                        if (min != 0) {
                            int n0 = super.n0(min, xh2Var, rb9Var);
                            i2 += n0;
                            if (n0 < min) {
                                return i2;
                            }
                        } else {
                            return i2;
                        }
                    }
                    return i2;
                }
                return super.n0(i, xh2Var, rb9Var);
            default:
                return super.n0(i, xh2Var, rb9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, rb9 rb9Var, int i) {
        switch (this.I) {
            case 1:
                bh4 bh4Var = new bh4(this, recyclerView.getContext());
                bh4Var.a = i;
                v0(bh4Var);
                return;
            case 9:
                omc omcVar = new omc(this, recyclerView.getContext());
                omcVar.a = i;
                v0(omcVar);
                return;
            default:
                super.u0(recyclerView, rb9Var, i);
                return;
        }
    }

    @Override
    public final boolean x0() {
        switch (this.I) {
            case 1:
                return true;
            case 2:
            case 3:
            case 6:
                return false;
            case 4:
            case 5:
            default:
                return super.x0();
        }
    }

    @Override
    public final void y0(rb9 rb9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                return;
            default:
                super.y0(rb9Var, iArr);
                return;
        }
    }

    public yf2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    public yf2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    public yf2(odc odcVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = odcVar;
    }
}
