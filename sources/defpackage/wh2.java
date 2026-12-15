package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;
public final class wh2 extends lb6 {
    public final byte I;
    public final Object J;

    public wh2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override
    public final void R(yj2 yj2Var, yg9 yg9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(yj2Var, yg9Var, v4Var);
                if (!((pl4) obj).isEnabled()) {
                    v4Var.p(false);
                    return;
                }
                return;
            case 9:
                super.R(yj2Var, yg9Var, v4Var);
                if (((usc) obj).W) {
                    v4Var.p(false);
                    return;
                }
                return;
            default:
                super.R(yj2Var, yg9Var, v4Var);
                return;
        }
    }

    @Override
    public final int V0(yg9 yg9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (((pjc) obj).j3) {
                    return bm.q.y;
                }
                return super.V0(yg9Var);
            case 8:
                if (((yac) obj).j3) {
                    return bm.q.y;
                }
                return super.V0(yg9Var);
            default:
                return super.V0(yg9Var);
        }
    }

    @Override
    public final void j1(boolean z) {
        int i;
        switch (this.I) {
            case 3:
                super.j1(z);
                c87 c87Var = ((d87) this.J).b;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                c87Var.setTranslationY(bm.M(6.0f) * i);
                return;
            default:
                super.j1(z);
                return;
        }
    }

    @Override
    public final int l0(int i, yj2 yj2Var, yg9 yg9Var) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = this.I;
        Object obj = this.J;
        boolean z4 = false;
        switch (b) {
            case 1:
                if (((dk4) obj).K.k()) {
                    i = 0;
                }
                return super.l0(i, yj2Var, yg9Var);
            case 4:
                gd9 gd9Var = (gd9) obj;
                tc9 tc9Var = gd9Var.b;
                if (i < 0 && gd9Var.C0 != 0.0f) {
                    float pullingLeftProgress = gd9Var.getPullingLeftProgress();
                    gd9Var.C0 += i;
                    float pullingLeftProgress2 = gd9Var.getPullingLeftProgress();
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
                            tc9Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f2 = gd9Var.C0;
                    if (f2 < 0.0f) {
                        i = (int) f2;
                        gd9Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    j7a j7aVar = gd9Var.T;
                    if (j7aVar != null) {
                        j7aVar.invalidate();
                    }
                    tc9Var.invalidate();
                }
                int l0 = super.l0(i, yj2Var, yg9Var);
                if (i > 0 && l0 == 0 && tc9Var.getScrollState() == 1 && gd9Var.n()) {
                    ValueAnimator valueAnimator = gd9Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        gd9Var.z0.cancel();
                    }
                    int i2 = (gd9Var.getPullingLeftProgress() > 1.0f ? 1 : (gd9Var.getPullingLeftProgress() == 1.0f ? 0 : -1));
                    if (i2 > 0) {
                        f = 0.05f;
                    } else {
                        f = 0.6f;
                    }
                    gd9Var.C0 = (i * f) + gd9Var.C0;
                    float pullingLeftProgress3 = gd9Var.getPullingLeftProgress();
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
                            tc9Var.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    j7a j7aVar2 = gd9Var.T;
                    if (j7aVar2 != null) {
                        j7aVar2.invalidate();
                    }
                    tc9Var.invalidate();
                }
                return l0;
            default:
                return super.l0(i, yj2Var, yg9Var);
        }
    }

    @Override
    public final int n0(int i, yj2 yj2Var, yg9 yg9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                ji2 ji2Var = (ji2) obj;
                if (!ji2Var.R && ji2Var.O == 0 && ji2Var.F.size() == 0) {
                    return 0;
                }
                return super.n0(i, yj2Var, yg9Var);
            case 5:
                eua euaVar = (eua) obj;
                if (i > 0 && euaVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((euaVar.getHeight() - euaVar.V) * 0.5f)));
                        float p = euaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - euaVar.V)));
                        }
                        if (min != 0) {
                            int n0 = super.n0(min, yj2Var, yg9Var);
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
                return super.n0(i, yj2Var, yg9Var);
            default:
                return super.n0(i, yj2Var, yg9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, yg9 yg9Var, int i) {
        switch (this.I) {
            case 1:
                wj4 wj4Var = new wj4(this, recyclerView.getContext());
                wj4Var.a = i;
                v0(wj4Var);
                return;
            case 9:
                psc pscVar = new psc(this, recyclerView.getContext());
                pscVar.a = i;
                v0(pscVar);
                return;
            default:
                super.u0(recyclerView, yg9Var, i);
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
    public final void y0(yg9 yg9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                return;
            default:
                super.y0(yg9Var, iArr);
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

    public wh2(pjc pjcVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = pjcVar;
    }
}
