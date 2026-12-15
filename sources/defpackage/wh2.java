package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;
public final class wh2 extends ob6 {
    public final byte I;
    public final Object J;

    public wh2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override
    public final void R(yj2 yj2Var, ch9 ch9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(yj2Var, ch9Var, v4Var);
                if (!((sl4) obj).isEnabled()) {
                    v4Var.p(false);
                    return;
                }
                return;
            case 9:
                super.R(yj2Var, ch9Var, v4Var);
                if (((etc) obj).W) {
                    v4Var.p(false);
                    return;
                }
                return;
            default:
                super.R(yj2Var, ch9Var, v4Var);
                return;
        }
    }

    @Override
    public final int V0(ch9 ch9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (((yjc) obj).j3) {
                    return bm.q.y;
                }
                return super.V0(ch9Var);
            case 8:
                if (((hbc) obj).j3) {
                    return bm.q.y;
                }
                return super.V0(ch9Var);
            default:
                return super.V0(ch9Var);
        }
    }

    @Override
    public final void j1(boolean z) {
        int i;
        switch (this.I) {
            case 3:
                super.j1(z);
                g87 g87Var = ((h87) this.J).b;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                g87Var.setTranslationY(bm.M(6.0f) * i);
                return;
            default:
                super.j1(z);
                return;
        }
    }

    @Override
    public final int l0(int i, yj2 yj2Var, ch9 ch9Var) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = this.I;
        Object obj = this.J;
        boolean z4 = false;
        switch (b) {
            case 1:
                if (((gk4) obj).K.k()) {
                    i = 0;
                }
                return super.l0(i, yj2Var, ch9Var);
            case 4:
                kd9 kd9Var = (kd9) obj;
                xc9 xc9Var = kd9Var.b;
                if (i < 0 && kd9Var.C0 != 0.0f) {
                    float pullingLeftProgress = kd9Var.getPullingLeftProgress();
                    kd9Var.C0 += i;
                    float pullingLeftProgress2 = kd9Var.getPullingLeftProgress();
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
                            xc9Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f2 = kd9Var.C0;
                    if (f2 < 0.0f) {
                        i = (int) f2;
                        kd9Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    n7a n7aVar = kd9Var.T;
                    if (n7aVar != null) {
                        n7aVar.invalidate();
                    }
                    xc9Var.invalidate();
                }
                int l0 = super.l0(i, yj2Var, ch9Var);
                if (i > 0 && l0 == 0 && xc9Var.getScrollState() == 1 && kd9Var.n()) {
                    ValueAnimator valueAnimator = kd9Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        kd9Var.z0.cancel();
                    }
                    int i2 = (kd9Var.getPullingLeftProgress() > 1.0f ? 1 : (kd9Var.getPullingLeftProgress() == 1.0f ? 0 : -1));
                    if (i2 > 0) {
                        f = 0.05f;
                    } else {
                        f = 0.6f;
                    }
                    kd9Var.C0 = (i * f) + kd9Var.C0;
                    float pullingLeftProgress3 = kd9Var.getPullingLeftProgress();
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
                            xc9Var.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    n7a n7aVar2 = kd9Var.T;
                    if (n7aVar2 != null) {
                        n7aVar2.invalidate();
                    }
                    xc9Var.invalidate();
                }
                return l0;
            default:
                return super.l0(i, yj2Var, ch9Var);
        }
    }

    @Override
    public final int n0(int i, yj2 yj2Var, ch9 ch9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                ji2 ji2Var = (ji2) obj;
                if (!ji2Var.R && ji2Var.O == 0 && ji2Var.F.size() == 0) {
                    return 0;
                }
                return super.n0(i, yj2Var, ch9Var);
            case 5:
                iua iuaVar = (iua) obj;
                if (i > 0 && iuaVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((iuaVar.getHeight() - iuaVar.V) * 0.5f)));
                        float p = iuaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - iuaVar.V)));
                        }
                        if (min != 0) {
                            int n0 = super.n0(min, yj2Var, ch9Var);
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
                return super.n0(i, yj2Var, ch9Var);
            default:
                return super.n0(i, yj2Var, ch9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, ch9 ch9Var, int i) {
        switch (this.I) {
            case 1:
                zj4 zj4Var = new zj4(this, recyclerView.getContext());
                zj4Var.a = i;
                v0(zj4Var);
                return;
            case 9:
                zsc zscVar = new zsc(this, recyclerView.getContext());
                zscVar.a = i;
                v0(zscVar);
                return;
            default:
                super.u0(recyclerView, ch9Var, i);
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
    public final void y0(ch9 ch9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                return;
            default:
                super.y0(ch9Var, iArr);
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

    public wh2(yjc yjcVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = yjcVar;
    }
}
