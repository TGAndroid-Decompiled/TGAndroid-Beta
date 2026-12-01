package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class xka extends vr0 {
    public final coa H;

    public xka(coa coaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = coaVar;
    }

    @Override
    public final boolean c(z77 z77Var) {
        char c;
        coa coaVar = this.H;
        SparseArray[] sparseArrayArr = coaVar.c1;
        if (z77.B0(z77Var.k) == coaVar.m1) {
            c = 0;
        } else {
            c = 1;
        }
        if (sparseArrayArr[c].indexOfKey(z77Var.e1()) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e(z77 z77Var) {
        char c;
        int i;
        int i2;
        coa coaVar = this.H;
        ArrayList arrayList = coaVar.Q0;
        SparseArray[] sparseArrayArr = coaVar.c1;
        if (z77Var != null) {
            if (z77.B0(z77Var.k) == coaVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(z77Var.e1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(z77Var.e1(), z77Var);
                    if (!z77Var.s(null, false)) {
                        coaVar.d1++;
                    }
                    if (!coaVar.F1) {
                        gl.u1(coaVar.y1.getParentActivity().getCurrentFocus());
                        r7 r7Var = coaVar.o0;
                        int i3 = 8;
                        if (coaVar.d1 == 0) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        r7Var.setVisibility(i);
                        r7 r7Var2 = coaVar.x0;
                        if (r7Var2 != null) {
                            if (coaVar.getClosestTab() != 8 && coaVar.getClosestTab() != 13) {
                                i2 = 0;
                            } else {
                                i2 = 8;
                            }
                            r7Var2.setVisibility(i2);
                        }
                        r7 r7Var3 = coaVar.y0;
                        if (r7Var3 != null) {
                            r7Var3.setVisibility(8);
                        }
                        r7 r7Var4 = coaVar.z0;
                        if (r7Var4 != null) {
                            r7Var4.setVisibility(8);
                        }
                        r7 r7Var5 = coaVar.w0;
                        if (r7Var5 != null) {
                            if (coaVar.getClosestTab() != 8 && coaVar.getClosestTab() != 13) {
                                i3 = 0;
                            }
                            r7Var5.setVisibility(i3);
                        }
                        coaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            View view = (View) arrayList.get(i4);
                            gl.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        coaVar.e1 = false;
                        coaVar.l1(true);
                    } else {
                        coaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean g(z77 z77Var) {
        char c;
        int i;
        int i2;
        coa coaVar = this.H;
        ArrayList arrayList = coaVar.Q0;
        SparseArray[] sparseArrayArr = coaVar.c1;
        if (z77Var != null) {
            if (z77.B0(z77Var.k) == coaVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(z77Var.e1()) >= 0) {
                sparseArrayArr[c].remove(z77Var.e1());
                if (!z77Var.s(null, false)) {
                    coaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    gl.u1(coaVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    r7 r7Var = coaVar.o0;
                    int i3 = 8;
                    if (coaVar.d1 == 0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    r7Var.setVisibility(i);
                    r7 r7Var2 = coaVar.x0;
                    if (r7Var2 != null) {
                        if (coaVar.getClosestTab() != 8 && coaVar.getClosestTab() != 13) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        r7Var2.setVisibility(i2);
                    }
                    r7 r7Var3 = coaVar.y0;
                    if (r7Var3 != null) {
                        r7Var3.setVisibility(8);
                    }
                    r7 r7Var4 = coaVar.z0;
                    if (r7Var4 != null) {
                        r7Var4.setVisibility(8);
                    }
                    r7 r7Var5 = coaVar.w0;
                    if (r7Var5 != null) {
                        if (coaVar.getClosestTab() != 8 && coaVar.getClosestTab() != 13) {
                            i3 = 0;
                        }
                        r7Var5.setVisibility(i3);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        View view = (View) arrayList.get(i4);
                        gl.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    coaVar.e1 = false;
                    gl.e3(new j0a(this, (byte) 26), 20L);
                } else {
                    coaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                }
                j();
                return true;
            }
        }
        return false;
    }

    @Override
    public final int getStartedTrackingX() {
        return this.H.C1;
    }
}
