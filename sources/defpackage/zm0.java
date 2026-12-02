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
public final class zm0 extends n7 {
    public final byte a;
    public Object b;
    public final Object c;

    public zm0(an0 an0Var) {
        this.a = (byte) 0;
        this.c = an0Var;
        this.b = new e00(this, (byte) 16);
    }

    public static boolean n(String str, String str2) {
        if (str != null && str2 != null) {
            String lowerCase = str.toLowerCase();
            String lowerCase2 = str2.toLowerCase();
            if (!lowerCase.startsWith(lowerCase2) && !dn9.t(" ", lowerCase2, lowerCase) && !dn9.t(".", lowerCase2, lowerCase)) {
                String J3 = ol.J3(lowerCase);
                String J32 = ol.J3(lowerCase2);
                if (J3.startsWith(J32) || J3.contains(" ".concat(J32)) || J3.contains(".".concat(J32))) {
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
                ((ke8) this.c).finishFragment();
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
                an0 an0Var = (an0) obj;
                an0Var.w = null;
                ol.r((e00) this.b);
                db dbVar = an0Var.f;
                if (dbVar != null) {
                    dbVar.c();
                    an0Var.f = null;
                }
                wa waVar = an0Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    an0Var.a.f3.g1(0, 0);
                    return;
                }
                return;
            case 1:
                sw4 sw4Var = (sw4) obj;
                ru ruVar = sw4Var.d;
                x62 x62Var = sw4Var.G;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                x62Var.setVisibility(0);
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(x62Var, property, 1.0f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(x62Var, property2, 1.0f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(x62Var, property3, 1.0f));
                EditTextBoldCursor searchField = sw4Var.H.getSearchField();
                if (searchField != null) {
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property2, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property3, 0.0f));
                }
                ruVar.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(ruVar, property3, 1.0f));
                ruVar.setFastScrollVisible(true);
                arrayList.add(ObjectAnimator.ofFloat(sw4Var.h, property3, 0.0f));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new iw4(this, (byte) 1));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(j63.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new v5(this, searchField, (byte) 24));
                ((AnimatorSet) this.b).start();
                return;
            case 2:
                ik5 ik5Var = (ik5) obj;
                ik5Var.r = null;
                ik5Var.n = false;
                ol.r((rc5) this.b);
                wa waVar2 = ik5Var.a;
                if (waVar2 != null) {
                    waVar2.g3.O(true);
                    ik5Var.a.f3.g1(0, 0);
                }
                lva lvaVar = ik5Var.y.d;
                if (TextUtils.isEmpty(ik5Var.r)) {
                    i = 2131742462;
                } else {
                    i = 2131742461;
                }
                lvaVar.setText(pf6.M0(i, null));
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
                sw4 sw4Var = (sw4) this.c;
                ru ruVar = sw4Var.d;
                FrameLayout frameLayout = sw4Var.h;
                x62 x62Var = sw4Var.G;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(x62Var, property, 0.8f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(x62Var, property2, 0.8f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(x62Var, property3, 0.0f));
                EditTextBoldCursor searchField = sw4Var.H.getSearchField();
                if (searchField != null) {
                    searchField.setVisibility(0);
                    searchField.setHandlesColor(-1);
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property3, 1.0f));
                }
                frameLayout.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(ruVar, property3, 0.0f));
                ruVar.setFastScrollVisible(false);
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, property3, 1.0f));
                sw4Var.s.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new iw4(this, (byte) 0));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(j63.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new ei2(this, (byte) 26));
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
                ((ke8) this.c).g0(editTextBoldCursor);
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
                an0 an0Var = (an0) obj;
                boolean z = !TextUtils.isEmpty(an0Var.w);
                String obj2 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(an0Var.w, obj2)) {
                    an0Var.w = obj2;
                    db dbVar = an0Var.f;
                    if (dbVar != null) {
                        dbVar.c();
                    }
                    db dbVar2 = new db(obj2, an0.f0(an0Var), new e00(an0Var, (byte) 15));
                    an0Var.f = dbVar2;
                    dbVar2.a();
                    e00 e00Var = (e00) this.b;
                    ol.r(e00Var);
                    ol.e3(e00Var, 500L);
                }
                wa waVar = an0Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    if (z != (!TextUtils.isEmpty(obj2))) {
                        an0Var.a.f3.g1(0, 0);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                String obj3 = editTextBoldCursor.getText().toString();
                kw4 kw4Var = ((sw4) obj).r;
                vl4 vl4Var = kw4Var.w;
                if (!TextUtils.equals(kw4Var.f, obj3)) {
                    if (kw4Var.e != -1) {
                        ConnectionsManager.getInstance(kw4Var.x.a).cancelRequest(kw4Var.e, true);
                        kw4Var.e = -1;
                    }
                    kw4Var.d = false;
                    kw4Var.h = null;
                }
                kw4Var.f = obj3;
                ol.r(vl4Var);
                if (TextUtils.isEmpty(obj3)) {
                    kw4Var.c.clear();
                    kw4Var.F(false);
                    kw4Var.f();
                    return;
                }
                kw4Var.F(true);
                ol.e3(vl4Var, 1500L);
                return;
            case 2:
                ik5 ik5Var = (ik5) obj;
                boolean z2 = !TextUtils.isEmpty(ik5Var.r);
                String obj4 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(ik5Var.r, obj4)) {
                    ik5Var.r = obj4;
                    ik5Var.n = true;
                    rc5 rc5Var = (rc5) this.b;
                    ol.r(rc5Var);
                    ol.e3(rc5Var, 500L);
                    lva lvaVar = ik5Var.y.d;
                    if (TextUtils.isEmpty(obj4)) {
                        i = 2131742462;
                    } else {
                        i = 2131742461;
                    }
                    lvaVar.setText(pf6.M0(i, null));
                }
                wa waVar2 = ik5Var.a;
                if (waVar2 != null) {
                    waVar2.g3.O(true);
                    if (z2 != (!TextUtils.isEmpty(obj4))) {
                        ik5Var.a.f3.g1(0, 0);
                        return;
                    }
                    return;
                }
                return;
            default:
                v58 v58Var = (v58) this.b;
                ke8 ke8Var = (ke8) obj;
                if (editTextBoldCursor.getText().length() == 0) {
                    ke8Var.f.clear();
                    ke8Var.h.clear();
                    ke8Var.w = null;
                    ke8Var.s = true;
                    ke8Var.r = false;
                    if (ke8Var.y != 0) {
                        i2 = ((e) ke8Var).currentAccount;
                        ConnectionsManager.getInstance(i2).cancelRequest(ke8Var.y, true);
                        ke8Var.y = 0;
                    }
                    ke8Var.O.d.setText(pf6.M0(2131747887, null));
                    ke8Var.O.e(false, true);
                    ke8Var.o0();
                    return;
                }
                ol.r(v58Var);
                ol.e3(v58Var, 1200L);
                return;
        }
    }

    public zm0(sw4 sw4Var) {
        this.a = (byte) 1;
        this.c = sw4Var;
    }

    public zm0(ik5 ik5Var) {
        this.a = (byte) 2;
        this.c = ik5Var;
        this.b = new rc5(this, (byte) 11);
    }

    public zm0(ke8 ke8Var) {
        this.a = (byte) 3;
        this.c = ke8Var;
        this.b = new v58(this, (byte) 12);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }
}
