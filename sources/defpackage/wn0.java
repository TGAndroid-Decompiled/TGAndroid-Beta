package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class wn0 extends p7 {
    public final byte a;
    public Object b;
    public final Object c;

    public wn0(xn0 xn0Var) {
        this.a = (byte) 0;
        this.c = xn0Var;
        this.b = new mz(this, (byte) 18);
    }

    public static boolean n(String str, String str2) {
        if (str != null && str2 != null) {
            String lowerCase = str.toLowerCase();
            String lowerCase2 = str2.toLowerCase();
            if (!lowerCase.startsWith(lowerCase2) && !dd8.t(" ", lowerCase2, lowerCase) && !dd8.t(".", lowerCase2, lowerCase)) {
                String N3 = pm.N3(lowerCase);
                String N32 = pm.N3(lowerCase2);
                if (N3.startsWith(N32) || N3.contains(" ".concat(N32)) || N3.contains(".".concat(N32))) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean b() {
        switch (this.a) {
            case 3:
                ((pe8) this.c).finishFragment();
                return false;
            default:
                return super.b();
        }
    }

    @Override
    public final void h() {
        int i;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                xn0 xn0Var = (xn0) obj;
                xn0Var.w = null;
                pm.r((mz) this.b);
                gb gbVar = xn0Var.f;
                if (gbVar != null) {
                    gbVar.c();
                    xn0Var.f = null;
                }
                za zaVar = xn0Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    xn0Var.a.i3.g1(0, 0);
                    return;
                }
                return;
            case 1:
                nw4 nw4Var = (nw4) obj;
                pv pvVar = nw4Var.d;
                s52 s52Var = nw4Var.J;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                s52Var.setVisibility(0);
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(s52Var, property, 1.0f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(s52Var, property2, 1.0f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(s52Var, property3, 1.0f));
                EditTextBoldCursor searchField = nw4Var.K.getSearchField();
                if (searchField != null) {
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property2, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property3, 0.0f));
                }
                pvVar.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(pvVar, property3, 1.0f));
                pvVar.setFastScrollVisible(true);
                arrayList.add(ObjectAnimator.ofFloat(nw4Var.h, property3, 0.0f));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new dw4(this, (byte) 1));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(t43.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new w5(this, searchField, (byte) 26));
                ((AnimatorSet) this.b).start();
                return;
            case 2:
                zj5 zj5Var = (zj5) obj;
                zj5Var.r = null;
                zj5Var.n = false;
                pm.r((u65) this.b);
                za zaVar2 = zj5Var.a;
                if (zaVar2 != null) {
                    zaVar2.j3.O(true);
                    zj5Var.a.i3.g1(0, 0);
                }
                ysa ysaVar = zj5Var.w.d;
                if (TextUtils.isEmpty(zj5Var.r)) {
                    i = 2131742227;
                } else {
                    i = 2131742226;
                }
                ysaVar.setText(rf6.M0(i, null));
                return;
            default:
                return;
        }
    }

    @Override
    public final void i() {
        switch (this.a) {
            case 0:
                return;
            case 1:
                nw4 nw4Var = (nw4) this.c;
                pv pvVar = nw4Var.d;
                FrameLayout frameLayout = nw4Var.h;
                s52 s52Var = nw4Var.J;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(s52Var, property, 0.8f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(s52Var, property2, 0.8f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(s52Var, property3, 0.0f));
                EditTextBoldCursor searchField = nw4Var.K.getSearchField();
                if (searchField != null) {
                    searchField.setVisibility(0);
                    searchField.setHandlesColor(-1);
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property3, 1.0f));
                }
                frameLayout.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(pvVar, property3, 0.0f));
                pvVar.setFastScrollVisible(false);
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, property3, 1.0f));
                nw4Var.s.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new dw4(this, (byte) 0));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(t43.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new qg4(this, (byte) 4));
                ((AnimatorSet) this.b).start();
                return;
            case 2:
            default:
                return;
        }
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        switch (this.a) {
            case 3:
                ((pe8) this.c).n0(editTextBoldCursor);
                return;
            default:
                return;
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                xn0 xn0Var = (xn0) obj;
                boolean z = !TextUtils.isEmpty(xn0Var.w);
                String obj2 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(xn0Var.w, obj2)) {
                    xn0Var.w = obj2;
                    gb gbVar = xn0Var.f;
                    if (gbVar != null) {
                        gbVar.c();
                    }
                    gb gbVar2 = new gb(obj2, xn0.l0(xn0Var), new mz(xn0Var, (byte) 17));
                    xn0Var.f = gbVar2;
                    gbVar2.a();
                    mz mzVar = (mz) this.b;
                    pm.r(mzVar);
                    pm.i3(mzVar, 500L);
                }
                za zaVar = xn0Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    if (z != (!TextUtils.isEmpty(obj2))) {
                        xn0Var.a.i3.g1(0, 0);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                String obj3 = editTextBoldCursor.getText().toString();
                fw4 fw4Var = ((nw4) obj).r;
                lj4 lj4Var = fw4Var.w;
                if (!TextUtils.equals(fw4Var.f, obj3)) {
                    if (fw4Var.e != -1) {
                        ConnectionsManager.getInstance(fw4Var.x.a).cancelRequest(fw4Var.e, true);
                        fw4Var.e = -1;
                    }
                    fw4Var.d = false;
                    fw4Var.h = null;
                }
                fw4Var.f = obj3;
                pm.r(lj4Var);
                if (TextUtils.isEmpty(obj3)) {
                    fw4Var.c.clear();
                    fw4Var.F(false);
                    fw4Var.f();
                    return;
                }
                fw4Var.F(true);
                pm.i3(lj4Var, 1500L);
                return;
            case 2:
                zj5 zj5Var = (zj5) obj;
                boolean z2 = !TextUtils.isEmpty(zj5Var.r);
                String obj4 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(zj5Var.r, obj4)) {
                    zj5Var.r = obj4;
                    zj5Var.n = true;
                    u65 u65Var = (u65) this.b;
                    pm.r(u65Var);
                    pm.i3(u65Var, 500L);
                    ysa ysaVar = zj5Var.w.d;
                    if (TextUtils.isEmpty(obj4)) {
                        i = 2131742227;
                    } else {
                        i = 2131742226;
                    }
                    ysaVar.setText(rf6.M0(i, null));
                }
                za zaVar2 = zj5Var.a;
                if (zaVar2 != null) {
                    zaVar2.j3.O(true);
                    if (z2 != (!TextUtils.isEmpty(obj4))) {
                        zj5Var.a.i3.g1(0, 0);
                        return;
                    }
                    return;
                }
                return;
            default:
                ke8 ke8Var = (ke8) this.b;
                pe8 pe8Var = (pe8) obj;
                if (editTextBoldCursor.getText().length() == 0) {
                    pe8Var.f.clear();
                    pe8Var.h.clear();
                    pe8Var.w = null;
                    pe8Var.s = true;
                    pe8Var.r = false;
                    if (pe8Var.y != 0) {
                        i2 = ((e) pe8Var).currentAccount;
                        ConnectionsManager.getInstance(i2).cancelRequest(pe8Var.y, true);
                        pe8Var.y = 0;
                    }
                    pe8Var.R.d.setText(rf6.M0(2131747705, null));
                    pe8Var.R.e(false, true);
                    pe8Var.v0();
                    return;
                }
                pm.r(ke8Var);
                pm.i3(ke8Var, 1200L);
                return;
        }
    }

    public wn0(nw4 nw4Var) {
        this.a = (byte) 1;
        this.c = nw4Var;
    }

    public wn0(zj5 zj5Var) {
        this.a = (byte) 2;
        this.c = zj5Var;
        this.b = new u65(this, (byte) 20);
    }

    public wn0(pe8 pe8Var) {
        this.a = (byte) 3;
        this.c = pe8Var;
        this.b = new ke8(this, (byte) 0);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }
}
