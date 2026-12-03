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
public class zja extends ly0 implements as7 {
    public static final int P2 = 0;
    public final lg4 A1;
    public m8 A2;
    public final sja B1;
    public int B2;
    public final xja C1;
    public boolean C2;
    public final wja D1;
    public boolean D2;
    public final ArrayList E1;
    public int E2;
    public final String[] F1;
    public final vs3 F2;
    public final byte G1;
    public final z25 G2;
    public final t8b H1;
    public final jm0 H2;
    public final Drawable I1;
    public final jm0 I2;
    public final View[] J1;
    public final jm0 J2;
    public final AnimatorSet[] K1;
    public final ks0 K2;
    public final bm6 L1;
    public final hm0 L2;
    public final HashMap M1;
    public final pm0 M2;
    public final nja N1;
    public final hm0 N2;
    public int O1;
    public boolean O2;
    public boolean P1;
    public final boolean Q1;
    public boolean R1;
    public final int S1;
    public final FrameLayout T1;
    public final LinearLayout U1;
    public final ei2 V1;
    public final cw1 W1;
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
    public final cja i1;
    public boolean i2;
    public final eja j1;
    public pja j2;
    public final ck3 k1;
    public float k2;
    public final cja l1;
    public float l2;
    public final FrameLayout m1;
    public float m2;
    public float n1;
    public ValueAnimator n2;
    public final yv8 o1;
    public final qb9 o2;
    public final FrameLayout p1;
    public final kt4 p2;
    public final ura q1;
    public final a q2;
    public final FrameLayout r1;
    public boolean r2;
    public final FrameLayout s1;
    public nva s2;
    public final LinearLayout t1;
    public TLRPC.Dialog t2;
    public AnimatorSet u1;
    public final lja u2;
    public final mc9 v1;
    public ArrayList v2;
    public final zia w1;
    public TL_stories.StoryItem w2;
    public final zia x1;
    public gu5 x2;
    public final n95 y1;
    public int y2;
    public final n95 z1;
    public boolean z2;

    public zja(android.content.Context r34, defpackage.cw1 r35, java.util.ArrayList r36, java.lang.String r37, java.lang.String r38, boolean r39, java.lang.String r40, java.lang.String r41, boolean r42, boolean r43, boolean r44, java.lang.Integer r45, defpackage.stb r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zja.<init>(android.content.Context, cw1, java.util.ArrayList, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.Integer, stb):void");
    }

    public static zja B0(Context context, u87 u87Var, String str, boolean z, String str2) {
        ArrayList arrayList;
        if (u87Var != null) {
            arrayList = en4.t(u87Var);
        } else {
            arrayList = null;
        }
        return new zja(context, arrayList, str, null, z, str2, null, false);
    }

