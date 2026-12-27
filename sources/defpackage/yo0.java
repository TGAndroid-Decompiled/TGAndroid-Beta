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
public final class yo0 extends p7 {
    public final byte a;
    public Object b;
    public final Object c;

    public yo0(zo0 zo0Var) {
        this.a = (byte) 0;
        this.c = zo0Var;
        this.b = new f00(this, (byte) 18);
    }

    public static boolean n(String str, String str2) {
        if (str != null && str2 != null) {
            String lowerCase = str.toLowerCase();
            String lowerCase2 = str2.toLowerCase();
            if (!lowerCase.startsWith(lowerCase2) && !de9.s(" ", lowerCase2, lowerCase) && !de9.s(".", lowerCase2, lowerCase)) {
                String N3 = an.N3(lowerCase);
                String N32 = an.N3(lowerCase2);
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
                ((bq8) this.c).finishFragment();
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
                zo0 zo0Var = (zo0) obj;
                zo0Var.w = null;
                an.r((f00) this.b);
                gb gbVar = zo0Var.f;
                if (gbVar != null) {
                    gbVar.c();
                    zo0Var.f = null;
                }
                za zaVar = zo0Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    zo0Var.a.i3.g1(0, 0);
                    return;
                }
                return;
            case 1:
                c35 c35Var = (c35) obj;
                cw cwVar = c35Var.d;
                v82 v82Var = c35Var.J;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                v82Var.setVisibility(0);
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(v82Var, property, 1.0f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(v82Var, property2, 1.0f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(v82Var, property3, 1.0f));
                EditTextBoldCursor searchField = c35Var.K.getSearchField();
                if (searchField != null) {
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property2, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property3, 0.0f));
                }
                cwVar.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(cwVar, property3, 1.0f));
                cwVar.setFastScrollVisible(true);
                arrayList.add(ObjectAnimator.ofFloat(c35Var.h, property3, 0.0f));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new s25(this, (byte) 1));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(d93.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new v5(this, searchField, (byte) 26));
                ((AnimatorSet) this.b).start();
                return;
            case 2:
                qs5 qs5Var = (qs5) obj;
                qs5Var.r = null;
                qs5Var.n = false;
                an.r((lb5) this.b);
                za zaVar2 = qs5Var.a;
                if (zaVar2 != null) {
                    zaVar2.j3.O(true);
                    qs5Var.a.i3.g1(0, 0);
                }
                x8b x8bVar = qs5Var.w.d;
                if (TextUtils.isEmpty(qs5Var.r)) {
                    i = 2131742264;
                } else {
                    i = 2131742263;
                }
                x8bVar.setText(qo6.M0(i, null));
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
                c35 c35Var = (c35) this.c;
                cw cwVar = c35Var.d;
                FrameLayout frameLayout = c35Var.h;
                v82 v82Var = c35Var.J;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(v82Var, property, 0.8f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(v82Var, property2, 0.8f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(v82Var, property3, 0.0f));
                EditTextBoldCursor searchField = c35Var.K.getSearchField();
                if (searchField != null) {
                    searchField.setVisibility(0);
                    searchField.setHandlesColor(-1);
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, property3, 1.0f));
                }
                frameLayout.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(cwVar, property3, 0.0f));
                cwVar.setFastScrollVisible(false);
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, property3, 1.0f));
                c35Var.s.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new s25(this, (byte) 0));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(d93.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new jo4(this, (byte) 3));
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
                ((bq8) this.c).o0(editTextBoldCursor);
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
                zo0 zo0Var = (zo0) obj;
                boolean z = !TextUtils.isEmpty(zo0Var.w);
                String obj2 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(zo0Var.w, obj2)) {
                    zo0Var.w = obj2;
                    gb gbVar = zo0Var.f;
                    if (gbVar != null) {
                        gbVar.c();
                    }
                    gb gbVar2 = new gb(obj2, zo0.m0(zo0Var), new f00(zo0Var, (byte) 17));
                    zo0Var.f = gbVar2;
                    gbVar2.a();
                    f00 f00Var = (f00) this.b;
                    an.r(f00Var);
                    an.i3(f00Var, 500L);
                }
                za zaVar = zo0Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    if (z != (!TextUtils.isEmpty(obj2))) {
                        zo0Var.a.i3.g1(0, 0);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                String obj3 = editTextBoldCursor.getText().toString();
                u25 u25Var = ((c35) obj).r;
                bp4 bp4Var = u25Var.w;
                if (!TextUtils.equals(u25Var.f, obj3)) {
                    if (u25Var.e != -1) {
                        ConnectionsManager.getInstance(u25Var.x.a).cancelRequest(u25Var.e, true);
                        u25Var.e = -1;
                    }
                    u25Var.d = false;
                    u25Var.h = null;
                }
                u25Var.f = obj3;
                an.r(bp4Var);
                if (TextUtils.isEmpty(obj3)) {
                    u25Var.c.clear();
                    u25Var.F(false);
                    u25Var.f();
                    return;
                }
                u25Var.F(true);
                an.i3(bp4Var, 1500L);
                return;
            case 2:
                qs5 qs5Var = (qs5) obj;
                boolean z2 = !TextUtils.isEmpty(qs5Var.r);
                String obj4 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(qs5Var.r, obj4)) {
                    qs5Var.r = obj4;
                    qs5Var.n = true;
                    lb5 lb5Var = (lb5) this.b;
                    an.r(lb5Var);
                    an.i3(lb5Var, 500L);
                    x8b x8bVar = qs5Var.w.d;
                    if (TextUtils.isEmpty(obj4)) {
                        i = 2131742264;
                    } else {
                        i = 2131742263;
                    }
                    x8bVar.setText(qo6.M0(i, null));
                }
                za zaVar2 = qs5Var.a;
                if (zaVar2 != null) {
                    zaVar2.j3.O(true);
                    if (z2 != (!TextUtils.isEmpty(obj4))) {
                        qs5Var.a.i3.g1(0, 0);
                        return;
                    }
                    return;
                }
                return;
            default:
                s28 s28Var = (s28) this.b;
                bq8 bq8Var = (bq8) obj;
                if (editTextBoldCursor.getText().length() == 0) {
                    bq8Var.f.clear();
                    bq8Var.h.clear();
                    bq8Var.w = null;
                    bq8Var.s = true;
                    bq8Var.r = false;
                    if (bq8Var.y != 0) {
                        i2 = ((e) bq8Var).currentAccount;
                        ConnectionsManager.getInstance(i2).cancelRequest(bq8Var.y, true);
                        bq8Var.y = 0;
                    }
                    bq8Var.R.d.setText(qo6.M0(2131747738, null));
                    bq8Var.R.e(false, true);
                    bq8Var.w0();
                    return;
                }
                an.r(s28Var);
                an.i3(s28Var, 1200L);
                return;
        }
    }

    public yo0(c35 c35Var) {
        this.a = (byte) 1;
        this.c = c35Var;
    }

    public yo0(qs5 qs5Var) {
        this.a = (byte) 2;
        this.c = qs5Var;
        this.b = new lb5(this, (byte) 21);
    }

    public yo0(bq8 bq8Var) {
        this.a = (byte) 3;
        this.c = bq8Var;
        this.b = new s28(this, (byte) 29);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }
}
