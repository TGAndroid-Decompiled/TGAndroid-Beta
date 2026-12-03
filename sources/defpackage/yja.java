package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public class yja extends ky0 implements zr7 {
    public static final int P2 = 0;
    public final kg4 A1;
    public m8 A2;
    public final rja B1;
    public int B2;
    public final wja C1;
    public boolean C2;
    public final vja D1;
    public boolean D2;
    public final ArrayList E1;
    public int E2;
    public final String[] F1;
    public final us3 F2;
    public final byte G1;
    public final x25 G2;
    public final s8b H1;
    public final im0 H2;
    public final Drawable I1;
    public final im0 I2;
    public final View[] J1;
    public final im0 J2;
    public final AnimatorSet[] K1;
    public final js0 K2;
    public final zl6 L1;
    public final gm0 L2;
    public final HashMap M1;
    public final om0 M2;
    public final mja N1;
    public final gm0 N2;
    public int O1;
    public boolean O2;
    public boolean P1;
    public final boolean Q1;
    public boolean R1;
    public final int S1;
    public final FrameLayout T1;
    public final LinearLayout U1;
    public final di2 V1;
    public final bw1 W1;
    public final Activity X1;
    public final boolean Y1;
    public boolean Z1;
    public final TextPaint a2;
    public TLRPC.TL_exportedMessageLink b2;
    public boolean c2;
    public boolean d2;
    public final boolean e2;
    public final String[] f2;
    public int g2;
    public final FrameLayout h1;
    public int h2;
    public final bja i1;
    public boolean i2;
    public final dja j1;
    public oja j2;
    public final bk3 k1;
    public float k2;
    public final bja l1;
    public float l2;
    public final FrameLayout m1;
    public float m2;
    public float n1;
    public ValueAnimator n2;
    public final xv8 o1;
    public final pb9 o2;
    public final FrameLayout p1;
    public final it4 p2;
    public final tra q1;
    public final a q2;
    public final FrameLayout r1;
    public boolean r2;
    public final FrameLayout s1;
    public mva s2;
    public final LinearLayout t1;
    public TLRPC.Dialog t2;
    public AnimatorSet u1;
    public final kja u2;
    public final lc9 v1;
    public ArrayList v2;
    public final yia w1;
    public TL_stories.StoryItem w2;
    public final yia x1;
    public eu5 x2;
    public final l95 y1;
    public int y2;
    public final l95 z1;
    public boolean z2;

    public yja(android.content.Context r34, defpackage.bw1 r35, java.util.ArrayList r36, java.lang.String r37, java.lang.String r38, boolean r39, java.lang.String r40, java.lang.String r41, boolean r42, boolean r43, boolean r44, java.lang.Integer r45, defpackage.rtb r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yja.<init>(android.content.Context, bw1, java.util.ArrayList, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.Integer, rtb):void");
    }

    public static yja B0(Context context, s87 s87Var, String str, boolean z, String str2) {
        ArrayList arrayList;
        if (s87Var != null) {
            arrayList = ig4.t(s87Var);
        } else {
            arrayList = null;
        }
        return new yja(context, arrayList, str, null, z, str2, null, false);
    }

    public static void L0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, rtb rtbVar) {
        int i2;
        int v0 = wtb.v0(i, rtbVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        for (int i3 = 0; i3 < itemsCount; i3++) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i3);
            int i4 = 6;
            if (i3 == 0) {
                i2 = 6;
            } else {
                i2 = 0;
            }
            if (i3 != itemsCount - 1) {
                i4 = 0;
            }
            uub.R(childAt, wtb.Y(v0, i2, i4), null, uub.M(i), rtbVar);
        }
    }

    public final void A0() {
        boolean z = false;
        if (this.b2 != null || this.f2[0] != null) {
            try {
                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", D0()));
                oja ojaVar = this.j2;
                if ((ojaVar == null || !ojaVar.D()) && (this.X1 instanceof LaunchActivity)) {
                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
                    if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                        z = true;
                    }
                    ((LaunchActivity) this.X1).H0(new l84((byte) 7, z));
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }

    public final int C0() {
        yia yiaVar = this.w1;
        if (yiaVar.getChildCount() != 0) {
            int i = 0;
            View childAt = yiaVar.getChildAt(0);
            vb9 vb9Var = (vb9) yiaVar.H(childAt);
            if (vb9Var != null) {
                int paddingTop = yiaVar.getPaddingTop();
                if (vb9Var.c() == 0 && childAt.getTop() >= 0) {
                    i = childAt.getTop();
                }
                return paddingTop - i;
            }
            return -1000;
        }
        return -1000;
    }

    public final String D0() {
        String str;
        String str2;
        String[] strArr = this.f2;
        mja mjaVar = this.N1;
        if (mjaVar != null) {
            str2 = strArr[mjaVar.e ? 1 : 0];
        } else {
            TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
            if (tL_exportedMessageLink != null) {
                str = tL_exportedMessageLink.link;
            } else {
                str = null;
            }
            if (str == null) {
                str2 = strArr[0];
            } else {
                str2 = str;
            }
        }
        di2 di2Var = this.V1;
        if (di2Var != null && di2Var.a.q) {
            try {
                str2 = Uri.parse(str2).buildUpon().appendQueryParameter("t", ol.o0(this.S1)).build().toString();
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    @Override
    public void E() {
        super.E();
        dja djaVar = this.j1;
        if (djaVar != null) {
            djaVar.q();
        }
    }

    public final lc9 E0() {
        if (!this.C2 && !this.D2) {
            return this.w1;
        }
        return this.x1;
    }

    public final void F0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        lc9 lc9Var = this.v1;
        lc9Var.setPivotX(width);
        lc9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        lc9Var.setScaleX(f3);
        lc9Var.setScaleY(f3);
        lc9Var.setAlpha(f);
        lc9 E0 = E0();
        E0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        E0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        E0.setScaleX(f4);
        E0.setScaleY(f4);
        float f5 = 1.0f - f;
        E0.setAlpha(f5);
        it4 it4Var = this.p2;
        it4Var.setPivotX(it4Var.getWidth() / 2.0f);
        it4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        it4Var.setScaleX(f6);
        it4Var.setScaleY(f6);
        it4Var.setAlpha(f5);
        a aVar = this.q2;
        aVar.getBackButton().setTranslationX((-ol.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(ol.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(ol.M(16.0f) * f5);
        aVar.setAlpha(f);
        lc9Var.getLocationInWindow(iArr);
        float interpolation = j63.g.getInterpolation(f);
        for (int i = 0; i < E0.getChildCount(); i++) {
            View childAt = E0.getChildAt(i);
            if (childAt instanceof bka) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < lc9Var.getChildCount(); i2++) {
            View childAt2 = lc9Var.getChildAt(i2);
            if (childAt2 instanceof hka) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                float y = childAt2.getY();
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((lc9Var.getTranslationY() + y) - view.getY()))));
            }
        }
        this.b.requestLayout();
        E0.invalidate();
    }

    public final void I0(boolean z) {
        Integer num;
        float f;
        View[] viewArr = this.J1;
        if (z) {
            if (viewArr[0].getTag() == null) {
                return;
            }
        } else if (viewArr[0].getTag() != null) {
            return;
        }
        View view = viewArr[0];
        if (z) {
            num = null;
        } else {
            num = 1;
        }
        view.setTag(num);
        if (z) {
            viewArr[0].setVisibility(0);
        }
        AnimatorSet[] animatorSetArr = this.K1;
        AnimatorSet animatorSet = animatorSetArr[0];
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSetArr[0] = animatorSet2;
        View view2 = viewArr[0];
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view2, property, f));
        animatorSetArr[0].setDuration(150L);
        animatorSetArr[0].addListener(new ija(this, z, (byte) 0));
        animatorSetArr[0].start();
    }

    public final void J0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList l;
        uja ujaVar;
        if (dialog instanceof qja) {
            H0(view);
        } else if (((view instanceof bka) && ((bka) view).G) || ((view instanceof k09) && ((k09) view).p0)) {
            N0(dialog.id, view);
        } else {
            lc9 lc9Var = this.v1;
            if (lc9Var.getVisibility() == 8 && (activity = this.X1) != null) {
                boolean y = uh3.y(dialog.id);
                byte b = this.G1;
                if (y) {
                    TLRPC.Chat M0 = yg7.s1(this.a).M0(Long.valueOf(-dialog.id));
                    if (ne2.T(M0) && !M0.megagroup) {
                        TLRPC.Chat M02 = yg7.s1(this.a).M0(Long.valueOf(-dialog.id));
                        if ((!ne2.n(M02) && !M02.megagroup) || b == 2 || b == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                            String M03 = of6.M0(2131745311, null);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.S = M03;
                            if (b == 3) {
                                if (ne2.P(10, M0)) {
                                    pdVar.U = of6.M0(2131751041, null);
                                } else {
                                    pdVar.U = of6.M0(2131751042, null);
                                }
                            } else if (b == 2) {
                                if (this.e2) {
                                    pdVar.U = of6.M0(2131746301, null);
                                } else if (ne2.P(10, M0)) {
                                    pdVar.U = of6.M0(2131751049, null);
                                } else {
                                    pdVar.U = of6.M0(2131751050, null);
                                }
                            } else {
                                pdVar.U = of6.M0(2131752406, null);
                            }
                            np8.y(null, 2131747545, alertDialog$Builder, null);
                            return;
                        }
                    }
                } else if (uh3.B(dialog.id) && b != 0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
                    String M04 = of6.M0(2131745311, null);
                    pd pdVar2 = alertDialog$Builder2.a;
                    pdVar2.S = M04;
                    if (b == 3) {
                        pdVar2.U = of6.M0(2131743729, null);
                    } else if (b != 0) {
                        pdVar2.U = of6.M0(2131746890, null);
                    } else {
                        pdVar2.U = of6.M0(2131748850, null);
                    }
                    np8.y(null, 2131747545, alertDialog$Builder2, null);
                    return;
                }
                long j = dialog.id;
                zl6 zl6Var = this.L1;
                if (zl6Var.h(j) >= 0) {
                    zl6Var.l(dialog.id);
                    this.M1.remove(dialog);
                    if (view instanceof k09) {
                        ((k09) view).x(false, true);
                    } else if (view instanceof bka) {
                        ((bka) view).b(false, true);
                    }
                    R0(1);
                } else {
                    TLRPC.User X1 = yg7.s1(this.a).X1(Long.valueOf(dialog.id));
                    TLRPC.Chat M05 = yg7.s1(this.a).M0(Long.valueOf(-dialog.id));
                    if ((lhc.w(X1) && (((l = yg7.s1(this.a).h4.l(-X1.id)) != null && !l.isEmpty()) || !yg7.s1(this.a).h4.e(-X1.id))) || (uh3.y(dialog.id) && (ne2.c0(M05) || (ne2.p0(M05) && ne2.A(this.a, M05, 24))))) {
                        this.t2 = dialog;
                        this.z1.g1(0, this.g2 - lc9Var.getPaddingTop());
                        AtomicReference atomicReference = new AtomicReference();
                        gja gjaVar = new gja(this, dialog, atomicReference, view);
                        atomicReference.set(new uu8(this, atomicReference, gjaVar, dialog, (byte) 25));
                        ds7 f = ds7.f(this.a);
                        int i = ds7.t5;
                        f.a(gjaVar, i);
                        ArrayList l2 = yg7.s1(this.a).h4.l(-dialog.id);
                        int i2 = this.a;
                        if (l2 != null) {
                            gjaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                            return;
                        }
                        yg7.s1(i2).h4.o(-dialog.id);
                        ol.e3((Runnable) atomicReference.get(), 300L);
                        return;
                    }
                    zl6Var.k(dialog.id, dialog);
                    if (view instanceof k09) {
                        ((k09) view).x(true, true);
                    } else if (view instanceof bka) {
                        ((bka) view).b(true, true);
                    }
                    R0(2);
                    long j2 = xgc.h(this.a).n;
                    if (this.C2) {
                        rja rjaVar = this.B1;
                        zl6 zl6Var2 = rjaVar.e;
                        ArrayList arrayList = rjaVar.d;
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) zl6Var2.f(dialog.id);
                        if (dialog2 == null) {
                            rjaVar.e.k(dialog.id, dialog);
                            arrayList.add(!arrayList.isEmpty(), dialog);
                        } else if (dialog2.id != j2) {
                            arrayList.remove(dialog2);
                            arrayList.add(!arrayList.isEmpty(), dialog2);
                        }
                        rjaVar.f();
                        this.r2 = false;
                        it4 it4Var = this.p2;
                        it4Var.r.setText("");
                        y0(false);
                        ol.u1(it4Var.r);
                    }
                }
                vja vjaVar = this.D1;
                if (vjaVar != null && (ujaVar = vjaVar.I) != null) {
                    ujaVar.m(0, ujaVar.b());
                }
            }
        }
    }

    public final void K0(final boolean z) {
        int i;
        ?? r9;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            zl6 zl6Var = this.L1;
            int m = zl6Var.m();
            bja bjaVar = this.i1;
            dja djaVar = this.j1;
            boolean z2 = true;
            if (i4 < m) {
                long j = zl6Var.j(i4);
                if (qj.h(getContext(), this.a, j, (bjaVar.getTag() == null || djaVar.a.length() <= 0) ? false : false)) {
                    return;
                }
                i4++;
            } else {
                Editable text = djaVar.getText();
                gw3 gw3Var = djaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Y = gw6.d0(this.a).Y(charSequenceArr, true, true);
                di2 di2Var = this.V1;
                if (di2Var != null && di2Var.a.q) {
                    i = this.S1;
                } else {
                    i = -1;
                }
                ArrayList arrayList = new ArrayList();
                if (this.E1 != null) {
                    i2 = 0;
                    while (i3 < zl6Var.m()) {
                        long j2 = zl6Var.j(i3);
                        long M1 = yg7.s1(this.a).M1(j2);
                        if (M1 <= 0) {
                            M1 = uh3.j(yg7.s1(this.a).O2(j2));
                        }
                        if (bjaVar.getTag() != null && gw3Var.length() > 0 && M1 > 0) {
                            i2++;
                        }
                        int i5 = (M1 > 0L ? 1 : (M1 == 0L ? 0 : -1));
                        if (i5 > 0) {
                            i2++;
                        }
                        if (i5 > 0 && !arrayList.contains(Long.valueOf(j2))) {
                            arrayList.add(Long.valueOf(j2));
                        }
                        i3++;
                    }
                } else {
                    mja mjaVar = this.N1;
                    if (mjaVar != null) {
                        r9 = mjaVar.e;
                    } else {
                        r9 = 0;
                    }
                    if (this.w2 != null) {
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < zl6Var.m()) {
                            long j3 = zl6Var.j(i6);
                            long M12 = yg7.s1(this.a).M1(j3);
                            if (M12 <= 0) {
                                M12 = uh3.j(yg7.s1(this.a).O2(j3));
                            }
                            int i8 = i3;
                            if (this.w2 != null && bjaVar.getTag() != null && gw3Var.length() > 0 && charSequenceArr[i8] != null && M12 > 0) {
                                i7++;
                            }
                            int i9 = (M12 > 0L ? 1 : (M12 == 0L ? 0 : -1));
                            if (i9 > 0) {
                                i7++;
                            }
                            if (i9 > 0 && !arrayList.contains(Long.valueOf(j3))) {
                                arrayList.add(Long.valueOf(j3));
                            }
                            i6++;
                            i3 = i8;
                        }
                        i2 = i7;
                    } else {
                        int i10 = 0;
                        if (this.F1[r9] != null) {
                            for (int i11 = 0; i11 < zl6Var.m(); i11++) {
                                long j4 = zl6Var.j(i11);
                                long M13 = yg7.s1(this.a).M1(j4);
                                if (M13 <= 0) {
                                    M13 = uh3.j(yg7.s1(this.a).O2(j4));
                                }
                                if (bjaVar.getTag() != null && gw3Var.length() > 0 && M13 > 0) {
                                    i10++;
                                }
                                int i12 = (M13 > 0L ? 1 : (M13 == 0L ? 0 : -1));
                                if (i12 > 0) {
                                    i10++;
                                }
                                if (i12 > 0 && !arrayList.contains(Long.valueOf(j4))) {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        }
                        i2 = i10;
                    }
                }
                final int i13 = i;
                qj.Z(this.a, arrayList, i2, new pic() {
                    @Override
                    public final void a(Object obj) {
                        ?? r12;
                        int i14;
                        boolean z3;
                        Long l;
                        int i15;
                        HashMap hashMap;
                        long j5;
                        boolean z4;
                        char c;
                        s87 s87Var;
                        dja djaVar2;
                        long longValue;
                        String charSequence;
                        long longValue2;
                        Long l2;
                        String[] strArr;
                        boolean z5;
                        long j6;
                        int i16;
                        Long l3;
                        s87 s87Var2;
                        ada b;
                        long longValue3;
                        String charSequence2;
                        ArrayList arrayList2;
                        TLRPC.TL_forumTopic tL_forumTopic;
                        TLRPC.TL_forumTopic tL_forumTopic2;
                        Long l4;
                        boolean z6;
                        int i17;
                        boolean z7;
                        long j7;
                        Long l5;
                        CharSequence[] charSequenceArr2;
                        s87 s87Var3;
                        s87 s87Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        long longValue4;
                        String charSequence3;
                        long longValue5;
                        HashMap hashMap2 = (HashMap) obj;
                        yja yjaVar = yja.this;
                        String[] strArr2 = yjaVar.F1;
                        bja bjaVar2 = yjaVar.i1;
                        dja djaVar3 = yjaVar.j1;
                        HashMap hashMap3 = yjaVar.M1;
                        Long l6 = 0L;
                        zl6 zl6Var2 = yjaVar.L1;
                        ArrayList arrayList4 = yjaVar.E1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Y;
                        boolean z8 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i18 = 0;
                            boolean z9 = false;
                            while (true) {
                                if (i18 < zl6Var2.m()) {
                                    boolean z10 = z8;
                                    long j8 = zl6Var2.j(i18);
                                    boolean A2 = yg7.s1(yjaVar.a).A2(j8);
                                    bja bjaVar3 = bjaVar2;
                                    if (hashMap2 == null) {
                                        l4 = l6;
                                    } else {
                                        l4 = (Long) hashMap2.get(Long.valueOf(j8));
                                    }
                                    if (l4 != null && l4.longValue() > 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z9;
                                    }
                                    Long l7 = l4;
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(zl6Var2.f(j8));
                                    if (tL_forumTopic3 != null && A2) {
                                        i17 = i18;
                                        z7 = A2;
                                        j7 = uh3.n(tL_forumTopic3.from_id);
                                    } else {
                                        i17 = i18;
                                        z7 = A2;
                                        j7 = 0;
                                    }
                                    if (tL_forumTopic3 != null && !z7) {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        s87Var3 = new s87(yjaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    } else {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        s87Var3 = null;
                                    }
                                    if (s87Var3 != null) {
                                        s87Var3.p = true;
                                    }
                                    if (bjaVar3.getTag() != null && djaVar3.a.length() > 0) {
                                        CharSequence charSequence4 = charSequenceArr2[0];
                                        if (charSequence4 == null) {
                                            charSequence3 = null;
                                        } else {
                                            charSequence3 = charSequence4.toString();
                                        }
                                        r11 = 0;
                                        s87Var4 = s87Var3;
                                        ArrayList arrayList7 = arrayList5;
                                        ada b2 = ada.b(charSequence3, j8, s87Var4, s87Var3, null, true, arrayList7, null, null, z10, 0, 0, null, false);
                                        arrayList3 = arrayList7;
                                        z10 = z10;
                                        if (l7 == null) {
                                            longValue5 = 0;
                                        } else {
                                            longValue5 = l7.longValue();
                                        }
                                        b2.Q = longValue5;
                                        b2.R = j7;
                                        cda.B(yjaVar.a).q0(b2);
                                    } else {
                                        s87Var4 = s87Var3;
                                        arrayList3 = arrayList5;
                                        r11 = 0;
                                    }
                                    cda B = cda.B(yjaVar.a);
                                    s87 s87Var5 = s87Var4;
                                    ArrayList arrayList8 = yjaVar.E1;
                                    boolean z11 = !yjaVar.z2;
                                    if (l7 == null) {
                                        longValue4 = 0;
                                    } else {
                                        longValue4 = l7.longValue();
                                    }
                                    boolean z12 = z10;
                                    int p0 = B.p0(arrayList8, j8, z11, false, z12, 0, 0, s87Var5, i13, longValue4, j7, null);
                                    if (p0 != 0) {
                                        arrayList6.add(Long.valueOf(j8));
                                    }
                                    if (zl6Var2.m() == 1) {
                                        qj.q0(p0, r11, yjaVar.W1);
                                        if (p0 != 0) {
                                            z9 = z6;
                                            tL_forumTopic = r11;
                                            break;
                                        }
                                    }
                                    i18 = i17 + 1;
                                    arrayList5 = arrayList3;
                                    z8 = z12;
                                    bjaVar2 = bjaVar3;
                                    z9 = z6;
                                    l6 = l5;
                                    arrayList4 = arrayList2;
                                    charSequenceArr3 = charSequenceArr2;
                                } else {
                                    arrayList2 = arrayList4;
                                    tL_forumTopic = null;
                                    break;
                                }
                            }
                            int size = arrayList6.size();
                            int i19 = 0;
                            while (i19 < size) {
                                Object obj2 = arrayList6.get(i19);
                                i19++;
                                long longValue6 = ((Long) obj2).longValue();
                                TLRPC.Dialog dialog = (TLRPC.Dialog) zl6Var2.f(longValue6);
                                zl6Var2.l(longValue6);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!zl6Var2.i()) {
                                int size2 = arrayList2.size();
                                if (zl6Var2.m() == 1) {
                                    tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(zl6Var2.n(0));
                                } else {
                                    tL_forumTopic2 = tL_forumTopic;
                                }
                                yjaVar.G0(zl6Var2, size2, tL_forumTopic2, !z9);
                            }
                        } else {
                            boolean z13 = z8;
                            mja mjaVar2 = yjaVar.N1;
                            if (mjaVar2 != null) {
                                r12 = mjaVar2.e;
                            } else {
                                r12 = 0;
                            }
                            if (yjaVar.w2 != null) {
                                int i20 = 0;
                                boolean z14 = false;
                                while (i20 < zl6Var2.m()) {
                                    long j9 = zl6Var2.j(i20);
                                    boolean A22 = yg7.s1(yjaVar.a).A2(j9);
                                    if (hashMap2 == null) {
                                        l2 = l6;
                                    } else {
                                        l2 = (Long) hashMap2.get(Long.valueOf(j9));
                                    }
                                    if (l2 != null && l2.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(zl6Var2.f(j9));
                                    if (tL_forumTopic4 != null && A22) {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = uh3.n(tL_forumTopic4.from_id);
                                    } else {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = 0;
                                    }
                                    if (tL_forumTopic4 != null && !A22) {
                                        i16 = i20;
                                        l3 = l2;
                                        s87Var2 = new s87(yjaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    } else {
                                        i16 = i20;
                                        l3 = l2;
                                        s87Var2 = null;
                                    }
                                    if (yjaVar.w2 == null) {
                                        if (bjaVar2.getTag() != null && djaVar3.a.length() > 0) {
                                            CharSequence charSequence5 = charSequenceArr3[0];
                                            if (charSequence5 == null) {
                                                charSequence2 = null;
                                            } else {
                                                charSequence2 = charSequence5.toString();
                                            }
                                            boolean z15 = z13;
                                            b = ada.b(charSequence2, j9, s87Var2, s87Var2, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                            z13 = z15;
                                        } else {
                                            b = ada.b(strArr[r12], j9, s87Var2, s87Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        }
                                    } else {
                                        if (bjaVar2.getTag() != null && djaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            s87 s87Var6 = s87Var2;
                                            s87Var2 = s87Var6;
                                            cda.B(yjaVar.a).q0(ada.b(charSequenceArr3[0].toString(), j9, null, s87Var6, null, true, null, null, null, z13, 0, 0, null, false));
                                        }
                                        b = ada.b(null, j9, s87Var2, s87Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        b.I = yjaVar.w2;
                                    }
                                    if (l3 == null) {
                                        longValue3 = 0;
                                    } else {
                                        longValue3 = l3.longValue();
                                    }
                                    b.Q = longValue3;
                                    b.R = j6;
                                    cda.B(yjaVar.a).q0(b);
                                    i20 = i16 + 1;
                                    z14 = z5;
                                    strArr2 = strArr;
                                }
                                z3 = z14;
                            } else if (strArr2[r12] != null) {
                                int i21 = 0;
                                boolean z16 = false;
                                while (i21 < zl6Var2.m()) {
                                    long j10 = zl6Var2.j(i21);
                                    boolean A23 = yg7.s1(yjaVar.a).A2(j10);
                                    if (hashMap2 == null) {
                                        l = l6;
                                    } else {
                                        l = (Long) hashMap2.get(Long.valueOf(j10));
                                    }
                                    if (l != null && l.longValue() > 0) {
                                        z16 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic5 = (TLRPC.TL_forumTopic) hashMap3.get(zl6Var2.f(j10));
                                    if (tL_forumTopic5 != null && A23) {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = uh3.n(tL_forumTopic5.from_id);
                                    } else {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = 0;
                                    }
                                    if (tL_forumTopic5 != null && !A23) {
                                        z4 = z16;
                                        c = 0;
                                        s87Var = new s87(yjaVar.a, tL_forumTopic5.topicStartMessage, false, false);
                                    } else {
                                        z4 = z16;
                                        c = 0;
                                        s87Var = null;
                                    }
                                    if (bjaVar2.getTag() != null && djaVar3.a.length() > 0) {
                                        CharSequence charSequence6 = charSequenceArr3[c];
                                        if (charSequence6 == null) {
                                            charSequence = null;
                                        } else {
                                            charSequence = charSequence6.toString();
                                        }
                                        boolean z17 = z13;
                                        ada b3 = ada.b(charSequence, j10, s87Var, s87Var, null, true, arrayList5, null, null, z17, 0, 0, null, false);
                                        z13 = z17;
                                        if (l == null) {
                                            djaVar2 = djaVar3;
                                            longValue2 = 0;
                                        } else {
                                            djaVar2 = djaVar3;
                                            longValue2 = l.longValue();
                                        }
                                        b3.Q = longValue2;
                                        b3.R = j5;
                                        cda.B(yjaVar.a).q0(b3);
                                    } else {
                                        djaVar2 = djaVar3;
                                    }
                                    s87 s87Var7 = s87Var;
                                    ada b4 = ada.b(strArr2[r12], j10, s87Var7, s87Var7, null, true, null, null, null, z13, 0, 0, null, false);
                                    if (l == null) {
                                        longValue = 0;
                                    } else {
                                        longValue = l.longValue();
                                    }
                                    b4.Q = longValue;
                                    b4.R = j5;
                                    cda.B(yjaVar.a).q0(b4);
                                    i21 = i15 + 1;
                                    z16 = z4;
                                    djaVar3 = djaVar2;
                                    hashMap2 = hashMap;
                                }
                                z3 = z16;
                            } else {
                                i14 = 0;
                                z3 = false;
                                yjaVar.G0(zl6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(zl6Var2.n(i14)), !z3);
                            }
                            i14 = 0;
                            yjaVar.G0(zl6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(zl6Var2.n(i14)), !z3);
                        }
                        oja ojaVar = yjaVar.j2;
                        if (ojaVar != null) {
                            ojaVar.u();
                        }
                        yjaVar.dismiss();
                    }
                });
                return;
            }
        }
    }

    @Override
    public final int L() {
        return this.b.getMeasuredHeight() - this.O1;
    }

    public final void M0(boolean z) {
        boolean z2;
        Integer num;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int i;
        bja bjaVar = this.i1;
        if (bjaVar.getTag() != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z == z2) {
            return;
        }
        AnimatorSet animatorSet = this.u1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            num = 1;
        } else {
            num = null;
        }
        bjaVar.setTag(num);
        dja djaVar = this.j1;
        if (djaVar.getEditText().isFocused()) {
            ol.u1(djaVar.getEditText());
        }
        djaVar.m(true);
        FrameLayout frameLayout = this.T1;
        bja bjaVar2 = this.l1;
        FrameLayout frameLayout2 = this.m1;
        if (z) {
            bjaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            bjaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        int i2 = 4;
        if (frameLayout2 != null) {
            if (z) {
                i = 4;
            } else {
                i = 1;
            }
            WeakHashMap weakHashMap = jnc.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.t1;
        if (linearLayout != null) {
            if (!z) {
                i2 = 1;
            }
            WeakHashMap weakHashMap2 = jnc.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.u1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f6 = 0.0f;
        float f7 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(bjaVar, property, f));
        if (frameLayout != null && frameLayout2 == null) {
            if (z) {
                f5 = 1.0f;
            } else {
                f5 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, property, f5));
        }
        Property property2 = View.SCALE_X;
        float f8 = 0.2f;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.2f;
        }
        arrayList.add(ObjectAnimator.ofFloat(bjaVar2, property2, f2));
        Property property3 = View.SCALE_Y;
        if (z) {
            f8 = 1.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(bjaVar2, property3, f8));
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(bjaVar2, property, f3));
        if (frameLayout2 == null || frameLayout2.getVisibility() != 0) {
            View view = this.J1[1];
            if (!z) {
                f7 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(view, property, f7));
        }
        FrameLayout frameLayout3 = this.p1;
        if (frameLayout3 != null) {
            Property property4 = View.TRANSLATION_Y;
            if (this.Y1 && z) {
                if (this.U1 != null) {
                    f4 = 5.0f;
                } else {
                    f4 = 16.0f;
                }
                f6 = ol.M(f4);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, property4, f6));
        }
        this.u1.playTogether(arrayList);
        this.u1.setInterpolator(new DecelerateInterpolator());
        this.u1.setDuration(180L);
        this.u1.addListener(new ija(this, z, (byte) 1));
        this.u1.start();
    }

    public final void N0(long j, View view) {
        String str;
        t31 K;
        int i = -this.y2;
        this.y2 = i;
        ol.B3(i, view, null);
        vx0.APP_ERROR.a();
        if (j >= 0) {
            str = lhc.r(yg7.s1(this.a).X1(Long.valueOf(j)));
        } else {
            str = "";
        }
        boolean L3 = yg7.s1(this.a).L3();
        rtb rtbVar = this.H0;
        FrameLayout frameLayout = this.r1;
        if (L3) {
            K = new b41(frameLayout, rtbVar).Q(2131624213, 36, ol.T2(of6.a0(null, null, 2131743401, str)));
        } else {
            K = new b41(frameLayout, rtbVar).K(2131624213, ol.T2(of6.a0(null, null, 2131743401, str)), of6.M0(2131743400, null), new tia(this, (byte) 1));
        }
        K.j();
    }

    public final void O0() {
        hb hbVar;
        bja bjaVar = this.i1;
        if (bjaVar == null) {
            return;
        }
        dja djaVar = this.j1;
        if (djaVar != null && djaVar.o()) {
            djaVar.getEmojiPaddingShown();
        } else {
            kja kjaVar = this.u2;
            if (kjaVar != null && (hbVar = kjaVar.I) != null && !hbVar.f) {
                Typeface typeface = ol.a;
            }
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.T1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + ol.M(48.0f);
        }
        FrameLayout frameLayout2 = this.m1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        bjaVar.setTranslationY(f2);
        this.l1.setTranslationY(f2);
    }

    public final void P0() {
        yia yiaVar;
        int i;
        int i2;
        if (!this.i2) {
            boolean z = this.C2;
            yia yiaVar2 = this.w1;
            yia yiaVar3 = this.x1;
            if (z) {
                yiaVar = yiaVar3;
            } else {
                yiaVar = yiaVar2;
            }
            if (yiaVar.getChildCount() > 0) {
                View childAt = yiaVar.getChildAt(0);
                for (int i3 = 0; i3 < yiaVar.getChildCount(); i3++) {
                    if (yiaVar.getChildAt(i3).getTop() < childAt.getTop()) {
                        childAt = yiaVar.getChildAt(i3);
                    }
                }
                vb9 vb9Var = (vb9) yiaVar.H(childAt);
                int top = childAt.getTop() - ol.M(8.0f);
                if (top > 0 && vb9Var != null && vb9Var.b() == 0) {
                    i = top;
                } else {
                    i = 0;
                }
                if (top >= 0 && vb9Var != null && vb9Var.b() == 0) {
                    this.B2 = childAt.getTop();
                    I0(false);
                } else {
                    this.B2 = Integer.MAX_VALUE;
                    I0(true);
                    top = i;
                }
                lc9 lc9Var = this.v1;
                if (lc9Var.getVisibility() == 0) {
                    if (lc9Var.getChildCount() > 0) {
                        View childAt2 = lc9Var.getChildAt(0);
                        for (int i4 = 0; i4 < lc9Var.getChildCount(); i4++) {
                            if (lc9Var.getChildAt(i4).getTop() < childAt2.getTop()) {
                                childAt2 = lc9Var.getChildAt(i4);
                            }
                        }
                        vb9 vb9Var2 = (vb9) lc9Var.H(childAt2);
                        int top2 = childAt2.getTop() - ol.M(8.0f);
                        if (top2 > 0 && vb9Var2 != null && vb9Var2.b() == 0) {
                            i2 = top2;
                        } else {
                            i2 = 0;
                        }
                        if (top2 >= 0 && vb9Var2 != null && vb9Var2.b() == 0) {
                            this.B2 = childAt2.getTop();
                            I0(false);
                        } else {
                            this.B2 = Integer.MAX_VALUE;
                            I0(true);
                            top2 = i2;
                        }
                        top = ol.V1(lc9Var.getAlpha(), top, top2);
                    } else {
                        return;
                    }
                }
                int i5 = this.g2;
                if (i5 != top) {
                    this.h2 = i5;
                    float f = top;
                    int i6 = (int) (this.k2 + f);
                    this.g2 = i6;
                    yiaVar2.setTopGlowOffset(i6);
                    int i7 = (int) (this.k2 + f);
                    this.g2 = i7;
                    yiaVar3.setTopGlowOffset(i7);
                    int i8 = (int) (f + this.k2);
                    this.g2 = i8;
                    lc9Var.setTopGlowOffset(i8);
                    this.h1.setTranslationY(this.g2 + this.k2);
                    this.H1.setTranslationY(this.g2 + this.k2);
                    this.b.invalidate();
                }
            }
        }
    }

    public final void Q0() {
        tra traVar = this.q1;
        if (traVar != null) {
            String D0 = D0();
            if (D0.startsWith("https://")) {
                D0 = D0.substring(8);
            } else if (D0.startsWith("http://")) {
                D0 = D0.substring(7);
            }
            traVar.l(D0, false);
        }
    }

    public final void R0(int i) {
        int size;
        boolean z;
        boolean z2;
        zl6 zl6Var = this.L1;
        if (zl6Var.m() == 0) {
            M0(false);
            return;
        }
        ArrayList arrayList = this.E1;
        if (arrayList == null) {
            size = 1;
        } else {
            size = arrayList.size();
        }
        Object tag = this.i1.getTag();
        dja djaVar = this.j1;
        if (tag != null && djaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < zl6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) zl6Var.n(i2)).id;
            long M1 = yg7.s1(this.a).M1(j2);
            if (M1 <= 0) {
                M1 = uh3.j(yg7.s1(this.a).O2(j2));
            }
            j += M1;
        }
        int max = Math.max(1, zl6Var.m());
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        bk3 bk3Var = this.k1;
        bk3Var.g(max, z);
        if (i != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        bk3Var.i(size, j, z2);
        M0(true);
        djaVar.setPadding(0, 0, Math.max(ol.M(84.0f), bk3Var.l()), 0);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ds7.r;
        if (i == i3) {
            rja rjaVar = this.B1;
            if (rjaVar != null) {
                rjaVar.E();
            }
            ds7.f(this.a).n(this, i3);
        }
    }

    @Override
    public final void dismiss() {
        dja djaVar = this.j1;
        if (djaVar != null) {
            ol.u1(djaVar.getEditText());
        }
        this.P1 = false;
        super.dismiss();
        ds7.f(this.a).n(this, ds7.r);
    }

    @Override
    public final void l0() {
        boolean z;
        try {
            super.l0();
            x25 x25Var = this.G2;
            if (x25Var != null) {
                x25Var.a(wtb.v0(wtb.d6, this.H0));
            }
            by0 by0Var = this.c;
            if (by0Var != null) {
                if (ol.B(wtb.v0(wtb.h5, this.H0)) > 0.721f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.O2) {
                    this.O2 = z;
                    ol.k3(by0Var, z);
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.t2 != null) {
            z0();
            return;
        }
        dja djaVar = this.j1;
        if (djaVar != null && djaVar.e) {
            djaVar.m(true);
        } else {
            super.onBackPressed();
        }
    }

    public final void y0(boolean z) {
        it4 it4Var = this.p2;
        l7 l7Var = it4Var.r;
        l7 l7Var2 = it4Var.r;
        boolean isEmpty = TextUtils.isEmpty(l7Var.getText());
        yia yiaVar = this.w1;
        yia yiaVar2 = this.x1;
        boolean z2 = true;
        if (isEmpty && ((!this.d || !l7Var2.hasFocus()) && !this.D2)) {
            if (this.t2 == null) {
                ol.U3(yiaVar, true, 0.98f, true, true);
                ol.S3(yiaVar2, false);
            }
            z2 = false;
        } else {
            this.r2 = true;
            if (this.t2 == null) {
                ol.U3(yiaVar, false, 0.98f, true, true);
                ol.S3(yiaVar2, true);
            }
        }
        if (this.C2 == z2 && !z) {
            return;
        }
        this.C2 = z2;
        vja vjaVar = this.D1;
        vjaVar.f();
        this.B1.f();
        boolean z3 = this.C2;
        int i = this.B2;
        if (z3) {
            if (i == Integer.MAX_VALUE) {
                ((u86) yiaVar2.getLayoutManager()).g1(0, -yiaVar2.getPaddingTop());
            } else {
                ((u86) yiaVar2.getLayoutManager()).g1(0, this.B2 - yiaVar2.getPaddingTop());
            }
            vjaVar.E(l7Var2.getText().toString());
            return;
        }
        l95 l95Var = this.y1;
        if (i == Integer.MAX_VALUE) {
            l95Var.g1(0, 0);
        } else {
            l95Var.g1(0, 0);
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0() {
        float f;
        TLRPC.Dialog dialog = this.t2;
        if (dialog != null) {
            bka bkaVar = null;
            this.t2 = null;
            for (int i = 0; i < E0().getChildCount(); i++) {
                View childAt = E0().getChildAt(i);
                if ((childAt instanceof bka) && ((bka) childAt).getCurrentDialog() == dialog.id) {
                    bkaVar = childAt;
                }
            }
            if (bkaVar == null) {
                return;
            }
            mva mvaVar = this.s2;
            if (mvaVar != null) {
                mvaVar.d();
            }
            E0().setVisibility(0);
            it4 it4Var = this.p2;
            it4Var.setVisibility(0);
            l7 l7Var = it4Var.r;
            if (this.C2 || this.D2) {
                this.u2.I.v = true;
                l7Var.requestFocus();
                ol.F3(l7Var);
            }
            int[] iArr = new int[2];
            mva mvaVar2 = new mva(new on4(1000.0f));
            nva nvaVar = new nva(0.0f);
            bw1 bw1Var = this.W1;
            if (bw1Var != null && bw1Var.b) {
                f = 10.0f;
            } else {
                f = 800.0f;
            }
            nvaVar.b(f);
            nvaVar.a(1.0f);
            mvaVar2.m = nvaVar;
            this.s2 = mvaVar2;
            mvaVar2.b(new qia(this, bkaVar, iArr, (byte) 0));
            this.s2.a(new fx0(this, (byte) 11));
            this.s2.h();
        }
    }

    public void H0(View view) {
    }

    public void G0(zl6 zl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public yja(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public yja(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, rtb rtbVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, rtbVar);
    }
}
