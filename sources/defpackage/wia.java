package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class wia extends ks0 {
    public final zla H;

    public wia(zla zlaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = zlaVar;
    }

    @Override
    public final boolean c(s67 s67Var) {
        char c;
        zla zlaVar = this.H;
        SparseArray[] sparseArrayArr = zlaVar.c1;
        if (s67.B0(s67Var.k) == zlaVar.m1) {
            c = 0;
        } else {
            c = 1;
        }
        if (sparseArrayArr[c].indexOfKey(s67Var.e1()) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e(s67 s67Var) {
        char c;
        int i;
        int i2;
        zla zlaVar = this.H;
        ArrayList arrayList = zlaVar.Q0;
        SparseArray[] sparseArrayArr = zlaVar.c1;
        if (s67Var != null) {
            if (s67.B0(s67Var.k) == zlaVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(s67Var.e1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(s67Var.e1(), s67Var);
                    if (!s67Var.s(null, false)) {
                        zlaVar.d1++;
                    }
                    if (!zlaVar.F1) {
                        hm.t1(zlaVar.y1.getParentActivity().getCurrentFocus());
                        r7 r7Var = zlaVar.o0;
                        int i3 = 8;
                        if (zlaVar.d1 == 0) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        r7Var.setVisibility(i);
                        r7 r7Var2 = zlaVar.x0;
                        if (r7Var2 != null) {
                            if (zlaVar.getClosestTab() != 8 && zlaVar.getClosestTab() != 13) {
                                i2 = 0;
                            } else {
                                i2 = 8;
                            }
                            r7Var2.setVisibility(i2);
                        }
                        r7 r7Var3 = zlaVar.y0;
                        if (r7Var3 != null) {
                            r7Var3.setVisibility(8);
                        }
                        r7 r7Var4 = zlaVar.z0;
                        if (r7Var4 != null) {
                            r7Var4.setVisibility(8);
                        }
                        r7 r7Var5 = zlaVar.w0;
                        if (r7Var5 != null) {
                            if (zlaVar.getClosestTab() != 8 && zlaVar.getClosestTab() != 13) {
                                i3 = 0;
                            }
                            r7Var5.setVisibility(i3);
                        }
                        zlaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            View view = (View) arrayList.get(i4);
                            hm.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        zlaVar.e1 = false;
                        zlaVar.l1(true);
                    } else {
                        zlaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean g(s67 s67Var) {
        char c;
        int i;
        int i2;
        zla zlaVar = this.H;
        ArrayList arrayList = zlaVar.Q0;
        SparseArray[] sparseArrayArr = zlaVar.c1;
        if (s67Var != null) {
            if (s67.B0(s67Var.k) == zlaVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(s67Var.e1()) >= 0) {
                sparseArrayArr[c].remove(s67Var.e1());
                if (!s67Var.s(null, false)) {
                    zlaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    hm.t1(zlaVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    r7 r7Var = zlaVar.o0;
                    int i3 = 8;
                    if (zlaVar.d1 == 0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    r7Var.setVisibility(i);
                    r7 r7Var2 = zlaVar.x0;
                    if (r7Var2 != null) {
                        if (zlaVar.getClosestTab() != 8 && zlaVar.getClosestTab() != 13) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        r7Var2.setVisibility(i2);
                    }
                    r7 r7Var3 = zlaVar.y0;
                    if (r7Var3 != null) {
                        r7Var3.setVisibility(8);
                    }
                    r7 r7Var4 = zlaVar.z0;
                    if (r7Var4 != null) {
                        r7Var4.setVisibility(8);
                    }
                    r7 r7Var5 = zlaVar.w0;
                    if (r7Var5 != null) {
                        if (zlaVar.getClosestTab() != 8 && zlaVar.getClosestTab() != 13) {
                            i3 = 0;
                        }
                        r7Var5.setVisibility(i3);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        View view = (View) arrayList.get(i4);
                        hm.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    zlaVar.e1 = false;
                    hm.d3(new xy9(this, (byte) 23), 20L);
                } else {
                    zlaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
