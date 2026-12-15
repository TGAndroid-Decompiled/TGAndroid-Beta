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
public final class wg implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public wg(j80 j80Var, Context context, int i, cyb cybVar, i80 i80Var) {
        this.a = (byte) 3;
        this.c = j80Var;
        this.d = context;
        this.e = cybVar;
        this.b = i80Var;
    }

    @Override
    public final void onClick(View view) {
        FrameLayout frameLayout;
        float f;
        boolean z;
        TL_stars.SavedStarGift savedStarGift;
        float f2;
        float f3;
        int i = -1;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                c49 c49Var = (c49) this.e;
                c49Var.a.o0(((nj) this.c).getValue() + 1, (((oj) this.d).getValue() + 1) * 60, c49Var.b);
                ((vy0) ((ekd) this.b).a).w0.run();
                return;
            case 1:
                ((bk) this.e).H(((int[]) this.c)[((kj) this.d).getValue()], 0, true);
                ((vy0) ((ekd) this.b).a).w0.run();
                return;
            case 2:
                ((bk) this.e).H(((int[]) this.c)[((qj) this.d).getValue()] * 60, 0, true);
                ((vy0) ((ekd) this.b).a).w0.run();
                return;
            case 3:
                ((j80) this.c).m();
                dk.k((Context) this.d, (cyb) this.e, new m0((i80) this.b, (byte) 26));
                return;
            case 4:
                ((gw1) this.d).V9((db7) this.e, false, false);
                v11.t(((wp0) this.c).getContext(), Uri.parse((String) this.b), true, false, false, null, null, false, oj7.s1(ilc.t0).n4.J2.f, false, false);
                return;
            case 5:
                String[] strArr = (String[]) this.c;
                ArrayList arrayList = (ArrayList) this.e;
                o61 o61Var = (o61) this.b;
                strArr[0] = ((wu0) this.d).a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    vu0 vu0Var = (vu0) obj;
                    vu0Var.b.a(TextUtils.equals(vu0Var.a, strArr[0]), true);
                }
                if (strArr[0] == null) {
                    z2 = false;
                }
                o61Var.setEnabled(z2);
                return;
            case 6:
                boolean[] zArr = (boolean[]) this.c;
                qv0 qv0Var = (qv0) this.d;
                String[] strArr2 = (String[]) this.e;
                vy0 vy0Var = (vy0) this.b;
                if (!zArr[0]) {
                    zArr[0] = true;
                    qv0Var.a(strArr2[0]);
                }
                vy0Var.dismiss();
                return;
            case 7:
                v06 I = v06.I(((vy0) this.c).c, (cyb) this.d, (ImageView) this.e);
                I.b(2131231850, ki6.M0(2131749198, null), (pu) this.b, false);
                I.q0 = true;
                I.d0(0.0f, -bm.M(6.0f));
                I.s = (short) 0;
                I.c0();
                return;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ec7 ec7Var = (ec7) this.e;
                ed7 ed7Var = (ed7) this.b;
                int i3 = ChatActivityEnterView.U7;
                chatActivityEnterView.k7 = !chatActivityEnterView.k7;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    ((db7) arrayList2.get(i4)).k.invert_media = chatActivityEnterView.k7;
                }
                ec7Var.a(!chatActivityEnterView.k7, true);
                if (!arrayList2.isEmpty()) {
                    ed7Var.d((db7) arrayList2.get(0));
                }
                ed7Var.n(!chatActivityEnterView.k7);
                return;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                ya7 ya7Var = (ya7) this.d;
                db7 db7Var = (db7) this.e;
                ed7 ed7Var2 = (ed7) this.b;
                int i5 = ChatActivityEnterView.U7;
                if (ya7Var != null) {
                    ArrayList arrayList3 = ya7Var.d;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList3.get(i6);
                        i6++;
                        ((db7) obj2).k.invert_media = chatActivityEnterView2.k7;
                    }
                    ya7Var.a();
                } else {
                    db7Var.k.invert_media = chatActivityEnterView2.k7;
                }
                chatActivityEnterView2.v0();
                ed7Var2.f(true);
                chatActivityEnterView2.k7 = false;
                return;
            case 10:
                b32 b32Var = (b32) this.c;
                Context context = (Context) this.d;
                c8 c8Var = (c8) this.e;
                cyb cybVar = (cyb) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
                if (chatAttachAlertPhotoLayout != null) {
                    m9b.l1(context, chatAttachAlertPhotoLayout.getStarsPrice(), true, new xg2(b32Var, c8Var, (byte) 8), cybVar);
                    return;
                }
                return;
            case 11:
                final cc6 cc6Var = (cc6) this.c;
                vy0 vy0Var2 = (vy0) this.d;
                e eVar = (e) this.e;
                Context context2 = (Context) this.b;
                float[] fArr = cc6Var.J;
                FrameLayout frameLayout2 = cc6Var.n;
                ImageView imageView = cc6Var.d;
                if (cc6Var.s == null) {
                    if (vy0Var2 == null && eVar != null && eVar.getSimpleActionBar() != null) {
                        v06 K = v06.K(eVar, imageView);
                        if (!cc6Var.y && cc6Var.H) {
                            z = true;
                        } else {
                            z = false;
                        }
                        K.l(2131232126, ki6.M0(2131751294, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                cc6 cc6Var2 = cc6Var;
                                switch (b) {
                                    case 0:
                                        cc6Var2.r.a();
                                        return;
                                    case 1:
                                        cc6Var2.g();
                                        return;
                                    default:
                                        cc6Var2.d();
                                        return;
                                }
                            }
                        }, z);
                        K.b(2131232330, ki6.M0(2131750423, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                cc6 cc6Var2 = cc6Var;
                                switch (b) {
                                    case 0:
                                        cc6Var2.r.a();
                                        return;
                                    case 1:
                                        cc6Var2.g();
                                        return;
                                    default:
                                        cc6Var2.d();
                                        return;
                                }
                            }
                        }, false);
                        K.m(2131232118, new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                cc6 cc6Var2 = cc6Var;
                                switch (b) {
                                    case 0:
                                        cc6Var2.r.a();
                                        return;
                                    case 1:
                                        cc6Var2.g();
                                        return;
                                    default:
                                        cc6Var2.d();
                                        return;
                                }
                            }
                        }, ki6.M0(2131745662, null), !cc6Var.G, true);
                        K.Y(5);
                        eVar.showSimpleMenu(imageView, K, true, -bm.M(8.0f), bm.M(8.0f));
                        return;
                    }
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                    if (!cc6Var.y && cc6Var.H) {
                        c8 c8Var2 = new c8(context2, true, false);
                        c8Var2.k(ki6.M0(2131751294, null), 2131232126, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, l3f.o(-1, 48));
                        c8Var2.setOnClickListener(new ub6(cc6Var, (byte) 0));
                    }
                    c8 c8Var3 = new c8(context2, true, false);
                    c8Var3.k(ki6.M0(2131750423, null), 2131232330, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, l3f.o(-1, 48));
                    c8Var3.setOnClickListener(new ub6(cc6Var, (byte) 1));
                    if (!cc6Var.G) {
                        c8 c8Var4 = new c8(context2, false, true);
                        c8Var4.k(ki6.M0(2131745662, null), 2131232118, null);
                        int i7 = gyb.j7;
                        c8Var4.d(gyb.v0(null, i7, false), gyb.v0(null, i7, false));
                        c8Var4.setOnClickListener(new ub6(cc6Var, (byte) 2));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var4, l3f.o(-1, 48));
                    }
                    if (vy0Var2 == null) {
                        frameLayout = eVar.getParentLayout().getOverlayContainerView();
                    } else {
                        frameLayout = vy0Var2.c;
                    }
                    if (frameLayout != null) {
                        cc6.a(frameLayout2, frameLayout, fArr);
                        float f4 = fArr[1];
                        n91 n91Var = new n91(cc6Var, context2, frameLayout, (byte) 11);
                        jb jbVar = new jb(n91Var, (byte) 5);
                        frameLayout.getViewTreeObserver().addOnPreDrawListener(jbVar);
                        frameLayout.addView(n91Var, l3f.c(-1.0f, -1));
                        n91Var.setAlpha(0.0f);
                        n91Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredHeight(), 0));
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        cc6Var.s = o8Var;
                        o8Var.setOnDismissListener(new ai4(cc6Var, n91Var, frameLayout, jbVar, (byte) 1));
                        cc6Var.s.setOutsideTouchable(true);
                        cc6Var.s.setFocusable(true);
                        cc6Var.s.setBackgroundDrawable(new ColorDrawable(0));
                        cc6Var.s.setAnimationStyle(2131755192);
                        cc6Var.s.setInputMethodMode(2);
                        cc6Var.s.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new vb6(cc6Var, (byte) 0));
                        if (bm.R1()) {
                            f4 += frameLayout.getPaddingTop();
                            f = 0.0f - frameLayout.getPaddingLeft();
                        } else {
                            f = 0.0f;
                        }
                        cc6Var.s.showAtLocation(frameLayout, 0, (int) (frameLayout.getX() + ((frameLayout.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - bm.M(16.0f)) + f), (int) (frameLayout.getY() + f4 + frameLayout2.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                xn6 xn6Var = (xn6) this.c;
                String str = (String) this.d;
                String str2 = (String) this.e;
                String str3 = (String) this.b;
                v06 K2 = v06.K(xn6Var.w, xn6Var.a);
                K2.b(2131232192, ki6.M0(2131745113, null), new kb5(xn6Var, str, str2, str3, (byte) 20), false);
                K2.Y(5);
                K2.c0();
                return;
            case 13:
                String str4 = (String) this.c;
                HashSet hashSet = (HashSet) this.e;
                aga agaVar = (aga) this.b;
                if (!TextUtils.equals(str4, (String) this.d)) {
                    if (!hashSet.remove(str4)) {
                        hashSet.add(str4);
                    }
                    agaVar.run();
                    return;
                }
                return;
            case 14:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                smb smbVar = (smb) this.e;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                hf8 hf8Var = ((cf8) this.c).x;
                cf8 cf8Var = hf8Var.U0;
                if (cf8Var != null) {
                    cf8Var.a();
                }
                storyItem.dialogId = hf8Var.c1;
                storyItem.messageId = storyItem.id;
                db7 db7Var2 = new db7(hf8Var.d2, storyItem);
                db7Var2.r0(false);
                smbVar.L(new od7(chat.id, db7Var2, false));
                return;
            case 15:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) this.c).V2((TLRPC.EmojiStatus) this.d, (TLRPC.User) this.e, (ut1) this.b);
                return;
            case 16:
                l39 l39Var = (l39) this.c;
                x6b x6bVar = (x6b) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.e;
                umc umcVar = (umc) this.b;
                ArrayList i8 = x6bVar.i();
                int i9 = 0;
                while (true) {
                    if (i9 < i8.size()) {
                        if (((TL_stars.SavedStarGift) i8.get(i9)).gift.id == l39Var.h1) {
                            savedStarGift = (TL_stars.SavedStarGift) i8.get(i9);
                            i = i9;
                        } else {
                            i9++;
                        }
                    } else {
                        savedStarGift = null;
                    }
                }
                if (savedStarGift != null) {
                    savedStarGift.pinned_to_top = false;
                    i8.set(i, savedStarGift2);
                    savedStarGift2.pinned_to_top = true;
                    ArrayList arrayList4 = x6bVar.l;
                    arrayList4.removeAll(i8);
                    if (x6bVar.e && !x6bVar.c) {
                        Collections.sort(arrayList4, new qna((byte) 6));
                    }
                    arrayList4.addAll(0, i8);
                    uv7.f(x6bVar.a).k(234, Long.valueOf(x6bVar.b), x6bVar);
                    x6bVar.q();
                    l39Var.dismiss();
                    ((m41) umcVar.run()).I(2131624056, ki6.a0(null, null, 2131749979, v4b.p1(savedStarGift2.gift)), ki6.a0(null, null, 2131749980, v4b.p1(savedStarGift.gift))).j();
                    return;
                }
                return;
            case 17:
                v06 J = v06.J(((jk5) this.c).c, (cyb) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(bm.M(12.0f), bm.M(-32.0f));
                ((y0) this.d).a(J);
                return;
            case 18:
                ((VideoAds) this.c).lambda$show$7((v06) this.d, (TLRPC.TL_sponsoredMessage) this.e, (Context) this.b, view);
                return;
            case 19:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (cyb) this.d, (Activity) this.c);
                alertDialog$Builder.a.S = ki6.M0(2131742691, null);
                alertDialog$Builder.a.U = ki6.M0(2131742692, null);
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                alertDialog$Builder.j(ki6.M0(2131751557, null), new a1a((kwc) this.e, (vy0) this.b, (byte) 28));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 20:
                o61 o61Var2 = (o61) this.c;
                o61Var2.setLoading(true);
                ((cnc) this.d).a(new b0d(o61Var2, (vy0) this.e, (cyb) this.b, (byte) 1));
                return;
            case 21:
                f4d f4dVar = (f4d) this.c;
                cyb cybVar2 = (cyb) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                cyb cybVar3 = f4dVar.a;
                if (!TextUtils.isEmpty(f4dVar.s) && f4dVar.r != null) {
                    de[] deVarArr = new de[1];
                    LinearLayout linearLayout = new LinearLayout(f4dVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                    TLRPC.User user = f4dVar.r;
                    if (user != null) {
                        String l = wlc.l(user);
                        f3 = 12.0f;
                        f2 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(f4dVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                        mf0 mf0Var = new mf0(f4dVar.getContext());
                        mf0Var.setRoundRadius(bm.M(15.0f));
                        ad0 ad0Var = new ad0((cyb) null);
                        ad0Var.q(f4dVar.r);
                        mf0Var.g(f4dVar.r, ad0Var);
                        linearLayout2.addView(mf0Var, l3f.r(30, 30, 16));
                        TextView textView = new TextView(f4dVar.getContext());
                        int i10 = gyb.A6;
                        izb.X(textView, i10, cybVar2);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(ki6.a0(null, null, 2131742421, l));
                        textView.setTypeface(bm.o());
                        textView.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                        linearLayout2.addView(textView, l3f.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, l3f.r(-1, -2, 55));
                        id6 id6Var = new id6(f4dVar.getContext(), null);
                        izb.X(id6Var, i10, cybVar2);
                        izb.G(id6Var, gyb.Rc, cybVar2);
                        id6Var.setTextSize(1, 16.0f);
                        id6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                        id6Var.setText(bm.Q2(ki6.a0(null, null, 2131742752, wlc.r(f4dVar.r)), -1, 0, new kwc(deVarArr, runnable, (byte) 22), null));
                        linearLayout.addView(id6Var, l3f.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f2 = 4.0f;
                        f3 = 12.0f;
                    }
                    FrameLayout frameLayout3 = new FrameLayout(f4dVar.getContext());
                    frameLayout3.setPadding(bm.M(f2), 0, bm.M(f2), 0);
                    TextView textView2 = new TextView(f4dVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    izb.X(textView2, gyb.A6, cybVar2);
                    textView2.setText(v3d.b0(f4dVar.s));
                    textView2.setPadding(bm.M(10.0f), bm.M(f3), bm.M(10.0f), bm.M(f3));
                    textView2.setTypeface(bm.q1("fonts/rmono.ttf"));
                    int i11 = gyb.U6;
                    int u0 = gyb.u0(i11, cybVar3);
                    int u02 = gyb.u0(i11, cybVar3);
                    int i12 = gyb.c6;
                    zv9 W = gyb.W(u0, gyb.s(u02, gyb.u0(i12, cybVar3)), 10, 10);
                    ezb M = izb.M(i11);
                    ezb p = izb.p(i11, i12);
                    textView2.setBackground(W);
                    izb.j(textView2, W, M, p, cybVar2);
                    textView2.setGravity(17);
                    frameLayout3.addView(textView2, l3f.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout3, l3f.t(-1, -2, 55, 0, 14, 0, 0));
                    v9f.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new wx4(f4dVar, deVarArr, runnable2, (byte) 29));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, cybVar2, f4dVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(ki6.M0(2131747473, null), null);
                    deVarArr[0] = alertDialog$Builder2.o();
                    return;
                }
                return;
            default:
                o61 o61Var3 = (o61) this.c;
                wo9 wo9Var = (wo9) this.d;
                as7 as7Var = (as7) this.e;
                cyb cybVar4 = (cyb) this.b;
                if (!o61Var3.R) {
                    o61Var3.setLoading(true);
                    wo9Var.a(new au7(o61Var3, as7Var, cybVar4, (byte) 19));
                    return;
                }
                return;
        }
    }

    public wg(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }
}
