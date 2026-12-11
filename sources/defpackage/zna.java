package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class zna extends ts0 {
    public final era H;

    public zna(era eraVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = eraVar;
    }

    @Override
    public final boolean c(ca7 ca7Var) {
        char c;
        era eraVar = this.H;
        SparseArray[] sparseArrayArr = eraVar.c1;
        if (ca7.B0(ca7Var.k) == eraVar.m1) {
            c = 0;
        } else {
            c = 1;
        }
        if (sparseArrayArr[c].indexOfKey(ca7Var.f1()) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e(ca7 ca7Var) {
        char c;
        int i;
        int i2;
        era eraVar = this.H;
        ArrayList arrayList = eraVar.Q0;
        SparseArray[] sparseArrayArr = eraVar.c1;
        if (ca7Var != null) {
            if (ca7.B0(ca7Var.k) == eraVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(ca7Var.f1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(ca7Var.f1(), ca7Var);
                    if (!ca7Var.s(null, false)) {
                        eraVar.d1++;
                    }
                    if (!eraVar.F1) {
                        am.w1(eraVar.y1.getParentActivity().getCurrentFocus());
                        t7 t7Var = eraVar.o0;
                        int i3 = 8;
                        if (eraVar.d1 == 0) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        t7Var.setVisibility(i);
                        t7 t7Var2 = eraVar.x0;
                        if (t7Var2 != null) {
                            if (eraVar.getClosestTab() != 8 && eraVar.getClosestTab() != 13) {
                                i2 = 0;
                            } else {
                                i2 = 8;
                            }
                            t7Var2.setVisibility(i2);
                        }
                        t7 t7Var3 = eraVar.y0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = eraVar.z0;
                        if (t7Var4 != null) {
                            t7Var4.setVisibility(8);
                        }
                        t7 t7Var5 = eraVar.w0;
                        if (t7Var5 != null) {
                            if (eraVar.getClosestTab() != 8 && eraVar.getClosestTab() != 13) {
                                i3 = 0;
                            }
                            t7Var5.setVisibility(i3);
                        }
                        eraVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            View view = (View) arrayList.get(i4);
                            am.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        eraVar.e1 = false;
                        eraVar.p1(true);
                    } else {
                        eraVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean g(ca7 ca7Var) {
        char c;
        int i;
        int i2;
        era eraVar = this.H;
        ArrayList arrayList = eraVar.Q0;
        SparseArray[] sparseArrayArr = eraVar.c1;
        if (ca7Var != null) {
            if (ca7.B0(ca7Var.k) == eraVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(ca7Var.f1()) >= 0) {
                sparseArrayArr[c].remove(ca7Var.f1());
                if (!ca7Var.s(null, false)) {
                    eraVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    am.w1(eraVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    t7 t7Var = eraVar.o0;
                    int i3 = 8;
                    if (eraVar.d1 == 0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    t7Var.setVisibility(i);
                    t7 t7Var2 = eraVar.x0;
                    if (t7Var2 != null) {
                        if (eraVar.getClosestTab() != 8 && eraVar.getClosestTab() != 13) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        t7Var2.setVisibility(i2);
                    }
                    t7 t7Var3 = eraVar.y0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = eraVar.z0;
                    if (t7Var4 != null) {
                        t7Var4.setVisibility(8);
                    }
                    t7 t7Var5 = eraVar.w0;
                    if (t7Var5 != null) {
                        if (eraVar.getClosestTab() != 8 && eraVar.getClosestTab() != 13) {
                            i3 = 0;
                        }
                        t7Var5.setVisibility(i3);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        View view = (View) arrayList.get(i4);
                        am.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    eraVar.e1 = false;
                    am.g3(new jia(this, (byte) 4), 20L);
                } else {
                    eraVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
