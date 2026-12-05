package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class zma extends is0 {
    public final bqa H;

    public zma(bqa bqaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = bqaVar;
    }

    @Override
    public final boolean c(e97 e97Var) {
        char c;
        bqa bqaVar = this.H;
        SparseArray[] sparseArrayArr = bqaVar.c1;
        if (e97.B0(e97Var.k) == bqaVar.m1) {
            c = 0;
        } else {
            c = 1;
        }
        if (sparseArrayArr[c].indexOfKey(e97Var.f1()) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e(e97 e97Var) {
        char c;
        int i;
        int i2;
        bqa bqaVar = this.H;
        ArrayList arrayList = bqaVar.Q0;
        SparseArray[] sparseArrayArr = bqaVar.c1;
        if (e97Var != null) {
            if (e97.B0(e97Var.k) == bqaVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(e97Var.f1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(e97Var.f1(), e97Var);
                    if (!e97Var.s(null, false)) {
                        bqaVar.d1++;
                    }
                    if (!bqaVar.F1) {
                        pl.v1(bqaVar.y1.getParentActivity().getCurrentFocus());
                        s7 s7Var = bqaVar.o0;
                        int i3 = 8;
                        if (bqaVar.d1 == 0) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        s7Var.setVisibility(i);
                        s7 s7Var2 = bqaVar.x0;
                        if (s7Var2 != null) {
                            if (bqaVar.getClosestTab() != 8 && bqaVar.getClosestTab() != 13) {
                                i2 = 0;
                            } else {
                                i2 = 8;
                            }
                            s7Var2.setVisibility(i2);
                        }
                        s7 s7Var3 = bqaVar.y0;
                        if (s7Var3 != null) {
                            s7Var3.setVisibility(8);
                        }
                        s7 s7Var4 = bqaVar.z0;
                        if (s7Var4 != null) {
                            s7Var4.setVisibility(8);
                        }
                        s7 s7Var5 = bqaVar.w0;
                        if (s7Var5 != null) {
                            if (bqaVar.getClosestTab() != 8 && bqaVar.getClosestTab() != 13) {
                                i3 = 0;
                            }
                            s7Var5.setVisibility(i3);
                        }
                        bqaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            View view = (View) arrayList.get(i4);
                            pl.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        bqaVar.e1 = false;
                        bqaVar.p1(true);
                    } else {
                        bqaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean g(e97 e97Var) {
        char c;
        int i;
        int i2;
        bqa bqaVar = this.H;
        ArrayList arrayList = bqaVar.Q0;
        SparseArray[] sparseArrayArr = bqaVar.c1;
        if (e97Var != null) {
            if (e97.B0(e97Var.k) == bqaVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(e97Var.f1()) >= 0) {
                sparseArrayArr[c].remove(e97Var.f1());
                if (!e97Var.s(null, false)) {
                    bqaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    pl.v1(bqaVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    s7 s7Var = bqaVar.o0;
                    int i3 = 8;
                    if (bqaVar.d1 == 0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    s7Var.setVisibility(i);
                    s7 s7Var2 = bqaVar.x0;
                    if (s7Var2 != null) {
                        if (bqaVar.getClosestTab() != 8 && bqaVar.getClosestTab() != 13) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        s7Var2.setVisibility(i2);
                    }
                    s7 s7Var3 = bqaVar.y0;
                    if (s7Var3 != null) {
                        s7Var3.setVisibility(8);
                    }
                    s7 s7Var4 = bqaVar.z0;
                    if (s7Var4 != null) {
                        s7Var4.setVisibility(8);
                    }
                    s7 s7Var5 = bqaVar.w0;
                    if (s7Var5 != null) {
                        if (bqaVar.getClosestTab() != 8 && bqaVar.getClosestTab() != 13) {
                            i3 = 0;
                        }
                        s7Var5.setVisibility(i3);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        View view = (View) arrayList.get(i4);
                        pl.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    bqaVar.e1 = false;
                    pl.f3(new yma(this, (byte) 0), 20L);
                } else {
                    bqaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
