package defpackage;

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class zu1 extends qub {
    public kw1 w0;

    @Override
    public final void H(int i, int i2, pa7 pa7Var) {
        a aVar;
        a aVar2;
        ka7 T6;
        kw1 kw1Var = this.w0;
        if (kw1Var != null) {
            int min = Math.min(i2, kw1Var.getMessagesController().n4.Y1.f() + i);
            if (pa7Var.d1() != 0 && (T6 = this.w0.T6(pa7Var.d1())) != null && !T6.i) {
                pa7Var = T6.h;
            }
            if (pa7Var != null) {
                zv1 b = zv1.b(i, min, pa7Var);
                if (b.i != null) {
                    ys1 ys1Var = this.w0.a0;
                    boolean z = false;
                    if (ys1Var != null && ys1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.C()) {
                                this.w0.L5(false);
                            }
                        }
                        this.w0.fc(pa7Var, b);
                        ys1 ys1Var2 = this.w0.a0;
                        if (ys1Var2 != null) {
                            ys1Var2.n1();
                            return;
                        }
                        return;
                    }
                    kw1 kw1Var2 = this.w0;
                    kw1Var2.D5 = b;
                    kw1Var2.F5 = pa7Var;
                    if (kw1Var2.h != null) {
                        z = true;
                    }
                    kw1Var2.x5 = new ta7(z, kw1Var2.Z7(), we2.p0(this.w0.e));
                    kw1 kw1Var3 = this.w0;
                    kw1Var3.x5.f(kw1Var3.F5, kw1Var3.T6(pa7Var.d1()), this.w0.a(), this.w0.D5);
                    Bundle j = bh4.j(3, "onlySelect", "dialogsType", true);
                    j.putBoolean("quote", true);
                    j.putInt("messagesCount", 1);
                    j.putBoolean("canSelectTopics", true);
                    bm3 bm3Var = new bm3(j);
                    kw1 kw1Var4 = this.w0;
                    bm3Var.E2 = kw1Var4;
                    kw1Var4.presentFragment(bm3Var);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        kw1 kw1Var;
        kw1 kw1Var2 = this.w0;
        if ((kw1Var2 == null || kw1Var2.a() != 489000) && (kw1Var = this.w0) != null) {
            if (gi3.B(kw1Var.a()) || !this.w0.Z7()) {
                wub wubVar = this.W;
                if (wubVar != null && ((vd2) wubVar).getMessageObject() != null && ((vd2) this.W).getMessageObject().k != null && ((vd2) this.W).getMessageObject().k.noforwards) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void c0(kw1 kw1Var) {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.p0;
            if (i < sparseArray.size()) {
                ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
                i++;
            } else {
                sparseArray.clear();
                e(false);
                this.C = null;
                this.w0 = kw1Var;
                return;
            }
        }
    }

    @Override
    public final boolean d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zu1.d():boolean");
    }

    @Override
    public final int n() {
        kw1 kw1Var = this.w0;
        if (kw1Var == null) {
            return 0;
        }
        return kw1Var.ab;
    }

    @Override
    public final int o() {
        kw1 kw1Var = this.w0;
        if (kw1Var == null) {
            return 0;
        }
        return (int) kw1Var.R9;
    }

    @Override
    public final iwb p() {
        kw1 kw1Var = this.w0;
        if (kw1Var != null) {
            return kw1Var.Da;
        }
        return null;
    }

    @Override
    public final int s(int i) {
        return nwb.w0(i, this.w0.Da);
    }
}
