package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;
public final class wh2 extends cc6 {
    public final byte I;
    public final Object J;

    public wh2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override
    public final void R(yj2 yj2Var, zi9 zi9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(yj2Var, zi9Var, v4Var);
                if (!((ol4) obj).isEnabled()) {
                    v4Var.p(false);
                    return;
                }
                return;
            case 9:
                super.R(yj2Var, zi9Var, v4Var);
                if (((nwc) obj).W) {
                    v4Var.p(false);
                    return;
                }
                return;
            default:
                super.R(yj2Var, zi9Var, v4Var);
                return;
        }
    }

    @Override
    public final int V0(zi9 zi9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (((pmc) obj).i3) {
                    return bm.q.y;
                }
                return super.V0(zi9Var);
            case 8:
                if (((ydc) obj).i3) {
                    return bm.q.y;
                }
                return super.V0(zi9Var);
            default:
                return super.V0(zi9Var);
        }
    }

    @Override
    public final void j1(boolean z) {
        int i;
        switch (this.I) {
            case 3:
                super.j1(z);
                k97 k97Var = ((l97) this.J).b;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                k97Var.setTranslationY(bm.M(6.0f) * i);
                return;
            default:
                super.j1(z);
                return;
        }
    }

    @Override
    public final int l0(int i, yj2 yj2Var, zi9 zi9Var) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = this.I;
        Object obj = this.J;
        boolean z4 = false;
        switch (b) {
            case 1:
                if (((ck4) obj).K.y()) {
                    i = 0;
                }
                return super.l0(i, yj2Var, zi9Var);
            case 4:
                hf9 hf9Var = (hf9) obj;
                cv cvVar = hf9Var.b;
                if (i < 0 && hf9Var.C0 != 0.0f) {
                    float pullingLeftProgress = hf9Var.getPullingLeftProgress();
                    hf9Var.C0 += i;
                    float pullingLeftProgress2 = hf9Var.getPullingLeftProgress();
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
                            cvVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f2 = hf9Var.C0;
                    if (f2 < 0.0f) {
                        i = (int) f2;
                        hf9Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    k9a k9aVar = hf9Var.T;
                    if (k9aVar != null) {
                        k9aVar.invalidate();
                    }
                    cvVar.invalidate();
                }
                int l0 = super.l0(i, yj2Var, zi9Var);
                if (i > 0 && l0 == 0 && cvVar.getScrollState() == 1 && hf9Var.n()) {
                    ValueAnimator valueAnimator = hf9Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        hf9Var.z0.cancel();
                    }
                    int i2 = (hf9Var.getPullingLeftProgress() > 1.0f ? 1 : (hf9Var.getPullingLeftProgress() == 1.0f ? 0 : -1));
                    if (i2 > 0) {
                        f = 0.05f;
                    } else {
                        f = 0.6f;
                    }
                    hf9Var.C0 = (i * f) + hf9Var.C0;
                    float pullingLeftProgress3 = hf9Var.getPullingLeftProgress();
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
                            cvVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    k9a k9aVar2 = hf9Var.T;
                    if (k9aVar2 != null) {
                        k9aVar2.invalidate();
                    }
                    cvVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, yj2Var, zi9Var);
        }
    }

    @Override
    public final int n0(int i, yj2 yj2Var, zi9 zi9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                ji2 ji2Var = (ji2) obj;
                if (!ji2Var.R && ji2Var.O == 0 && ji2Var.F.size() == 0) {
                    return 0;
                }
                return super.n0(i, yj2Var, zi9Var);
            case 5:
                bwa bwaVar = (bwa) obj;
                if (i > 0 && bwaVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((bwaVar.getHeight() - bwaVar.V) * 0.5f)));
                        float p = bwaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - bwaVar.V)));
                        }
                        if (min != 0) {
                            int n0 = super.n0(min, yj2Var, zi9Var);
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
                return super.n0(i, yj2Var, zi9Var);
            default:
                return super.n0(i, yj2Var, zi9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, zi9 zi9Var, int i) {
        switch (this.I) {
            case 1:
                vj4 vj4Var = new vj4(this, recyclerView.getContext());
                vj4Var.a = i;
                v0(vj4Var);
                return;
            case 9:
                iwc iwcVar = new iwc(this, recyclerView.getContext());
                iwcVar.a = i;
                v0(iwcVar);
                return;
            default:
                super.u0(recyclerView, zi9Var, i);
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
    public final void y0(zi9 zi9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                return;
            default:
                super.y0(zi9Var, iArr);
                return;
        }
    }

    public wh2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    public wh2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    public wh2(pmc pmcVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = pmcVar;
    }
}
