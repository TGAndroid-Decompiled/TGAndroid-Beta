package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;
public final class zi2 extends ug6 {
    public final byte I;
    public final Object J;

    public zi2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override
    public final void R(bl2 bl2Var, zn9 zn9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(bl2Var, zn9Var, v4Var);
                if (!((jp4) obj).isEnabled()) {
                    v4Var.p(false);
                    return;
                }
                return;
            case 9:
                super.R(bl2Var, zn9Var, v4Var);
                if (((o3d) obj).c0) {
                    v4Var.p(false);
                    return;
                }
                return;
            default:
                super.R(bl2Var, zn9Var, v4Var);
                return;
        }
    }

    @Override
    public final int V0(zn9 zn9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (((qsc) obj).m3) {
                    return cm.q.y;
                }
                return super.V0(zn9Var);
            case 8:
                if (((sjc) obj).m3) {
                    return cm.q.y;
                }
                return super.V0(zn9Var);
            default:
                return super.V0(zn9Var);
        }
    }

    @Override
    public final void j1(boolean z) {
        int i;
        switch (this.I) {
            case 3:
                super.j1(z);
                yd7 yd7Var = ((zd7) this.J).b;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                yd7Var.setTranslationY(cm.M(6.0f) * i);
                return;
            default:
                super.j1(z);
                return;
        }
    }

    @Override
    public final int l0(int i, bl2 bl2Var, zn9 zn9Var) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = this.I;
        Object obj = this.J;
        boolean z4 = false;
        switch (b) {
            case 1:
                if (((wn4) obj).N.h()) {
                    i = 0;
                }
                return super.l0(i, bl2Var, zn9Var);
            case 4:
                hk9 hk9Var = (hk9) obj;
                ev evVar = hk9Var.b;
                if (i < 0 && hk9Var.F0 != 0.0f) {
                    float pullingLeftProgress = hk9Var.getPullingLeftProgress();
                    hk9Var.F0 += i;
                    float pullingLeftProgress2 = hk9Var.getPullingLeftProgress();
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
                            evVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f2 = hk9Var.F0;
                    if (f2 < 0.0f) {
                        i = (int) f2;
                        hk9Var.F0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    gfa gfaVar = hk9Var.W;
                    if (gfaVar != null) {
                        gfaVar.invalidate();
                    }
                    evVar.invalidate();
                }
                int l0 = super.l0(i, bl2Var, zn9Var);
                if (i > 0 && l0 == 0 && evVar.getScrollState() == 1 && hk9Var.n()) {
                    ValueAnimator valueAnimator = hk9Var.C0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        hk9Var.C0.cancel();
                    }
                    int i2 = (hk9Var.getPullingLeftProgress() > 1.0f ? 1 : (hk9Var.getPullingLeftProgress() == 1.0f ? 0 : -1));
                    if (i2 > 0) {
                        f = 0.05f;
                    } else {
                        f = 0.6f;
                    }
                    hk9Var.F0 = (i * f) + hk9Var.F0;
                    float pullingLeftProgress3 = hk9Var.getPullingLeftProgress();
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
                            evVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    gfa gfaVar2 = hk9Var.W;
                    if (gfaVar2 != null) {
                        gfaVar2.invalidate();
                    }
                    evVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, bl2Var, zn9Var);
        }
    }

    @Override
    public final int n0(int i, bl2 bl2Var, zn9 zn9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                mj2 mj2Var = (mj2) obj;
                if (!mj2Var.U && mj2Var.R == 0 && mj2Var.I.size() == 0) {
                    return 0;
                }
                return super.n0(i, bl2Var, zn9Var);
            case 5:
                e2b e2bVar = (e2b) obj;
                if (i > 0 && e2bVar.R != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((e2bVar.getHeight() - e2bVar.b0) * 0.5f)));
                        float p = e2bVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - e2bVar.b0)));
                        }
                        if (min != 0) {
                            int n0 = super.n0(min, bl2Var, zn9Var);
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
                return super.n0(i, bl2Var, zn9Var);
            default:
                return super.n0(i, bl2Var, zn9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, zn9 zn9Var, int i) {
        switch (this.I) {
            case 1:
                pn4 pn4Var = new pn4(this, recyclerView.getContext());
                pn4Var.a = i;
                v0(pn4Var);
                return;
            case 9:
                j3d j3dVar = new j3d(this, recyclerView.getContext());
                j3dVar.a = i;
                v0(j3dVar);
                return;
            default:
                super.u0(recyclerView, zn9Var, i);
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
    public final void y0(zn9 zn9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                return;
            default:
                super.y0(zn9Var, iArr);
                return;
        }
    }

    public zi2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    public zi2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    public zi2(qsc qscVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = qscVar;
    }
}
