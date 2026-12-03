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
            if (!lowerCase.startsWith(lowerCase2) && !cn9.t(" ", lowerCase2, lowerCase) && !cn9.t(".", lowerCase2, lowerCase)) {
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
                ((je8) this.c).finishFragment();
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
                rw4 rw4Var = (rw4) obj;
                ru ruVar = rw4Var.d;
                x62 x62Var = rw4Var.G;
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
                EditTextBoldCursor searchField = rw4Var.H.getSearchField();
                if (searchField != null) {
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property2, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property3, 0.0f));
                }
                ruVar.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(ruVar, property3, 1.0f));
                ruVar.setFastScrollVisible(true);
                arrayList.add(ObjectAnimator.ofFloat(rw4Var.h, property3, 0.0f));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new hw4(this, (byte) 1));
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
                hk5 hk5Var = (hk5) obj;
                hk5Var.r = null;
                hk5Var.n = false;
                ol.r((qc5) this.b);
                wa waVar2 = hk5Var.a;
                if (waVar2 != null) {
                    waVar2.g3.O(true);
                    hk5Var.a.f3.g1(0, 0);
                }
                kva kvaVar = hk5Var.y.d;
                if (TextUtils.isEmpty(hk5Var.r)) {
                    i = 2131742462;
                } else {
                    i = 2131742461;
                }
                kvaVar.setText(of6.M0(i, null));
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
                rw4 rw4Var = (rw4) this.c;
                ru ruVar = rw4Var.d;
                FrameLayout frameLayout = rw4Var.h;
                x62 x62Var = rw4Var.G;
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
                EditTextBoldCursor searchField = rw4Var.H.getSearchField();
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
                rw4Var.s.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new hw4(this, (byte) 0));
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
                ((je8) this.c).g0(editTextBoldCursor);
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
                jw4 jw4Var = ((rw4) obj).r;
                ul4 ul4Var = jw4Var.w;
                if (!TextUtils.equals(jw4Var.f, obj3)) {
                    if (jw4Var.e != -1) {
                        ConnectionsManager.getInstance(jw4Var.x.a).cancelRequest(jw4Var.e, true);
                        jw4Var.e = -1;
                    }
                    jw4Var.d = false;
                    jw4Var.h = null;
                }
                jw4Var.f = obj3;
                ol.r(ul4Var);
                if (TextUtils.isEmpty(obj3)) {
                    jw4Var.c.clear();
                    jw4Var.F(false);
                    jw4Var.f();
                    return;
                }
                jw4Var.F(true);
                ol.e3(ul4Var, 1500L);
                return;
            case 2:
                hk5 hk5Var = (hk5) obj;
                boolean z2 = !TextUtils.isEmpty(hk5Var.r);
                String obj4 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(hk5Var.r, obj4)) {
                    hk5Var.r = obj4;
                    hk5Var.n = true;
                    qc5 qc5Var = (qc5) this.b;
                    ol.r(qc5Var);
                    ol.e3(qc5Var, 500L);
                    kva kvaVar = hk5Var.y.d;
                    if (TextUtils.isEmpty(obj4)) {
                        i = 2131742462;
                    } else {
                        i = 2131742461;
                    }
                    kvaVar.setText(of6.M0(i, null));
                }
                wa waVar2 = hk5Var.a;
                if (waVar2 != null) {
                    waVar2.g3.O(true);
                    if (z2 != (!TextUtils.isEmpty(obj4))) {
                        hk5Var.a.f3.g1(0, 0);
                        return;
                    }
                    return;
                }
                return;
            default:
                u58 u58Var = (u58) this.b;
                je8 je8Var = (je8) obj;
                if (editTextBoldCursor.getText().length() == 0) {
                    je8Var.f.clear();
                    je8Var.h.clear();
                    je8Var.w = null;
                    je8Var.s = true;
                    je8Var.r = false;
                    if (je8Var.y != 0) {
                        i2 = ((e) je8Var).currentAccount;
                        ConnectionsManager.getInstance(i2).cancelRequest(je8Var.y, true);
                        je8Var.y = 0;
                    }
                    je8Var.O.d.setText(of6.M0(2131747887, null));
                    je8Var.O.e(false, true);
                    je8Var.o0();
                    return;
                }
                ol.r(u58Var);
                ol.e3(u58Var, 1200L);
                return;
        }
    }

    public zm0(rw4 rw4Var) {
        this.a = (byte) 1;
        this.c = rw4Var;
    }

    public zm0(hk5 hk5Var) {
        this.a = (byte) 2;
        this.c = hk5Var;
        this.b = new qc5(this, (byte) 11);
    }

    public zm0(je8 je8Var) {
        this.a = (byte) 3;
        this.c = je8Var;
        this.b = new u58(this, (byte) 12);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }
}
