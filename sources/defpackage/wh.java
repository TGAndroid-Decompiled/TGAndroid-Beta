package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ProfileActivity;
public final class wh implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public wh(s90 s90Var, Context context, int i, krd krdVar, r90 r90Var) {
        this.a = (byte) 3;
        this.c = s90Var;
        this.d = context;
        this.e = krdVar;
        this.b = r90Var;
    }

    @Override
    public final void onClick(View view) {
        FrameLayout frameLayout;
        float f;
        boolean z;
        TL_stars.SavedStarGift savedStarGift;
        float f2;
        int i = -1;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                ic9 ic9Var = (ic9) this.e;
                ic9Var.a.v0(((nk) this.c).getValue() + 1, (((ok) this.d).getValue() + 1) * 60, ic9Var.b);
                ((d01) ((mgf) this.b).b).z0.run();
                return;
            case 1:
                ((bl) this.e).D(((int[]) this.c)[((kk) this.d).getValue()], 0, true);
                ((d01) ((mgf) this.b).b).z0.run();
                return;
            case 2:
                ((bl) this.e).D(((int[]) this.c)[((qk) this.d).getValue()] * 60, 0, true);
                ((d01) ((mgf) this.b).b).z0.run();
                return;
            case 3:
                ((s90) this.c).m();
                dl.k((Context) this.d, (krd) this.e, new l0((r90) this.b, (byte) 28));
                return;
            case 4:
                ((rx1) this.d).ja((vh7) this.e, false, false);
                g31.t(((hr0) this.c).getContext(), Uri.parse((String) this.b), true, false, false, null, null, false, kq7.w1(mfe.w0).r4.R2.f, false, false);
                return;
            case 5:
                String[] strArr = (String[]) this.c;
                ArrayList arrayList = (ArrayList) this.e;
                z71 z71Var = (z71) this.b;
                strArr[0] = ((ew0) this.d).a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    dw0 dw0Var = (dw0) obj;
                    dw0Var.b.a(TextUtils.equals(dw0Var.a, strArr[0]), true);
                }
                if (strArr[0] == null) {
                    z2 = false;
                }
                z71Var.setEnabled(z2);
                return;
            case 6:
                boolean[] zArr = (boolean[]) this.c;
                yw0 yw0Var = (yw0) this.d;
                String[] strArr2 = (String[]) this.e;
                d01 d01Var = (d01) this.b;
                if (!zArr[0]) {
                    zArr[0] = true;
                    yw0Var.a(strArr2[0]);
                }
                d01Var.dismiss();
                return;
            case 7:
                y66 I = y66.I(((d01) this.c).c, (krd) this.d, (ImageView) this.e);
                I.b(2131231855, qo6.M0(2131749119, null), (pv) this.b, false);
                I.q0 = true;
                I.d0(0.0f, -an.M(6.0f));
                I.s = (short) 0;
                I.c0();
                return;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                wi7 wi7Var = (wi7) this.e;
                vj7 vj7Var = (vj7) this.b;
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView.F8 = !chatActivityEnterView.F8;
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    ((vh7) arrayList2.get(i3)).k.invert_media = chatActivityEnterView.F8;
                }
                wi7Var.a(!chatActivityEnterView.F8, true);
                if (!arrayList2.isEmpty()) {
                    vj7Var.d((vh7) arrayList2.get(0));
                }
                vj7Var.n(!chatActivityEnterView.F8);
                return;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                qh7 qh7Var = (qh7) this.d;
                vh7 vh7Var = (vh7) this.e;
                vj7 vj7Var2 = (vj7) this.b;
                float f4 = ChatActivityEnterView.s9;
                if (qh7Var != null) {
                    ArrayList arrayList3 = qh7Var.d;
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        ((vh7) obj2).k.invert_media = chatActivityEnterView2.F8;
                    }
                    qh7Var.a();
                } else {
                    vh7Var.k.invert_media = chatActivityEnterView2.F8;
                }
                chatActivityEnterView2.x0();
                vj7Var2.f(true);
                chatActivityEnterView2.F8 = false;
                return;
            case 10:
                t42 t42Var = (t42) this.c;
                Context context = (Context) this.d;
                c8 c8Var = (c8) this.e;
                krd krdVar = (krd) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t42Var.s1;
                if (chatAttachAlertPhotoLayout != null) {
                    wib.s1(context, chatAttachAlertPhotoLayout.getStarsPrice(), true, new vi2(t42Var, c8Var, (byte) 10), krdVar);
                    return;
                }
                return;
            case 11:
                final ji6 ji6Var = (ji6) this.c;
                d01 d01Var2 = (d01) this.d;
                e eVar = (e) this.e;
                Context context2 = (Context) this.b;
                float[] fArr = ji6Var.M;
                FrameLayout frameLayout2 = ji6Var.n;
                ImageView imageView = ji6Var.d;
                if (ji6Var.s == null) {
                    if (d01Var2 == null && eVar != null && eVar.getSimpleActionBar() != null) {
                        y66 K = y66.K(eVar, imageView);
                        if (!ji6Var.y && ji6Var.K) {
                            z = true;
                        } else {
                            z = false;
                        }
                        K.l(2131232131, qo6.M0(2131751258, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                ji6 ji6Var2 = ji6Var;
                                switch (b) {
                                    case 0:
                                        ji6Var2.r.a();
                                        return;
                                    case 1:
                                        ji6Var2.g();
                                        return;
                                    default:
                                        ji6Var2.d();
                                        return;
                                }
                            }
                        }, z);
                        K.b(2131232335, qo6.M0(2131750352, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                ji6 ji6Var2 = ji6Var;
                                switch (b) {
                                    case 0:
                                        ji6Var2.r.a();
                                        return;
                                    case 1:
                                        ji6Var2.g();
                                        return;
                                    default:
                                        ji6Var2.d();
                                        return;
                                }
                            }
                        }, false);
                        K.m(2131232123, new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                ji6 ji6Var2 = ji6Var;
                                switch (b) {
                                    case 0:
                                        ji6Var2.r.a();
                                        return;
                                    case 1:
                                        ji6Var2.g();
                                        return;
                                    default:
                                        ji6Var2.d();
                                        return;
                                }
                            }
                        }, qo6.M0(2131745584, null), !ji6Var.J, true);
                        K.Y(5);
                        eVar.showSimpleMenu(imageView, K, true, -an.M(8.0f), an.M(8.0f));
                        return;
                    }
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                    if (!ji6Var.y && ji6Var.K) {
                        c8 c8Var2 = new c8(context2, true, false);
                        c8Var2.k(qo6.M0(2131751258, null), 2131232131, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, tzg.o(-1, 48));
                        c8Var2.setOnClickListener(new bi6(ji6Var, (byte) 0));
                    }
                    c8 c8Var3 = new c8(context2, true, false);
                    c8Var3.k(qo6.M0(2131750352, null), 2131232335, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, tzg.o(-1, 48));
                    c8Var3.setOnClickListener(new bi6(ji6Var, (byte) 1));
                    if (!ji6Var.J) {
                        c8 c8Var4 = new c8(context2, false, true);
                        c8Var4.k(qo6.M0(2131745584, null), 2131232123, null);
                        int i5 = ord.j7;
                        c8Var4.d(ord.v0(null, i5, false), ord.v0(null, i5, false));
                        c8Var4.setOnClickListener(new bi6(ji6Var, (byte) 2));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var4, tzg.o(-1, 48));
                    }
                    if (d01Var2 == null) {
                        frameLayout = eVar.getParentLayout().getOverlayContainerView();
                    } else {
                        frameLayout = d01Var2.c;
                    }
                    if (frameLayout != null) {
                        ji6.a(frameLayout2, frameLayout, fArr);
                        float f5 = fArr[1];
                        ya1 ya1Var = new ya1(ji6Var, context2, frameLayout, (byte) 11);
                        jb jbVar = new jb(ya1Var, (byte) 5);
                        frameLayout.getViewTreeObserver().addOnPreDrawListener(jbVar);
                        frameLayout.addView(ya1Var, tzg.c(-1.0f, -1));
                        ya1Var.setAlpha(0.0f);
                        ya1Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredHeight(), 0));
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        ji6Var.s = o8Var;
                        o8Var.setOnDismissListener(new mm4(ji6Var, ya1Var, frameLayout, jbVar, (byte) 1));
                        ji6Var.s.setOutsideTouchable(true);
                        ji6Var.s.setFocusable(true);
                        ji6Var.s.setBackgroundDrawable(new ColorDrawable(0));
                        ji6Var.s.setAnimationStyle(2131755192);
                        ji6Var.s.setInputMethodMode(2);
                        ji6Var.s.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new ci6(ji6Var, (byte) 0));
                        if (an.S1()) {
                            f5 += frameLayout.getPaddingTop();
                            f = 0.0f - frameLayout.getPaddingLeft();
                        } else {
                            f = 0.0f;
                        }
                        ji6Var.s.showAtLocation(frameLayout, 0, (int) (frameLayout.getX() + ((frameLayout.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - an.M(16.0f)) + f), (int) (frameLayout.getY() + f5 + frameLayout2.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                hu6 hu6Var = (hu6) this.c;
                String str = (String) this.d;
                String str2 = (String) this.e;
                String str3 = (String) this.b;
                y66 K2 = y66.K(hu6Var.w, hu6Var.a);
                K2.b(2131232197, qo6.M0(2131745035, null), new oi5((Object) hu6Var, str, (Serializable) str2, (Object) str3, (byte) 18), false);
                K2.Y(5);
                K2.c0();
                return;
            case 13:
                String str4 = (String) this.c;
                HashSet hashSet = (HashSet) this.e;
                roa roaVar = (roa) this.b;
                if (!TextUtils.equals(str4, (String) this.d)) {
                    if (!hashSet.remove(str4)) {
                        hashSet.add(str4);
                    }
                    roaVar.run();
                    return;
                }
                return;
            case 14:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                ewb ewbVar = (ewb) this.e;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                fn8 fn8Var = ((an8) this.c).x;
                an8 an8Var = fn8Var.X0;
                if (an8Var != null) {
                    an8Var.a();
                }
                storyItem.dialogId = fn8Var.f1;
                storyItem.messageId = storyItem.id;
                vh7 vh7Var2 = new vh7(fn8Var.g2, storyItem);
                vh7Var2.s0(false);
                ewbVar.L(new gk7(chat.id, vh7Var2, false));
                return;
            case 15:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) this.c).g3((TLRPC.EmojiStatus) this.d, (TLRPC.User) this.e, (dv1) this.b);
                return;
            case 16:
                nb9 nb9Var = (nb9) this.c;
                jgb jgbVar = (jgb) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.e;
                ihe iheVar = (ihe) this.b;
                ArrayList i6 = jgbVar.i();
                int i7 = 0;
                while (true) {
                    if (i7 < i6.size()) {
                        if (((TL_stars.SavedStarGift) i6.get(i7)).gift.id == nb9Var.k1) {
                            savedStarGift = (TL_stars.SavedStarGift) i6.get(i7);
                            i = i7;
                        } else {
                            i7++;
                        }
                    } else {
                        savedStarGift = null;
                    }
                }
                if (savedStarGift != null) {
                    savedStarGift.pinned_to_top = false;
                    i6.set(i, savedStarGift2);
                    savedStarGift2.pinned_to_top = true;
                    ArrayList arrayList4 = jgbVar.l;
                    arrayList4.removeAll(i6);
                    if (jgbVar.e && !jgbVar.c) {
                        Collections.sort(arrayList4, new rfa((byte) 12));
                    }
                    arrayList4.addAll(0, i6);
                    e38.f(jgbVar.a).k(237, Long.valueOf(jgbVar.b), jgbVar);
                    jgbVar.q();
                    nb9Var.dismiss();
                    ((x51) iheVar.run()).I(2131624071, qo6.a0(null, null, 2131749908, geb.s1(savedStarGift2.gift)), qo6.a0(null, null, 2131749909, geb.s1(savedStarGift.gift))).j();
                    return;
                }
                return;
            case 17:
                y66 J = y66.J(((zp5) this.c).c, (krd) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(an.M(12.0f), an.M(-32.0f));
                ((x0) this.d).a(J);
                return;
            case 18:
                ((VideoAds) this.c).lambda$show$7((y66) this.d, (TLRPC.TL_sponsoredMessage) this.e, (Context) this.b, view);
                return;
            case 19:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (krd) this.d, (Activity) this.c);
                alertDialog$Builder.a.V = qo6.M0(2131742581, null);
                alertDialog$Builder.a.X = qo6.M0(2131742582, null);
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                alertDialog$Builder.j(qo6.M0(2131751521, null), new ire((lse) this.e, (d01) this.b, (byte) 2));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 20:
                z71 z71Var2 = (z71) this.c;
                z71Var2.setLoading(true);
                ((qhe) this.d).a(new ewe(z71Var2, (d01) this.e, (krd) this.b, (byte) 1));
                return;
            case 21:
                j0f j0fVar = (j0f) this.c;
                krd krdVar2 = (krd) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                krd krdVar3 = j0fVar.a;
                if (!TextUtils.isEmpty(j0fVar.s) && j0fVar.r != null) {
                    df[] dfVarArr = new df[1];
                    LinearLayout linearLayout = new LinearLayout(j0fVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
                    TLRPC.User user = j0fVar.r;
                    if (user != null) {
                        String l = zfe.l(user);
                        f2 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(j0fVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
                        vg0 vg0Var = new vg0(j0fVar.getContext());
                        vg0Var.setRoundRadius(an.M(15.0f));
                        je0 je0Var = new je0((krd) null);
                        je0Var.q(j0fVar.r);
                        vg0Var.g(j0fVar.r, je0Var);
                        linearLayout2.addView(vg0Var, tzg.r(30, 30, 16));
                        TextView textView = new TextView(j0fVar.getContext());
                        int i8 = ord.A6;
                        qsd.X(textView, i8, krdVar2);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(qo6.a0(null, null, 2131742310, l));
                        textView.setTypeface(an.o());
                        textView.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
                        linearLayout2.addView(textView, tzg.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, tzg.r(-1, -2, 55));
                        pj6 pj6Var = new pj6(j0fVar.getContext(), null);
                        qsd.X(pj6Var, i8, krdVar2);
                        qsd.G(pj6Var, ord.Rc, krdVar2);
                        pj6Var.setTextSize(1, 16.0f);
                        pj6Var.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
                        pj6Var.setText(an.S2(qo6.a0(null, null, 2131742643, zfe.r(j0fVar.r)), -1, 0, new lse(dfVarArr, runnable, (byte) 24), null));
                        linearLayout.addView(pj6Var, tzg.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f2 = 4.0f;
                    }
                    FrameLayout frameLayout3 = new FrameLayout(j0fVar.getContext());
                    frameLayout3.setPadding(an.M(f2), 0, an.M(f2), 0);
                    TextView textView2 = new TextView(j0fVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    qsd.X(textView2, ord.A6, krdVar2);
                    textView2.setText(yze.i0(j0fVar.s));
                    textView2.setPadding(an.M(10.0f), an.M(12.0f), an.M(10.0f), an.M(12.0f));
                    textView2.setTypeface(an.r1("fonts/rmono.ttf"));
                    int i9 = ord.U6;
                    int u0 = ord.u0(i9, krdVar3);
                    int u02 = ord.u0(i9, krdVar3);
                    int i10 = ord.c6;
                    e4a X = ord.X(u0, ord.s(u02, ord.u0(i10, krdVar3)), 10, 10);
                    msd M = qsd.M(i9);
                    msd p = qsd.p(i9, i10);
                    textView2.setBackground(X);
                    qsd.j(textView2, X, M, p, krdVar2);
                    textView2.setGravity(17);
                    frameLayout3.addView(textView2, tzg.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout3, tzg.t(-1, -2, 55, 0, 14, 0, 0));
                    m6h.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new l75(j0fVar, dfVarArr, runnable2, (byte) 28));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, krdVar2, j0fVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(qo6.M0(2131747396, null), null);
                    dfVarArr[0] = alertDialog$Builder2.o();
                    return;
                }
                return;
            default:
                z71 z71Var3 = (z71) this.c;
                xze xzeVar = (xze) this.d;
                lz7 lz7Var = (lz7) this.e;
                krd krdVar4 = (krd) this.b;
                if (!z71Var3.U) {
                    z71Var3.setLoading(true);
                    xzeVar.a(new mn7(z71Var3, lz7Var, krdVar4, (byte) 23));
                    return;
                }
                return;
        }
    }

    public wh(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }
}
