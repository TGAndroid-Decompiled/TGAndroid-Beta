package defpackage;

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class wu1 extends mub {
    public hw1 w0;

    @Override
    public final void H(int i, int i2, ca7 ca7Var) {
        a aVar;
        a aVar2;
        x97 U6;
        hw1 hw1Var = this.w0;
        if (hw1Var != null) {
            int min = Math.min(i2, hw1Var.getMessagesController().n4.X1.f() + i);
            if (ca7Var.d1() != 0 && (U6 = this.w0.U6(ca7Var.d1())) != null && !U6.i) {
                ca7Var = U6.h;
            }
            if (ca7Var != null) {
                wv1 b = wv1.b(i, min, ca7Var);
                if (b.i != null) {
                    ws1 ws1Var = this.w0.a0;
                    boolean z = false;
                    if (ws1Var != null && ws1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.C()) {
                                this.w0.M5(false);
                            }
                        }
                        this.w0.gc(ca7Var, b);
                        ws1 ws1Var2 = this.w0.a0;
                        if (ws1Var2 != null) {
                            ws1Var2.n1();
                            return;
                        }
                        return;
                    }
                    hw1 hw1Var2 = this.w0;
                    hw1Var2.D5 = b;
                    hw1Var2.F5 = ca7Var;
                    if (hw1Var2.h != null) {
                        z = true;
                    }
                    hw1Var2.x5 = new ga7(z, hw1Var2.a8(), ve2.p0(this.w0.e));
                    hw1 hw1Var3 = this.w0;
                    hw1Var3.x5.f(hw1Var3.F5, hw1Var3.U6(ca7Var.d1()), this.w0.a(), this.w0.D5);
                    Bundle j = ah4.j(3, "onlySelect", "dialogsType", true);
                    j.putBoolean("quote", true);
                    j.putInt("messagesCount", 1);
                    j.putBoolean("canSelectTopics", true);
                    am3 am3Var = new am3(j);
                    hw1 hw1Var4 = this.w0;
                    am3Var.E2 = hw1Var4;
                    hw1Var4.presentFragment(am3Var);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        hw1 hw1Var;
        hw1 hw1Var2 = this.w0;
        if ((hw1Var2 == null || hw1Var2.a() != 489000) && (hw1Var = this.w0) != null) {
            if (fi3.B(hw1Var.a()) || !this.w0.a8()) {
                sub subVar = this.W;
                if (subVar != null && ((td2) subVar).getMessageObject() != null && ((td2) this.W).getMessageObject().k != null && ((td2) this.W).getMessageObject().k.noforwards) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void c0(hw1 hw1Var) {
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
                this.w0 = hw1Var;
                return;
            }
        }
    }

    @Override
    public final boolean d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.d():boolean");
    }

    @Override
    public final int n() {
        hw1 hw1Var = this.w0;
        if (hw1Var == null) {
            return 0;
        }
        return hw1Var.eb;
    }

    @Override
    public final int o() {
        hw1 hw1Var = this.w0;
        if (hw1Var == null) {
            return 0;
        }
        return (int) hw1Var.R9;
    }

    @Override
    public final ewb p() {
        hw1 hw1Var = this.w0;
        if (hw1Var != null) {
            return hw1Var.Ha;
        }
        return null;
    }

    @Override
    public final int s(int i) {
        return jwb.w0(i, this.w0.Ha);
    }
}
