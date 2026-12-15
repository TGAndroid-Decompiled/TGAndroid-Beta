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

    public wg(j80 j80Var, Context context, int i, yxb yxbVar, i80 i80Var) {
        this.a = (byte) 3;
        this.c = j80Var;
        this.d = context;
        this.e = yxbVar;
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
                z39 z39Var = (z39) this.e;
                z39Var.a.o0(((nj) this.c).getValue() + 1, (((oj) this.d).getValue() + 1) * 60, z39Var.b);
                ((vy0) ((akd) this.b).a).w0.run();
                return;
            case 1:
                ((bk) this.e).H(((int[]) this.c)[((kj) this.d).getValue()], 0, true);
                ((vy0) ((akd) this.b).a).w0.run();
                return;
            case 2:
                ((bk) this.e).H(((int[]) this.c)[((qj) this.d).getValue()] * 60, 0, true);
                ((vy0) ((akd) this.b).a).w0.run();
                return;
            case 3:
                ((j80) this.c).m();
                dk.k((Context) this.d, (yxb) this.e, new m0((i80) this.b, (byte) 26));
                return;
            case 4:
                ((gw1) this.d).V9((ab7) this.e, false, false);
                v11.t(((wp0) this.c).getContext(), Uri.parse((String) this.b), true, false, false, null, null, false, lj7.s1(dlc.t0).n4.J2.f, false, false);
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
                s06 I = s06.I(((vy0) this.c).c, (yxb) this.d, (ImageView) this.e);
                I.b(2131231850, hi6.M0(2131749198, null), (pu) this.b, false);
                I.q0 = true;
                I.d0(0.0f, -bm.M(6.0f));
                I.s = (short) 0;
                I.c0();
                return;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                bc7 bc7Var = (bc7) this.e;
                bd7 bd7Var = (bd7) this.b;
                int i3 = ChatActivityEnterView.U7;
                chatActivityEnterView.k7 = !chatActivityEnterView.k7;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    ((ab7) arrayList2.get(i4)).k.invert_media = chatActivityEnterView.k7;
                }
                bc7Var.a(!chatActivityEnterView.k7, true);
                if (!arrayList2.isEmpty()) {
                    bd7Var.d((ab7) arrayList2.get(0));
                }
                bd7Var.n(!chatActivityEnterView.k7);
                return;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                va7 va7Var = (va7) this.d;
                ab7 ab7Var = (ab7) this.e;
                bd7 bd7Var2 = (bd7) this.b;
                int i5 = ChatActivityEnterView.U7;
                if (va7Var != null) {
                    ArrayList arrayList3 = va7Var.d;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList3.get(i6);
                        i6++;
                        ((ab7) obj2).k.invert_media = chatActivityEnterView2.k7;
                    }
                    va7Var.a();
                } else {
                    ab7Var.k.invert_media = chatActivityEnterView2.k7;
                }
                chatActivityEnterView2.v0();
                bd7Var2.f(true);
                chatActivityEnterView2.k7 = false;
                return;
            case 10:
                b32 b32Var = (b32) this.c;
                Context context = (Context) this.d;
                c8 c8Var = (c8) this.e;
                yxb yxbVar = (yxb) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
                if (chatAttachAlertPhotoLayout != null) {
                    j9b.l1(context, chatAttachAlertPhotoLayout.getStarsPrice(), true, new xg2(b32Var, c8Var, (byte) 8), yxbVar);
                    return;
                }
                return;
            case 11:
                final zb6 zb6Var = (zb6) this.c;
                vy0 vy0Var2 = (vy0) this.d;
                e eVar = (e) this.e;
                Context context2 = (Context) this.b;
                float[] fArr = zb6Var.J;
                FrameLayout frameLayout2 = zb6Var.n;
                ImageView imageView = zb6Var.d;
                if (zb6Var.s == null) {
                    if (vy0Var2 == null && eVar != null && eVar.getSimpleActionBar() != null) {
                        s06 K = s06.K(eVar, imageView);
                        if (!zb6Var.y && zb6Var.H) {
                            z = true;
                        } else {
                            z = false;
                        }
                        K.l(2131232126, hi6.M0(2131751294, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                zb6 zb6Var2 = zb6Var;
                                switch (b) {
                                    case 0:
                                        zb6Var2.r.a();
                                        return;
                                    case 1:
                                        zb6Var2.g();
                                        return;
                                    default:
                                        zb6Var2.d();
                                        return;
                                }
                            }
                        }, z);
                        K.b(2131232330, hi6.M0(2131750423, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                zb6 zb6Var2 = zb6Var;
                                switch (b) {
                                    case 0:
                                        zb6Var2.r.a();
                                        return;
                                    case 1:
                                        zb6Var2.g();
                                        return;
                                    default:
                                        zb6Var2.d();
                                        return;
                                }
                            }
                        }, false);
                        K.m(2131232118, new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                zb6 zb6Var2 = zb6Var;
                                switch (b) {
                                    case 0:
                                        zb6Var2.r.a();
                                        return;
                                    case 1:
                                        zb6Var2.g();
                                        return;
                                    default:
                                        zb6Var2.d();
                                        return;
                                }
                            }
                        }, hi6.M0(2131745662, null), !zb6Var.G, true);
                        K.Y(5);
                        eVar.showSimpleMenu(imageView, K, true, -bm.M(8.0f), bm.M(8.0f));
                        return;
                    }
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                    if (!zb6Var.y && zb6Var.H) {
                        c8 c8Var2 = new c8(context2, true, false);
                        c8Var2.k(hi6.M0(2131751294, null), 2131232126, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, h3f.o(-1, 48));
                        c8Var2.setOnClickListener(new rb6(zb6Var, (byte) 0));
                    }
                    c8 c8Var3 = new c8(context2, true, false);
                    c8Var3.k(hi6.M0(2131750423, null), 2131232330, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, h3f.o(-1, 48));
                    c8Var3.setOnClickListener(new rb6(zb6Var, (byte) 1));
                    if (!zb6Var.G) {
                        c8 c8Var4 = new c8(context2, false, true);
                        c8Var4.k(hi6.M0(2131745662, null), 2131232118, null);
                        int i7 = cyb.j7;
                        c8Var4.d(cyb.v0(null, i7, false), cyb.v0(null, i7, false));
                        c8Var4.setOnClickListener(new rb6(zb6Var, (byte) 2));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var4, h3f.o(-1, 48));
                    }
                    if (vy0Var2 == null) {
                        frameLayout = eVar.getParentLayout().getOverlayContainerView();
                    } else {
                        frameLayout = vy0Var2.c;
                    }
                    if (frameLayout != null) {
                        zb6.a(frameLayout2, frameLayout, fArr);
                        float f4 = fArr[1];
                        n91 n91Var = new n91(zb6Var, context2, frameLayout, (byte) 11);
                        jb jbVar = new jb(n91Var, (byte) 5);
                        frameLayout.getViewTreeObserver().addOnPreDrawListener(jbVar);
                        frameLayout.addView(n91Var, h3f.c(-1.0f, -1));
                        n91Var.setAlpha(0.0f);
                        n91Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredHeight(), 0));
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        zb6Var.s = o8Var;
                        o8Var.setOnDismissListener(new zh4(zb6Var, n91Var, frameLayout, jbVar, (byte) 1));
                        zb6Var.s.setOutsideTouchable(true);
                        zb6Var.s.setFocusable(true);
                        zb6Var.s.setBackgroundDrawable(new ColorDrawable(0));
                        zb6Var.s.setAnimationStyle(2131755192);
                        zb6Var.s.setInputMethodMode(2);
                        zb6Var.s.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new sb6(zb6Var, (byte) 0));
                        if (bm.R1()) {
                            f4 += frameLayout.getPaddingTop();
                            f = 0.0f - frameLayout.getPaddingLeft();
                        } else {
                            f = 0.0f;
                        }
                        zb6Var.s.showAtLocation(frameLayout, 0, (int) (frameLayout.getX() + ((frameLayout.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - bm.M(16.0f)) + f), (int) (frameLayout.getY() + f4 + frameLayout2.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                un6 un6Var = (un6) this.c;
                String str = (String) this.d;
                String str2 = (String) this.e;
                String str3 = (String) this.b;
                s06 K2 = s06.K(un6Var.w, un6Var.a);
                K2.b(2131232192, hi6.M0(2131745113, null), new gb5(un6Var, str, str2, str3, (byte) 20), false);
                K2.Y(5);
                K2.c0();
                return;
            case 13:
                String str4 = (String) this.c;
                HashSet hashSet = (HashSet) this.e;
                xfa xfaVar = (xfa) this.b;
                if (!TextUtils.equals(str4, (String) this.d)) {
                    if (!hashSet.remove(str4)) {
                        hashSet.add(str4);
                    }
                    xfaVar.run();
                    return;
                }
                return;
            case 14:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                nmb nmbVar = (nmb) this.e;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                ef8 ef8Var = ((ze8) this.c).x;
                ze8 ze8Var = ef8Var.U0;
                if (ze8Var != null) {
                    ze8Var.a();
                }
                storyItem.dialogId = ef8Var.c1;
                storyItem.messageId = storyItem.id;
                ab7 ab7Var2 = new ab7(ef8Var.d2, storyItem);
                ab7Var2.r0(false);
                nmbVar.L(new ld7(chat.id, ab7Var2, false));
                return;
            case 15:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) this.c).V2((TLRPC.EmojiStatus) this.d, (TLRPC.User) this.e, (ut1) this.b);
                return;
            case 16:
                i39 i39Var = (i39) this.c;
                u6b u6bVar = (u6b) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.e;
                pmc pmcVar = (pmc) this.b;
                ArrayList i8 = u6bVar.i();
                int i9 = 0;
                while (true) {
                    if (i9 < i8.size()) {
                        if (((TL_stars.SavedStarGift) i8.get(i9)).gift.id == i39Var.h1) {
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
                    ArrayList arrayList4 = u6bVar.l;
                    arrayList4.removeAll(i8);
                    if (u6bVar.e && !u6bVar.c) {
                        Collections.sort(arrayList4, new nna((byte) 6));
                    }
                    arrayList4.addAll(0, i8);
                    rv7.f(u6bVar.a).k(234, Long.valueOf(u6bVar.b), u6bVar);
                    u6bVar.q();
                    i39Var.dismiss();
                    ((m41) pmcVar.run()).I(2131624056, hi6.a0(null, null, 2131749979, s4b.p1(savedStarGift2.gift)), hi6.a0(null, null, 2131749980, s4b.p1(savedStarGift.gift))).j();
                    return;
                }
                return;
            case 17:
                s06 J = s06.J(((gk5) this.c).c, (yxb) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(bm.M(12.0f), bm.M(-32.0f));
                ((y0) this.d).a(J);
                return;
            case 18:
                ((VideoAds) this.c).lambda$show$7((s06) this.d, (TLRPC.TL_sponsoredMessage) this.e, (Context) this.b, view);
                return;
            case 19:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (yxb) this.d, (Activity) this.c);
                alertDialog$Builder.a.S = hi6.M0(2131742691, null);
                alertDialog$Builder.a.U = hi6.M0(2131742692, null);
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                alertDialog$Builder.j(hi6.M0(2131751557, null), new x0a((xxc) this.e, (vy0) this.b, (byte) 28));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 20:
                o61 o61Var2 = (o61) this.c;
                o61Var2.setLoading(true);
                ((xmc) this.d).a(new xzc(o61Var2, (vy0) this.e, (yxb) this.b, (byte) 1));
                return;
            case 21:
                b4d b4dVar = (b4d) this.c;
                yxb yxbVar2 = (yxb) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                yxb yxbVar3 = b4dVar.a;
                if (!TextUtils.isEmpty(b4dVar.s) && b4dVar.r != null) {
                    de[] deVarArr = new de[1];
                    LinearLayout linearLayout = new LinearLayout(b4dVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                    TLRPC.User user = b4dVar.r;
                    if (user != null) {
                        String l = rlc.l(user);
                        f3 = 12.0f;
                        f2 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(b4dVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                        mf0 mf0Var = new mf0(b4dVar.getContext());
                        mf0Var.setRoundRadius(bm.M(15.0f));
                        ad0 ad0Var = new ad0((yxb) null);
                        ad0Var.q(b4dVar.r);
                        mf0Var.g(b4dVar.r, ad0Var);
                        linearLayout2.addView(mf0Var, h3f.r(30, 30, 16));
                        TextView textView = new TextView(b4dVar.getContext());
                        int i10 = cyb.A6;
                        ezb.X(textView, i10, yxbVar2);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(hi6.a0(null, null, 2131742421, l));
                        textView.setTypeface(bm.o());
                        textView.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                        linearLayout2.addView(textView, h3f.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, h3f.r(-1, -2, 55));
                        fd6 fd6Var = new fd6(b4dVar.getContext(), null);
                        ezb.X(fd6Var, i10, yxbVar2);
                        ezb.G(fd6Var, cyb.Rc, yxbVar2);
                        fd6Var.setTextSize(1, 16.0f);
                        fd6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                        fd6Var.setText(bm.Q2(hi6.a0(null, null, 2131742752, rlc.r(b4dVar.r)), -1, 0, new xxc(deVarArr, runnable, (byte) 21), null));
                        linearLayout.addView(fd6Var, h3f.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f2 = 4.0f;
                        f3 = 12.0f;
                    }
                    FrameLayout frameLayout3 = new FrameLayout(b4dVar.getContext());
                    frameLayout3.setPadding(bm.M(f2), 0, bm.M(f2), 0);
                    TextView textView2 = new TextView(b4dVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    ezb.X(textView2, cyb.A6, yxbVar2);
                    textView2.setText(r3d.b0(b4dVar.s));
                    textView2.setPadding(bm.M(10.0f), bm.M(f3), bm.M(10.0f), bm.M(f3));
                    textView2.setTypeface(bm.q1("fonts/rmono.ttf"));
                    int i11 = cyb.U6;
                    int u0 = cyb.u0(i11, yxbVar3);
                    int u02 = cyb.u0(i11, yxbVar3);
                    int i12 = cyb.c6;
                    wv9 W = cyb.W(u0, cyb.s(u02, cyb.u0(i12, yxbVar3)), 10, 10);
                    azb M = ezb.M(i11);
                    azb p = ezb.p(i11, i12);
                    textView2.setBackground(W);
                    ezb.j(textView2, W, M, p, yxbVar2);
                    textView2.setGravity(17);
                    frameLayout3.addView(textView2, h3f.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout3, h3f.t(-1, -2, 55, 0, 14, 0, 0));
                    r9f.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new tx4(b4dVar, deVarArr, runnable2, (byte) 29));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, yxbVar2, b4dVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(hi6.M0(2131747473, null), null);
                    deVarArr[0] = alertDialog$Builder2.o();
                    return;
                }
                return;
            default:
                o61 o61Var3 = (o61) this.c;
                to9 to9Var = (to9) this.d;
                xr7 xr7Var = (xr7) this.e;
                yxb yxbVar4 = (yxb) this.b;
                if (!o61Var3.R) {
                    o61Var3.setLoading(true);
                    to9Var.a(new xt7(o61Var3, xr7Var, yxbVar4, (byte) 19));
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
