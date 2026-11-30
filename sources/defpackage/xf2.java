package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;
public final class xf2 extends a66 {
    public final byte I;
    public final Object J;

    public xf2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override
    public final void R(wh2 wh2Var, ka9 ka9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(wh2Var, ka9Var, v4Var);
                if (!((oi4) obj).isEnabled()) {
                    v4Var.p(false);
                    return;
                }
                return;
            case 9:
                super.R(wh2Var, ka9Var, v4Var);
                if (((llc) obj).W) {
                    v4Var.p(false);
                    return;
                }
                return;
            default:
                super.R(wh2Var, ka9Var, v4Var);
                return;
        }
    }

    @Override
    public final int V0(ka9 ka9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (((hcc) obj).i3) {
                    return gl.q.y;
                }
                return super.V0(ka9Var);
            case 8:
                if (((q3c) obj).i3) {
                    return gl.q.y;
                }
                return super.V0(ka9Var);
            default:
                return super.V0(ka9Var);
        }
    }

    @Override
    public final void j1(boolean z) {
        int i;
        switch (this.I) {
            case 3:
                super.j1(z);
                e37 e37Var = ((f37) this.J).b;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                e37Var.setTranslationY(gl.M(6.0f) * i);
                return;
            default:
                super.j1(z);
                return;
        }
    }

    @Override
    public final int l0(int i, wh2 wh2Var, ka9 ka9Var) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = this.I;
        Object obj = this.J;
        boolean z4 = false;
        switch (b) {
            case 1:
                if (((ch4) obj).K.i()) {
                    i = 0;
                }
                return super.l0(i, wh2Var, ka9Var);
            case 4:
                q69 q69Var = (q69) obj;
                fu fuVar = q69Var.b;
                if (i < 0 && q69Var.C0 != 0.0f) {
                    float pullingLeftProgress = q69Var.getPullingLeftProgress();
                    q69Var.C0 += i;
                    float pullingLeftProgress2 = q69Var.getPullingLeftProgress();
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
                    float f2 = q69Var.C0;
                    if (f2 < 0.0f) {
                        i = (int) f2;
                        q69Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    st stVar = q69Var.T;
                    if (stVar != null) {
                        stVar.invalidate();
                    }
                    fuVar.invalidate();
                }
                int l0 = super.l0(i, wh2Var, ka9Var);
                if (i > 0 && l0 == 0 && fuVar.getScrollState() == 1 && q69Var.n()) {
                    ValueAnimator valueAnimator = q69Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        q69Var.z0.cancel();
                    }
                    int i2 = (q69Var.getPullingLeftProgress() > 1.0f ? 1 : (q69Var.getPullingLeftProgress() == 1.0f ? 0 : -1));
                    if (i2 > 0) {
                        f = 0.05f;
                    } else {
                        f = 0.6f;
                    }
                    q69Var.C0 = (i * f) + q69Var.C0;
                    float pullingLeftProgress3 = q69Var.getPullingLeftProgress();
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
                    st stVar2 = q69Var.T;
                    if (stVar2 != null) {
                        stVar2.invalidate();
                    }
                    fuVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, wh2Var, ka9Var);
        }
    }

    @Override
    public final int n0(int i, wh2 wh2Var, ka9 ka9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                kg2 kg2Var = (kg2) obj;
                if (!kg2Var.R && kg2Var.O == 0 && kg2Var.F.size() == 0) {
                    return 0;
                }
                return super.n0(i, wh2Var, ka9Var);
            case 5:
                ina inaVar = (ina) obj;
                if (i > 0 && inaVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((inaVar.getHeight() - inaVar.V) * 0.5f)));
                        float p = inaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - inaVar.V)));
                        }
                        if (min != 0) {
                            int n0 = super.n0(min, wh2Var, ka9Var);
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
                return super.n0(i, wh2Var, ka9Var);
            default:
                return super.n0(i, wh2Var, ka9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, ka9 ka9Var, int i) {
        switch (this.I) {
            case 1:
                vg4 vg4Var = new vg4(this, recyclerView.getContext());
                vg4Var.a = i;
                v0(vg4Var);
                return;
            case 9:
                glc glcVar = new glc(this, recyclerView.getContext());
                glcVar.a = i;
                v0(glcVar);
                return;
            default:
                super.u0(recyclerView, ka9Var, i);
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
    public final void y0(ka9 ka9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                return;
            default:
                super.y0(ka9Var, iArr);
                return;
        }
    }

    public xf2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    public xf2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    public xf2(hcc hccVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = hccVar;
    }
}