    public static void L0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, stb stbVar) {
        int i2;
        int v0 = wtb.v0(i, stbVar);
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
            uub.R(childAt, wtb.Y(v0, i2, i4), null, uub.M(i), stbVar);
        }
    }

    public final void A0() {
        boolean z = false;
        if (this.b2 != null || this.f2[0] != null) {
            try {
                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", D0()));
                pja pjaVar = this.j2;
                if ((pjaVar == null || !pjaVar.D()) && (this.X1 instanceof LaunchActivity)) {
                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
                    if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                        z = true;
                    }
                    ((LaunchActivity) this.X1).H0(new m84((byte) 7, z));
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    public final int C0() {
        zia ziaVar = this.w1;
        if (ziaVar.getChildCount() != 0) {
            int i = 0;
            View childAt = ziaVar.getChildAt(0);
            wb9 wb9Var = (wb9) ziaVar.H(childAt);
            if (wb9Var != null) {
                int paddingTop = ziaVar.getPaddingTop();
                if (wb9Var.c() == 0 && childAt.getTop() >= 0) {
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
        nja njaVar = this.N1;
        if (njaVar != null) {
            str2 = strArr[njaVar.e ? 1 : 0];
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
        ei2 ei2Var = this.V1;
        if (ei2Var != null && ei2Var.a.q) {
            try {
                str2 = Uri.parse(str2).buildUpon().appendQueryParameter("t", pl.o0(this.S1)).build().toString();
            } catch (Exception e) {
                ve4.g(e, true);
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
        eja ejaVar = this.j1;
        if (ejaVar != null) {
            ejaVar.q();
        }
    }

    public final mc9 E0() {
        if (!this.C2 && !this.D2) {
            return this.w1;
        }
        return this.x1;
    }

    public final void F0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        mc9 mc9Var = this.v1;
        mc9Var.setPivotX(width);
        mc9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        mc9Var.setScaleX(f3);
        mc9Var.setScaleY(f3);
        mc9Var.setAlpha(f);
        mc9 E0 = E0();
        E0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        E0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        E0.setScaleX(f4);
        E0.setScaleY(f4);
        float f5 = 1.0f - f;
        E0.setAlpha(f5);
        kt4 kt4Var = this.p2;
        kt4Var.setPivotX(kt4Var.getWidth() / 2.0f);
        kt4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        kt4Var.setScaleX(f6);
        kt4Var.setScaleY(f6);
        kt4Var.setAlpha(f5);
        a aVar = this.q2;
        aVar.getBackButton().setTranslationX((-pl.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(pl.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(pl.M(16.0f) * f5);
        aVar.setAlpha(f);
        mc9Var.getLocationInWindow(iArr);
        float interpolation = k63.g.getInterpolation(f);
        for (int i = 0; i < E0.getChildCount(); i++) {
            View childAt = E0.getChildAt(i);
            if (childAt instanceof cka) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < mc9Var.getChildCount(); i2++) {
            View childAt2 = mc9Var.getChildAt(i2);
            if (childAt2 instanceof ika) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                float y = childAt2.getY();
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((mc9Var.getTranslationY() + y) - view.getY()))));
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
        animatorSetArr[0].addListener(new jja(this, z, (byte) 0));
        animatorSetArr[0].start();
    }

    public final void J0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList l;
        vja vjaVar;
        if (dialog instanceof rja) {
            H0(view);
        } else if (((view instanceof cka) && ((cka) view).G) || ((view instanceof m09) && ((m09) view).p0)) {
            N0(dialog.id, view);
        } else {
            mc9 mc9Var = this.v1;
            if (mc9Var.getVisibility() == 8 && (activity = this.X1) != null) {
                boolean y = vh3.y(dialog.id);
                byte b = this.G1;
                if (y) {
                    TLRPC.Chat M0 = ah7.s1(this.a).M0(Long.valueOf(-dialog.id));
                    if (oe2.T(M0) && !M0.megagroup) {
                        TLRPC.Chat M02 = ah7.s1(this.a).M0(Long.valueOf(-dialog.id));
                        if ((!oe2.n(M02) && !M02.megagroup) || b == 2 || b == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                            String M03 = qf6.M0(2131745309, null);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = M03;
                            if (b == 3) {
                                if (oe2.P(10, M0)) {
                                    qdVar.U = qf6.M0(2131751041, null);
                                } else {
                                    qdVar.U = qf6.M0(2131751042, null);
                                }
                            } else if (b == 2) {
                                if (this.e2) {
                                    qdVar.U = qf6.M0(2131746301, null);
                                } else if (oe2.P(10, M0)) {
                                    qdVar.U = qf6.M0(2131751049, null);
                                } else {
                                    qdVar.U = qf6.M0(2131751050, null);
                                }
                            } else {
                                qdVar.U = qf6.M0(2131752406, null);
                            }
                            op8.y(null, 2131747545, alertDialog$Builder, null);
                            return;
                        }
                    }
                } else if (vh3.B(dialog.id) && b != 0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
                    String M04 = qf6.M0(2131745309, null);
                    qd qdVar2 = alertDialog$Builder2.a;
                    qdVar2.S = M04;
                    if (b == 3) {
                        qdVar2.U = qf6.M0(2131743727, null);
                    } else if (b != 0) {
                        qdVar2.U = qf6.M0(2131746890, null);
                    } else {
                        qdVar2.U = qf6.M0(2131748850, null);
                    }
                    op8.y(null, 2131747545, alertDialog$Builder2, null);
                    return;
                }
                long j = dialog.id;
                bm6 bm6Var = this.L1;
                if (bm6Var.h(j) >= 0) {
                    bm6Var.l(dialog.id);
                    this.M1.remove(dialog);
                    if (view instanceof m09) {
                        ((m09) view).x(false, true);
                    } else if (view instanceof cka) {
                        ((cka) view).b(false, true);
                    }
                    R0(1);
                } else {
                    TLRPC.User X1 = ah7.s1(this.a).X1(Long.valueOf(dialog.id));
                    TLRPC.Chat M05 = ah7.s1(this.a).M0(Long.valueOf(-dialog.id));
                    if ((mhc.w(X1) && (((l = ah7.s1(this.a).j4.l(-X1.id)) != null && !l.isEmpty()) || !ah7.s1(this.a).j4.e(-X1.id))) || (vh3.y(dialog.id) && (oe2.c0(M05) || (oe2.p0(M05) && oe2.A(this.a, M05, 24))))) {
                        this.t2 = dialog;
                        this.z1.g1(0, this.g2 - mc9Var.getPaddingTop());
                        AtomicReference atomicReference = new AtomicReference();
                        hja hjaVar = new hja(this, dialog, atomicReference, view);
                        atomicReference.set(new uu8(this, atomicReference, hjaVar, dialog, (byte) 25));
                        es7 f = es7.f(this.a);
                        int i = es7.t5;
                        f.a(hjaVar, i);
                        ArrayList l2 = ah7.s1(this.a).j4.l(-dialog.id);
                        int i2 = this.a;
                        if (l2 != null) {
                            hjaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                            return;
                        }
                        ah7.s1(i2).j4.o(-dialog.id);
                        pl.f3((Runnable) atomicReference.get(), 300L);
                        return;
                    }
                    bm6Var.k(dialog.id, dialog);
                    if (view instanceof m09) {
                        ((m09) view).x(true, true);
                    } else if (view instanceof cka) {
                        ((cka) view).b(true, true);
                    }
                    R0(2);
                    long j2 = ygc.h(this.a).n;
                    if (this.C2) {
                        sja sjaVar = this.B1;
                        bm6 bm6Var2 = sjaVar.e;
                        ArrayList arrayList = sjaVar.d;
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) bm6Var2.f(dialog.id);
                        if (dialog2 == null) {
                            sjaVar.e.k(dialog.id, dialog);
                            arrayList.add(!arrayList.isEmpty(), dialog);
                        } else if (dialog2.id != j2) {
                            arrayList.remove(dialog2);
                            arrayList.add(!arrayList.isEmpty(), dialog2);
                        }
                        sjaVar.f();
                        this.r2 = false;
                        kt4 kt4Var = this.p2;
                        kt4Var.r.setText("");
                        y0(false);
                        pl.v1(kt4Var.r);
                    }
                }
                wja wjaVar = this.D1;
                if (wjaVar != null && (vjaVar = wjaVar.I) != null) {
                    vjaVar.m(0, vjaVar.b());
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
            bm6 bm6Var = this.L1;
            int m = bm6Var.m();
            cja cjaVar = this.i1;
            eja ejaVar = this.j1;
            boolean z2 = true;
            if (i4 < m) {
                long j = bm6Var.j(i4);
                if (rj.h(getContext(), this.a, j, (cjaVar.getTag() == null || ejaVar.a.length() <= 0) ? false : false)) {
                    return;
                }
                i4++;
            } else {
                Editable text = ejaVar.getText();
                hw3 hw3Var = ejaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Y = iw6.d0(this.a).Y(charSequenceArr, true, true);
                ei2 ei2Var = this.V1;
                if (ei2Var != null && ei2Var.a.q) {
                    i = this.S1;
                } else {
                    i = -1;
                }
                ArrayList arrayList = new ArrayList();
                if (this.E1 != null) {
                    i2 = 0;
                    while (i3 < bm6Var.m()) {
                        long j2 = bm6Var.j(i3);
                        long M1 = ah7.s1(this.a).M1(j2);
                        if (M1 <= 0) {
                            M1 = vh3.j(ah7.s1(this.a).P2(j2));
                        }
                        if (cjaVar.getTag() != null && hw3Var.length() > 0 && M1 > 0) {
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
                    nja njaVar = this.N1;
                    if (njaVar != null) {
                        r9 = njaVar.e;
                    } else {
                        r9 = 0;
                    }
                    if (this.w2 != null) {
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < bm6Var.m()) {
                            long j3 = bm6Var.j(i6);
                            long M12 = ah7.s1(this.a).M1(j3);
                            if (M12 <= 0) {
                                M12 = vh3.j(ah7.s1(this.a).P2(j3));
                            }
                            int i8 = i3;
                            if (this.w2 != null && cjaVar.getTag() != null && hw3Var.length() > 0 && charSequenceArr[i8] != null && M12 > 0) {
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
                            for (int i11 = 0; i11 < bm6Var.m(); i11++) {
                                long j4 = bm6Var.j(i11);
                                long M13 = ah7.s1(this.a).M1(j4);
                                if (M13 <= 0) {
                                    M13 = vh3.j(ah7.s1(this.a).P2(j4));
                                }
                                if (cjaVar.getTag() != null && hw3Var.length() > 0 && M13 > 0) {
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
                rj.Z(this.a, arrayList, i2, new qic() {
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
                        u87 u87Var;
                        eja ejaVar2;
                        long longValue;
                        String charSequence;
                        long longValue2;
                        Long l2;
                        String[] strArr;
                        boolean z5;
                        long j6;
                        int i16;
                        Long l3;
                        u87 u87Var2;
                        bda b;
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
                        u87 u87Var3;
                        u87 u87Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        long longValue4;
                        String charSequence3;
                        long longValue5;
                        HashMap hashMap2 = (HashMap) obj;
                        zja zjaVar = zja.this;
                        String[] strArr2 = zjaVar.F1;
                        cja cjaVar2 = zjaVar.i1;
                        eja ejaVar3 = zjaVar.j1;
                        HashMap hashMap3 = zjaVar.M1;
                        Long l6 = 0L;
                        bm6 bm6Var2 = zjaVar.L1;
                        ArrayList arrayList4 = zjaVar.E1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Y;
                        boolean z8 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i18 = 0;
                            boolean z9 = false;
                            while (true) {
                                if (i18 < bm6Var2.m()) {
                                    boolean z10 = z8;
                                    long j8 = bm6Var2.j(i18);
                                    boolean B2 = ah7.s1(zjaVar.a).B2(j8);
                                    cja cjaVar3 = cjaVar2;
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
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(bm6Var2.f(j8));
                                    if (tL_forumTopic3 != null && B2) {
                                        i17 = i18;
                                        z7 = B2;
                                        j7 = vh3.n(tL_forumTopic3.from_id);
                                    } else {
                                        i17 = i18;
                                        z7 = B2;
                                        j7 = 0;
                                    }
                                    if (tL_forumTopic3 != null && !z7) {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        u87Var3 = new u87(zjaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    } else {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        u87Var3 = null;
                                    }
                                    if (u87Var3 != null) {
                                        u87Var3.p = true;
                                    }
                                    if (cjaVar3.getTag() != null && ejaVar3.a.length() > 0) {
                                        CharSequence charSequence4 = charSequenceArr2[0];
                                        if (charSequence4 == null) {
                                            charSequence3 = null;
                                        } else {
                                            charSequence3 = charSequence4.toString();
                                        }
                                        r11 = 0;
                                        u87Var4 = u87Var3;
                                        ArrayList arrayList7 = arrayList5;
                                        bda b2 = bda.b(charSequence3, j8, u87Var4, u87Var3, null, true, arrayList7, null, null, z10, 0, 0, null, false);
                                        arrayList3 = arrayList7;
                                        z10 = z10;
                                        if (l7 == null) {
                                            longValue5 = 0;
                                        } else {
                                            longValue5 = l7.longValue();
                                        }
                                        b2.Q = longValue5;
                                        b2.R = j7;
                                        dda.B(zjaVar.a).q0(b2);
                                    } else {
                                        u87Var4 = u87Var3;
                                        arrayList3 = arrayList5;
                                        r11 = 0;
                                    }
                                    dda B = dda.B(zjaVar.a);
                                    u87 u87Var5 = u87Var4;
                                    ArrayList arrayList8 = zjaVar.E1;
                                    boolean z11 = !zjaVar.z2;
                                    if (l7 == null) {
                                        longValue4 = 0;
                                    } else {
                                        longValue4 = l7.longValue();
                                    }
                                    boolean z12 = z10;
                                    int p0 = B.p0(arrayList8, j8, z11, false, z12, 0, 0, u87Var5, i13, longValue4, j7, null);
                                    if (p0 != 0) {
                                        arrayList6.add(Long.valueOf(j8));
                                    }
                                    if (bm6Var2.m() == 1) {
                                        rj.q0(p0, r11, zjaVar.W1);
                                        if (p0 != 0) {
                                            z9 = z6;
                                            tL_forumTopic = r11;
                                            break;
                                        }
                                    }
                                    i18 = i17 + 1;
                                    arrayList5 = arrayList3;
                                    z8 = z12;
                                    cjaVar2 = cjaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) bm6Var2.f(longValue6);
                                bm6Var2.l(longValue6);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!bm6Var2.i()) {
                                int size2 = arrayList2.size();
                                if (bm6Var2.m() == 1) {
                                    tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(bm6Var2.n(0));
                                } else {
                                    tL_forumTopic2 = tL_forumTopic;
                                }
                                zjaVar.G0(bm6Var2, size2, tL_forumTopic2, !z9);
                            }
                        } else {
                            boolean z13 = z8;
                            nja njaVar2 = zjaVar.N1;
                            if (njaVar2 != null) {
                                r12 = njaVar2.e;
                            } else {
                                r12 = 0;
                            }
                            if (zjaVar.w2 != null) {
                                int i20 = 0;
                                boolean z14 = false;
                                while (i20 < bm6Var2.m()) {
                                    long j9 = bm6Var2.j(i20);
                                    boolean B22 = ah7.s1(zjaVar.a).B2(j9);
                                    if (hashMap2 == null) {
                                        l2 = l6;
                                    } else {
                                        l2 = (Long) hashMap2.get(Long.valueOf(j9));
                                    }
                                    if (l2 != null && l2.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(bm6Var2.f(j9));
                                    if (tL_forumTopic4 != null && B22) {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = vh3.n(tL_forumTopic4.from_id);
                                    } else {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = 0;
                                    }
                                    if (tL_forumTopic4 != null && !B22) {
                                        i16 = i20;
                                        l3 = l2;
                                        u87Var2 = new u87(zjaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    } else {
                                        i16 = i20;
                                        l3 = l2;
                                        u87Var2 = null;
                                    }
                                    if (zjaVar.w2 == null) {
                                        if (cjaVar2.getTag() != null && ejaVar3.a.length() > 0) {
                                            CharSequence charSequence5 = charSequenceArr3[0];
                                            if (charSequence5 == null) {
                                                charSequence2 = null;
                                            } else {
                                                charSequence2 = charSequence5.toString();
                                            }
                                            boolean z15 = z13;
                                            b = bda.b(charSequence2, j9, u87Var2, u87Var2, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                            z13 = z15;
                                        } else {
                                            b = bda.b(strArr[r12], j9, u87Var2, u87Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        }
                                    } else {
                                        if (cjaVar2.getTag() != null && ejaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            u87 u87Var6 = u87Var2;
                                            u87Var2 = u87Var6;
                                            dda.B(zjaVar.a).q0(bda.b(charSequenceArr3[0].toString(), j9, null, u87Var6, null, true, null, null, null, z13, 0, 0, null, false));
                                        }
                                        b = bda.b(null, j9, u87Var2, u87Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        b.I = zjaVar.w2;
                                    }
                                    if (l3 == null) {
                                        longValue3 = 0;
                                    } else {
                                        longValue3 = l3.longValue();
                                    }
                                    b.Q = longValue3;
                                    b.R = j6;
                                    dda.B(zjaVar.a).q0(b);
                                    i20 = i16 + 1;
                                    z14 = z5;
                                    strArr2 = strArr;
                                }
                                z3 = z14;
                            } else if (strArr2[r12] != null) {
                                int i21 = 0;
                                boolean z16 = false;
                                while (i21 < bm6Var2.m()) {
                                    long j10 = bm6Var2.j(i21);
                                    boolean B23 = ah7.s1(zjaVar.a).B2(j10);
                                    if (hashMap2 == null) {
                                        l = l6;
                                    } else {
                                        l = (Long) hashMap2.get(Long.valueOf(j10));
                                    }
                                    if (l != null && l.longValue() > 0) {
                                        z16 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic5 = (TLRPC.TL_forumTopic) hashMap3.get(bm6Var2.f(j10));
                                    if (tL_forumTopic5 != null && B23) {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = vh3.n(tL_forumTopic5.from_id);
                                    } else {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = 0;
                                    }
                                    if (tL_forumTopic5 != null && !B23) {
                                        z4 = z16;
                                        c = 0;
                                        u87Var = new u87(zjaVar.a, tL_forumTopic5.topicStartMessage, false, false);
                                    } else {
                                        z4 = z16;
                                        c = 0;
                                        u87Var = null;
                                    }
                                    if (cjaVar2.getTag() != null && ejaVar3.a.length() > 0) {
                                        CharSequence charSequence6 = charSequenceArr3[c];
                                        if (charSequence6 == null) {
                                            charSequence = null;
                                        } else {
                                            charSequence = charSequence6.toString();
                                        }
                                        boolean z17 = z13;
                                        bda b3 = bda.b(charSequence, j10, u87Var, u87Var, null, true, arrayList5, null, null, z17, 0, 0, null, false);
                                        z13 = z17;
                                        if (l == null) {
                                            ejaVar2 = ejaVar3;
                                            longValue2 = 0;
                                        } else {
                                            ejaVar2 = ejaVar3;
                                            longValue2 = l.longValue();
                                        }
                                        b3.Q = longValue2;
                                        b3.R = j5;
                                        dda.B(zjaVar.a).q0(b3);
                                    } else {
                                        ejaVar2 = ejaVar3;
                                    }
                                    u87 u87Var7 = u87Var;
                                    bda b4 = bda.b(strArr2[r12], j10, u87Var7, u87Var7, null, true, null, null, null, z13, 0, 0, null, false);
                                    if (l == null) {
                                        longValue = 0;
                                    } else {
                                        longValue = l.longValue();
                                    }
                                    b4.Q = longValue;
                                    b4.R = j5;
                                    dda.B(zjaVar.a).q0(b4);
                                    i21 = i15 + 1;
                                    z16 = z4;
                                    ejaVar3 = ejaVar2;
                                    hashMap2 = hashMap;
                                }
                                z3 = z16;
                            } else {
                                i14 = 0;
                                z3 = false;
                                zjaVar.G0(bm6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(bm6Var2.n(i14)), !z3);
                            }
                            i14 = 0;
                            zjaVar.G0(bm6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(bm6Var2.n(i14)), !z3);
                        }
                        pja pjaVar = zjaVar.j2;
                        if (pjaVar != null) {
                            pjaVar.u();
                        }
                        zjaVar.dismiss();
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
        cja cjaVar = this.i1;
        if (cjaVar.getTag() != null) {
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
        cjaVar.setTag(num);
        eja ejaVar = this.j1;
        if (ejaVar.getEditText().isFocused()) {
            pl.v1(ejaVar.getEditText());
        }
        ejaVar.m(true);
        FrameLayout frameLayout = this.T1;
        cja cjaVar2 = this.l1;
        FrameLayout frameLayout2 = this.m1;
        if (z) {
            cjaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            cjaVar2.setVisibility(0);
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
            WeakHashMap weakHashMap = knc.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.t1;
        if (linearLayout != null) {
            if (!z) {
                i2 = 1;
            }
            WeakHashMap weakHashMap2 = knc.a;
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
        arrayList.add(ObjectAnimator.ofFloat(cjaVar, property, f));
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
        arrayList.add(ObjectAnimator.ofFloat(cjaVar2, property2, f2));
        Property property3 = View.SCALE_Y;
        if (z) {
            f8 = 1.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(cjaVar2, property3, f8));
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(cjaVar2, property, f3));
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
                f6 = pl.M(f4);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, property4, f6));
        }
        this.u1.playTogether(arrayList);
        this.u1.setInterpolator(new DecelerateInterpolator());
        this.u1.setDuration(180L);
        this.u1.addListener(new jja(this, z, (byte) 1));
        this.u1.start();
    }

    public final void N0(long j, View view) {
        String str;
        u31 K;
        int i = -this.y2;
        this.y2 = i;
        pl.C3(i, view, null);
        wx0.APP_ERROR.a();
        if (j >= 0) {
            str = mhc.r(ah7.s1(this.a).X1(Long.valueOf(j)));
        } else {
            str = "";
        }
        boolean N3 = ah7.s1(this.a).N3();
        stb stbVar = this.H0;
        FrameLayout frameLayout = this.r1;
        if (N3) {
            K = new c41(frameLayout, stbVar).Q(2131624213, 36, pl.U2(qf6.a0(null, null, 2131743399, str)));
        } else {
            K = new c41(frameLayout, stbVar).K(2131624213, pl.U2(qf6.a0(null, null, 2131743399, str)), qf6.M0(2131743398, null), new uia(this, (byte) 1));
        }
        K.j();
    }

    public final void O0() {
        hb hbVar;
        cja cjaVar = this.i1;
        if (cjaVar == null) {
            return;
        }
        eja ejaVar = this.j1;
        if (ejaVar != null && ejaVar.o()) {
            ejaVar.getEmojiPaddingShown();
        } else {
            lja ljaVar = this.u2;
            if (ljaVar != null && (hbVar = ljaVar.I) != null && !hbVar.f) {
                Typeface typeface = pl.a;
            }
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.T1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + pl.M(48.0f);
        }
        FrameLayout frameLayout2 = this.m1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        cjaVar.setTranslationY(f2);
        this.l1.setTranslationY(f2);
    }

    public final void P0() {
        zia ziaVar;
        int i;
        int i2;
        if (!this.i2) {
            boolean z = this.C2;
            zia ziaVar2 = this.w1;
            zia ziaVar3 = this.x1;
            if (z) {
                ziaVar = ziaVar3;
            } else {
                ziaVar = ziaVar2;
            }
            if (ziaVar.getChildCount() > 0) {
                View childAt = ziaVar.getChildAt(0);
                for (int i3 = 0; i3 < ziaVar.getChildCount(); i3++) {
                    if (ziaVar.getChildAt(i3).getTop() < childAt.getTop()) {
                        childAt = ziaVar.getChildAt(i3);
                    }
                }
                wb9 wb9Var = (wb9) ziaVar.H(childAt);
                int top = childAt.getTop() - pl.M(8.0f);
                if (top > 0 && wb9Var != null && wb9Var.b() == 0) {
                    i = top;
                } else {
                    i = 0;
                }
                if (top >= 0 && wb9Var != null && wb9Var.b() == 0) {
                    this.B2 = childAt.getTop();
                    I0(false);
                } else {
                    this.B2 = Integer.MAX_VALUE;
                    I0(true);
                    top = i;
                }
                mc9 mc9Var = this.v1;
                if (mc9Var.getVisibility() == 0) {
                    if (mc9Var.getChildCount() > 0) {
                        View childAt2 = mc9Var.getChildAt(0);
                        for (int i4 = 0; i4 < mc9Var.getChildCount(); i4++) {
                            if (mc9Var.getChildAt(i4).getTop() < childAt2.getTop()) {
                                childAt2 = mc9Var.getChildAt(i4);
                            }
                        }
                        wb9 wb9Var2 = (wb9) mc9Var.H(childAt2);
                        int top2 = childAt2.getTop() - pl.M(8.0f);
                        if (top2 > 0 && wb9Var2 != null && wb9Var2.b() == 0) {
                            i2 = top2;
                        } else {
                            i2 = 0;
                        }
                        if (top2 >= 0 && wb9Var2 != null && wb9Var2.b() == 0) {
                            this.B2 = childAt2.getTop();
                            I0(false);
                        } else {
                            this.B2 = Integer.MAX_VALUE;
                            I0(true);
                            top2 = i2;
                        }
                        top = pl.W1(mc9Var.getAlpha(), top, top2);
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
                    ziaVar2.setTopGlowOffset(i6);
                    int i7 = (int) (this.k2 + f);
                    this.g2 = i7;
                    ziaVar3.setTopGlowOffset(i7);
                    int i8 = (int) (f + this.k2);
                    this.g2 = i8;
                    mc9Var.setTopGlowOffset(i8);
                    this.h1.setTranslationY(this.g2 + this.k2);
                    this.H1.setTranslationY(this.g2 + this.k2);
                    this.b.invalidate();
                }
            }
        }
    }

    public final void Q0() {
        ura uraVar = this.q1;
        if (uraVar != null) {
            String D0 = D0();
            if (D0.startsWith("https://")) {
                D0 = D0.substring(8);
            } else if (D0.startsWith("http://")) {
                D0 = D0.substring(7);
            }
            uraVar.l(D0, false);
        }
    }

    public final void R0(int i) {
        int size;
        boolean z;
        boolean z2;
        bm6 bm6Var = this.L1;
        if (bm6Var.m() == 0) {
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
        eja ejaVar = this.j1;
        if (tag != null && ejaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < bm6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) bm6Var.n(i2)).id;
            long M1 = ah7.s1(this.a).M1(j2);
            if (M1 <= 0) {
                M1 = vh3.j(ah7.s1(this.a).P2(j2));
            }
            j += M1;
        }
        int max = Math.max(1, bm6Var.m());
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        ck3 ck3Var = this.k1;
        ck3Var.g(max, z);
        if (i != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ck3Var.i(size, j, z2);
        M0(true);
        ejaVar.setPadding(0, 0, Math.max(pl.M(84.0f), ck3Var.l()), 0);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.r;
        if (i == i3) {
            sja sjaVar = this.B1;
            if (sjaVar != null) {
                sjaVar.E();
            }
            es7.f(this.a).n(this, i3);
        }
    }

    @Override
    public final void dismiss() {
        eja ejaVar = this.j1;
        if (ejaVar != null) {
            pl.v1(ejaVar.getEditText());
        }
        this.P1 = false;
        super.dismiss();
        es7.f(this.a).n(this, es7.r);
    }

    @Override
    public final void l0() {
        boolean z;
        try {
            super.l0();
            z25 z25Var = this.G2;
            if (z25Var != null) {
                z25Var.a(wtb.v0(wtb.d6, this.H0));
            }
            cy0 cy0Var = this.c;
            if (cy0Var != null) {
                if (pl.B(wtb.v0(wtb.h5, this.H0)) > 0.721f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.O2) {
                    this.O2 = z;
                    pl.l3(cy0Var, z);
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.t2 != null) {
            z0();
            return;
        }
        eja ejaVar = this.j1;
        if (ejaVar != null && ejaVar.e) {
            ejaVar.m(true);
        } else {
            super.onBackPressed();
        }
    }

    public final void y0(boolean z) {
        kt4 kt4Var = this.p2;
        l7 l7Var = kt4Var.r;
        l7 l7Var2 = kt4Var.r;
        boolean isEmpty = TextUtils.isEmpty(l7Var.getText());
        zia ziaVar = this.w1;
        zia ziaVar2 = this.x1;
        boolean z2 = true;
        if (isEmpty && ((!this.d || !l7Var2.hasFocus()) && !this.D2)) {
            if (this.t2 == null) {
                pl.V3(ziaVar, true, 0.98f, true, true);
                pl.T3(ziaVar2, false);
            }
            z2 = false;
        } else {
            this.r2 = true;
            if (this.t2 == null) {
                pl.V3(ziaVar, false, 0.98f, true, true);
                pl.T3(ziaVar2, true);
            }
        }
        if (this.C2 == z2 && !z) {
            return;
        }
        this.C2 = z2;
        wja wjaVar = this.D1;
        wjaVar.f();
        this.B1.f();
        boolean z3 = this.C2;
        int i = this.B2;
        if (z3) {
            if (i == Integer.MAX_VALUE) {
                ((w86) ziaVar2.getLayoutManager()).g1(0, -ziaVar2.getPaddingTop());
            } else {
                ((w86) ziaVar2.getLayoutManager()).g1(0, this.B2 - ziaVar2.getPaddingTop());
            }
            wjaVar.E(l7Var2.getText().toString());
            return;
        }
        n95 n95Var = this.y1;
        if (i == Integer.MAX_VALUE) {
            n95Var.g1(0, 0);
        } else {
            n95Var.g1(0, 0);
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
            cka ckaVar = null;
            this.t2 = null;
            for (int i = 0; i < E0().getChildCount(); i++) {
                View childAt = E0().getChildAt(i);
                if ((childAt instanceof cka) && ((cka) childAt).getCurrentDialog() == dialog.id) {
                    ckaVar = childAt;
                }
            }
            if (ckaVar == null) {
                return;
            }
            nva nvaVar = this.s2;
            if (nvaVar != null) {
                nvaVar.d();
            }
            E0().setVisibility(0);
            kt4 kt4Var = this.p2;
            kt4Var.setVisibility(0);
            l7 l7Var = kt4Var.r;
            if (this.C2 || this.D2) {
                this.u2.I.v = true;
                l7Var.requestFocus();
                pl.G3(l7Var);
            }
            int[] iArr = new int[2];
            nva nvaVar2 = new nva(new qn4(1000.0f));
            ova ovaVar = new ova(0.0f);
            cw1 cw1Var = this.W1;
            if (cw1Var != null && cw1Var.b) {
                f = 10.0f;
            } else {
                f = 800.0f;
            }
            ovaVar.b(f);
            ovaVar.a(1.0f);
            nvaVar2.m = ovaVar;
            this.s2 = nvaVar2;
            nvaVar2.b(new ria(this, ckaVar, iArr, (byte) 0));
            this.s2.a(new gx0(this, (byte) 11));
            this.s2.h();
        }
    }

    public void H0(View view) {
    }

    public void G0(bm6 bm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public zja(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public zja(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, stb stbVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, stbVar);
    }
}
