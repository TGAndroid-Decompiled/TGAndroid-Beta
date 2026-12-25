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
public final class xh implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public xh(u90 u90Var, Context context, int i, z6c z6cVar, t90 t90Var) {
        this.a = (byte) 3;
        this.c = u90Var;
        this.d = context;
        this.e = z6cVar;
        this.b = t90Var;
    }

    @Override
    public final void onClick(View view) {
        FrameLayout frameLayout;
        float f;
        boolean z;
        TL_stars.SavedStarGift savedStarGift;
        int i;
        float f2;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                nb9 nb9Var = (nb9) this.e;
                nb9Var.a.v0(((ok) this.c).getValue() + 1, (((pk) this.d).getValue() + 1) * 60, nb9Var.b);
                ((h01) ((wvd) this.b).b).z0.run();
                return;
            case 1:
                ((cl) this.e).B(((int[]) this.c)[((lk) this.d).getValue()], 0, true);
                ((h01) ((wvd) this.b).b).z0.run();
                return;
            case 2:
                ((cl) this.e).B(((int[]) this.c)[((rk) this.d).getValue()] * 60, 0, true);
                ((h01) ((wvd) this.b).b).z0.run();
                return;
            case 3:
                ((u90) this.c).m();
                el.k((Context) this.d, (z6c) this.e, new l0((t90) this.b, (byte) 28));
                return;
            case 4:
                ((wx1) this.d).ga((qh7) this.e, false, false);
                k31.t(((lr0) this.c).getContext(), Uri.parse((String) this.b), true, false, false, null, null, false, cq7.w1(yuc.w0).r4.P2.f, false, false);
                return;
            case 5:
                String[] strArr = (String[]) this.c;
                ArrayList arrayList = (ArrayList) this.e;
                d81 d81Var = (d81) this.b;
                strArr[0] = ((iw0) this.d).a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    hw0 hw0Var = (hw0) obj;
                    hw0Var.b.a(TextUtils.equals(hw0Var.a, strArr[0]), true);
                }
                if (strArr[0] != null) {
                    z2 = true;
                }
                d81Var.setEnabled(z2);
                return;
            case 6:
                boolean[] zArr = (boolean[]) this.c;
                cx0 cx0Var = (cx0) this.d;
                String[] strArr2 = (String[]) this.e;
                h01 h01Var = (h01) this.b;
                if (!zArr[0]) {
                    zArr[0] = true;
                    cx0Var.a(strArr2[0]);
                }
                h01Var.dismiss();
                return;
            case 7:
                d76 I = d76.I(((h01) this.c).c, (z6c) this.d, (ImageView) this.e);
                I.b(2131231855, uo6.M0(2131749119, null), (rv) this.b, false);
                I.q0 = true;
                I.d0(0.0f, -cn.M(6.0f));
                I.s = (short) 0;
                I.c0();
                return;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ri7 ri7Var = (ri7) this.e;
                qj7 qj7Var = (qj7) this.b;
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView.F8 = !chatActivityEnterView.F8;
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    ((qh7) arrayList2.get(i3)).k.invert_media = chatActivityEnterView.F8;
                }
                ri7Var.a(!chatActivityEnterView.F8, true);
                if (!arrayList2.isEmpty()) {
                    qj7Var.d((qh7) arrayList2.get(0));
                }
                qj7Var.n(!chatActivityEnterView.F8);
                return;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                lh7 lh7Var = (lh7) this.d;
                qh7 qh7Var = (qh7) this.e;
                qj7 qj7Var2 = (qj7) this.b;
                float f4 = ChatActivityEnterView.s9;
                if (lh7Var != null) {
                    ArrayList arrayList3 = lh7Var.d;
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        ((qh7) obj2).k.invert_media = chatActivityEnterView2.F8;
                    }
                    lh7Var.a();
                } else {
                    qh7Var.k.invert_media = chatActivityEnterView2.F8;
                }
                chatActivityEnterView2.x0();
                qj7Var2.f(true);
                chatActivityEnterView2.F8 = false;
                return;
            case 10:
                y42 y42Var = (y42) this.c;
                Context context = (Context) this.d;
                c8 c8Var = (c8) this.e;
                z6c z6cVar = (z6c) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y42Var.s1;
                if (chatAttachAlertPhotoLayout != null) {
                    eib.s1(context, chatAttachAlertPhotoLayout.getStarsPrice(), true, new cj2(y42Var, c8Var, (byte) 10), z6cVar);
                    return;
                }
                return;
            case 11:
                final ni6 ni6Var = (ni6) this.c;
                h01 h01Var2 = (h01) this.d;
                e eVar = (e) this.e;
                Context context2 = (Context) this.b;
                float[] fArr = ni6Var.M;
                FrameLayout frameLayout2 = ni6Var.n;
                ImageView imageView = ni6Var.d;
                if (ni6Var.s == null) {
                    if (h01Var2 == null && eVar != null && eVar.getSimpleActionBar() != null) {
                        d76 K = d76.K(eVar, imageView);
                        if (!ni6Var.y && ni6Var.K) {
                            z = true;
                        } else {
                            z = false;
                        }
                        K.l(2131232131, uo6.M0(2131751258, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                ni6 ni6Var2 = ni6Var;
                                switch (b) {
                                    case 0:
                                        ni6Var2.r.a();
                                        return;
                                    case 1:
                                        ni6Var2.g();
                                        return;
                                    default:
                                        ni6Var2.d();
                                        return;
                                }
                            }
                        }, z);
                        K.b(2131232335, uo6.M0(2131750352, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                ni6 ni6Var2 = ni6Var;
                                switch (b) {
                                    case 0:
                                        ni6Var2.r.a();
                                        return;
                                    case 1:
                                        ni6Var2.g();
                                        return;
                                    default:
                                        ni6Var2.d();
                                        return;
                                }
                            }
                        }, false);
                        K.m(2131232123, new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                ni6 ni6Var2 = ni6Var;
                                switch (b) {
                                    case 0:
                                        ni6Var2.r.a();
                                        return;
                                    case 1:
                                        ni6Var2.g();
                                        return;
                                    default:
                                        ni6Var2.d();
                                        return;
                                }
                            }
                        }, uo6.M0(2131745584, null), !ni6Var.J, true);
                        K.Y(5);
                        eVar.showSimpleMenu(imageView, K, true, -cn.M(8.0f), cn.M(8.0f));
                        return;
                    }
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                    if (!ni6Var.y && ni6Var.K) {
                        c8 c8Var2 = new c8(context2, true, false);
                        c8Var2.k(uo6.M0(2131751258, null), 2131232131, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, eff.o(-1, 48));
                        c8Var2.setOnClickListener(new fi6(ni6Var, (byte) 0));
                    }
                    c8 c8Var3 = new c8(context2, true, false);
                    c8Var3.k(uo6.M0(2131750352, null), 2131232335, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, eff.o(-1, 48));
                    c8Var3.setOnClickListener(new fi6(ni6Var, (byte) 1));
                    if (!ni6Var.J) {
                        c8 c8Var4 = new c8(context2, false, true);
                        c8Var4.k(uo6.M0(2131745584, null), 2131232123, null);
                        int i5 = d7c.j7;
                        c8Var4.d(d7c.v0(null, i5, false), d7c.v0(null, i5, false));
                        c8Var4.setOnClickListener(new fi6(ni6Var, (byte) 2));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var4, eff.o(-1, 48));
                    }
                    if (h01Var2 == null) {
                        frameLayout = eVar.getParentLayout().getOverlayContainerView();
                    } else {
                        frameLayout = h01Var2.c;
                    }
                    if (frameLayout != null) {
                        ni6.a(frameLayout2, frameLayout, fArr);
                        float f5 = fArr[1];
                        cb1 cb1Var = new cb1(ni6Var, context2, frameLayout, (byte) 11);
                        jb jbVar = new jb(cb1Var, (byte) 5);
                        frameLayout.getViewTreeObserver().addOnPreDrawListener(jbVar);
                        frameLayout.addView(cb1Var, eff.c(-1.0f, -1));
                        cb1Var.setAlpha(0.0f);
                        cb1Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredHeight(), 0));
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        ni6Var.s = o8Var;
                        o8Var.setOnDismissListener(new rm4(ni6Var, cb1Var, frameLayout, jbVar, (byte) 1));
                        ni6Var.s.setOutsideTouchable(true);
                        ni6Var.s.setFocusable(true);
                        ni6Var.s.setBackgroundDrawable(new ColorDrawable(0));
                        ni6Var.s.setAnimationStyle(2131755192);
                        ni6Var.s.setInputMethodMode(2);
                        ni6Var.s.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new gi6(ni6Var, (byte) 0));
                        if (cn.S1()) {
                            f5 += frameLayout.getPaddingTop();
                            f = 0.0f - frameLayout.getPaddingLeft();
                        } else {
                            f = 0.0f;
                        }
                        ni6Var.s.showAtLocation(frameLayout, 0, (int) (frameLayout.getX() + ((frameLayout.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - cn.M(16.0f)) + f), (int) (frameLayout.getY() + f5 + frameLayout2.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ku6 ku6Var = (ku6) this.c;
                String str = (String) this.d;
                String str2 = (String) this.e;
                String str3 = (String) this.b;
                d76 K2 = d76.K(ku6Var.w, ku6Var.a);
                K2.b(2131232197, uo6.M0(2131745035, null), new ti5((Object) ku6Var, str, (Serializable) str2, (Object) str3, (byte) 18), false);
                K2.Y(5);
                K2.c0();
                return;
            case 13:
                String str4 = (String) this.c;
                HashSet hashSet = (HashSet) this.e;
                zna znaVar = (zna) this.b;
                if (!TextUtils.equals(str4, (String) this.d)) {
                    if (!hashSet.remove(str4)) {
                        hashSet.add(str4);
                    }
                    znaVar.run();
                    return;
                }
                return;
            case 14:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                nvb nvbVar = (nvb) this.e;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                jm8 jm8Var = ((em8) this.c).x;
                em8 em8Var = jm8Var.X0;
                if (em8Var != null) {
                    em8Var.a();
                }
                storyItem.dialogId = jm8Var.f1;
                storyItem.messageId = storyItem.id;
                qh7 qh7Var2 = new qh7(jm8Var.g2, storyItem);
                qh7Var2.s0(false);
                nvbVar.L(new bk7(chat.id, qh7Var2, false));
                return;
            case 15:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) this.c).g3((TLRPC.EmojiStatus) this.d, (TLRPC.User) this.e, (iv1) this.b);
                return;
            case 16:
                sa9 sa9Var = (sa9) this.c;
                qfb qfbVar = (qfb) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.e;
                uwc uwcVar = (uwc) this.b;
                ArrayList i6 = qfbVar.i();
                int i7 = 0;
                while (true) {
                    if (i7 < i6.size()) {
                        if (((TL_stars.SavedStarGift) i6.get(i7)).gift.id == sa9Var.k1) {
                            savedStarGift = (TL_stars.SavedStarGift) i6.get(i7);
                            i = i7;
                        } else {
                            i7++;
                        }
                    } else {
                        savedStarGift = null;
                        i = -1;
                    }
                }
                if (savedStarGift != null) {
                    savedStarGift.pinned_to_top = false;
                    i6.set(i, savedStarGift2);
                    savedStarGift2.pinned_to_top = true;
                    ArrayList arrayList4 = qfbVar.l;
                    arrayList4.removeAll(i6);
                    if (qfbVar.e && !qfbVar.c) {
                        Collections.sort(arrayList4, new zea((byte) 12));
                    }
                    arrayList4.addAll(0, i6);
                    v28.f(qfbVar.a).k(237, Long.valueOf(qfbVar.b), qfbVar);
                    qfbVar.q();
                    sa9Var.dismiss();
                    ((b61) uwcVar.run()).I(2131624071, uo6.a0(null, null, 2131749908, ndb.s1(savedStarGift2.gift)), uo6.a0(null, null, 2131749909, ndb.s1(savedStarGift.gift))).j();
                    return;
                }
                return;
            case 17:
                d76 J = d76.J(((eq5) this.c).c, (z6c) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(cn.M(12.0f), cn.M(-32.0f));
                ((x0) this.d).a(J);
                return;
            case 18:
                ((VideoAds) this.c).lambda$show$7((d76) this.d, (TLRPC.TL_sponsoredMessage) this.e, (Context) this.b, view);
                return;
            case 19:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (z6c) this.d, (Activity) this.c);
                alertDialog$Builder.a.V = uo6.M0(2131742581, null);
                alertDialog$Builder.a.X = uo6.M0(2131742582, null);
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                alertDialog$Builder.j(uo6.M0(2131751521, null), new jfd((l9d) this.e, (h01) this.b, (byte) 1));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 20:
                d81 d81Var2 = (d81) this.c;
                d81Var2.setLoading(true);
                ((cxc) this.d).a(new nbd(d81Var2, (h01) this.e, (z6c) this.b, (byte) 1));
                return;
            case 21:
                tfd tfdVar = (tfd) this.c;
                z6c z6cVar2 = (z6c) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                z6c z6cVar3 = tfdVar.a;
                if (!TextUtils.isEmpty(tfdVar.s) && tfdVar.r != null) {
                    ef[] efVarArr = new ef[1];
                    LinearLayout linearLayout = new LinearLayout(tfdVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
                    TLRPC.User user = tfdVar.r;
                    if (user != null) {
                        String l = lvc.l(user);
                        f2 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(tfdVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                        yg0 yg0Var = new yg0(tfdVar.getContext());
                        yg0Var.setRoundRadius(cn.M(15.0f));
                        le0 le0Var = new le0((z6c) null);
                        le0Var.q(tfdVar.r);
                        yg0Var.g(tfdVar.r, le0Var);
                        linearLayout2.addView(yg0Var, eff.r(30, 30, 16));
                        TextView textView = new TextView(tfdVar.getContext());
                        int i8 = d7c.A6;
                        f8c.X(textView, i8, z6cVar2);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(uo6.a0(null, null, 2131742310, l));
                        textView.setTypeface(cn.o());
                        textView.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                        linearLayout2.addView(textView, eff.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, eff.r(-1, -2, 55));
                        tj6 tj6Var = new tj6(tfdVar.getContext(), null);
                        f8c.X(tj6Var, i8, z6cVar2);
                        f8c.G(tj6Var, d7c.Rc, z6cVar2);
                        tj6Var.setTextSize(1, 16.0f);
                        tj6Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                        tj6Var.setText(cn.R2(uo6.a0(null, null, 2131742643, lvc.r(tfdVar.r)), -1, 0, new l9d(efVarArr, runnable, (byte) 22), null));
                        linearLayout.addView(tj6Var, eff.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f2 = 4.0f;
                    }
                    FrameLayout frameLayout3 = new FrameLayout(tfdVar.getContext());
                    frameLayout3.setPadding(cn.M(f2), 0, cn.M(f2), 0);
                    TextView textView2 = new TextView(tfdVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    f8c.X(textView2, d7c.A6, z6cVar2);
                    textView2.setText(hfd.h0(tfdVar.s));
                    textView2.setPadding(cn.M(10.0f), cn.M(12.0f), cn.M(10.0f), cn.M(12.0f));
                    textView2.setTypeface(cn.r1("fonts/rmono.ttf"));
                    int i9 = d7c.U6;
                    int u0 = d7c.u0(i9, z6cVar3);
                    int u02 = d7c.u0(i9, z6cVar3);
                    int i10 = d7c.c6;
                    k3a X = d7c.X(u0, d7c.s(u02, d7c.u0(i10, z6cVar3)), 10, 10);
                    b8c M = f8c.M(i9);
                    b8c p = f8c.p(i9, i10);
                    textView2.setBackground(X);
                    f8c.j(textView2, X, M, p, z6cVar2);
                    textView2.setGravity(17);
                    frameLayout3.addView(textView2, eff.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout3, eff.t(-1, -2, 55, 0, 14, 0, 0));
                    slf.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new o75(tfdVar, efVarArr, runnable2, (byte) 28));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, z6cVar2, tfdVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(uo6.M0(2131747396, null), null);
                    efVarArr[0] = alertDialog$Builder2.o();
                    return;
                }
                return;
            default:
                d81 d81Var3 = (d81) this.c;
                gfd gfdVar = (gfd) this.d;
                az7 az7Var = (az7) this.e;
                z6c z6cVar4 = (z6c) this.b;
                if (!d81Var3.U) {
                    d81Var3.setLoading(true);
                    gfdVar.a(new z08(d81Var3, az7Var, z6cVar4, (byte) 22));
                    return;
                }
                return;
        }
    }

    public xh(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }
}
