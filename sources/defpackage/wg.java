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

    public wg(i80 i80Var, Context context, int i, iwb iwbVar, h80 h80Var) {
        this.a = (byte) 3;
        this.c = i80Var;
        this.d = context;
        this.e = iwbVar;
        this.b = h80Var;
    }

    @Override
    public final void onClick(View view) {
        FrameLayout frameLayout;
        float f;
        float f2;
        TL_stars.SavedStarGift savedStarGift;
        int i;
        float f3;
        float f4;
        boolean z = false;
        switch (this.a) {
            case 0:
                e39 e39Var = (e39) this.e;
                e39Var.a.n0(((nj) this.c).getValue() + 1, (((oj) this.d).getValue() + 1) * 60, e39Var.b);
                ((vy0) ((oo6) this.b).a).w0.run();
                return;
            case 1:
                ((bk) this.e).A(((int[]) this.c)[((kj) this.d).getValue()], 0, true);
                ((vy0) ((oo6) this.b).a).w0.run();
                return;
            case 2:
                ((bk) this.e).A(((int[]) this.c)[((qj) this.d).getValue()] * 60, 0, true);
                ((vy0) ((oo6) this.b).a).w0.run();
                return;
            case 3:
                ((i80) this.c).m();
                dk.k((Context) this.d, (iwb) this.e, new m0((h80) this.b, (byte) 26));
                return;
            case 4:
                ((kw1) this.d).Y9((pa7) this.e, false, false);
                v11.t(((vp0) this.c).getContext(), Uri.parse((String) this.b), true, false, false, null, null, false, xi7.s1(njc.t0).n4.L2.f, false, false);
                return;
            case 5:
                String[] strArr = (String[]) this.c;
                ArrayList arrayList = (ArrayList) this.e;
                l61 l61Var = (l61) this.b;
                strArr[0] = ((wu0) this.d).a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    vu0 vu0Var = (vu0) obj;
                    vu0Var.b.a(TextUtils.equals(vu0Var.a, strArr[0]), true);
                }
                if (strArr[0] != null) {
                    z = true;
                }
                l61Var.setEnabled(z);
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
                wz5 I = wz5.I(((vy0) this.c).c, (iwb) this.d, (ImageView) this.e);
                I.b(2131231850, kh6.M0(2131749215, null), (ou) this.b, false);
                I.q0 = true;
                I.d0(0.0f, -bm.M(6.0f));
                I.s = (short) 0;
                I.c0();
                return;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                qb7 qb7Var = (qb7) this.e;
                pc7 pc7Var = (pc7) this.b;
                int i3 = ChatActivityEnterView.W7;
                chatActivityEnterView.m7 = !chatActivityEnterView.m7;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    ((pa7) arrayList2.get(i4)).k.invert_media = chatActivityEnterView.m7;
                }
                qb7Var.a(!chatActivityEnterView.m7, true);
                if (!arrayList2.isEmpty()) {
                    pc7Var.d((pa7) arrayList2.get(0));
                }
                pc7Var.n(!chatActivityEnterView.m7);
                return;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                ka7 ka7Var = (ka7) this.d;
                pa7 pa7Var = (pa7) this.e;
                pc7 pc7Var2 = (pc7) this.b;
                int i5 = ChatActivityEnterView.W7;
                if (ka7Var != null) {
                    ArrayList arrayList3 = ka7Var.d;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList3.get(i6);
                        i6++;
                        ((pa7) obj2).k.invert_media = chatActivityEnterView2.m7;
                    }
                    ka7Var.a();
                } else {
                    pa7Var.k.invert_media = chatActivityEnterView2.m7;
                }
                chatActivityEnterView2.v0();
                pc7Var2.f(true);
                chatActivityEnterView2.m7 = false;
                return;
            case 10:
                f32 f32Var = (f32) this.c;
                Context context = (Context) this.d;
                c8 c8Var = (c8) this.e;
                iwb iwbVar = (iwb) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f32Var.p1;
                if (chatAttachAlertPhotoLayout != null) {
                    y7b.k1(context, chatAttachAlertPhotoLayout.getStarsPrice(), true, new pg2(f32Var, c8Var, (byte) 9), iwbVar);
                    return;
                }
                return;
            case 11:
                cb6 cb6Var = (cb6) this.c;
                Context context2 = (Context) this.d;
                vy0 vy0Var2 = (vy0) this.e;
                e eVar = (e) this.b;
                float[] fArr = cb6Var.J;
                FrameLayout frameLayout2 = cb6Var.n;
                if (cb6Var.s == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                    if (!cb6Var.y && cb6Var.H) {
                        c8 c8Var2 = new c8(context2, true, false);
                        c8Var2.k(kh6.M0(2131751293, null), 2131232126, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, k1f.o(-1, 48));
                        c8Var2.setOnClickListener(new wa6(cb6Var, (byte) 1));
                    }
                    c8 c8Var3 = new c8(context2, true, false);
                    c8Var3.k(kh6.M0(2131750426, null), 2131232330, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, k1f.o(-1, 48));
                    c8Var3.setOnClickListener(new wa6(cb6Var, (byte) 2));
                    if (!cb6Var.G) {
                        c8 c8Var4 = new c8(context2, false, true);
                        c8Var4.k(kh6.M0(2131745686, null), 2131232118, null);
                        int i7 = nwb.p7;
                        c8Var4.d(nwb.x0(null, i7, false), nwb.x0(null, i7, false));
                        c8Var4.setOnClickListener(new wa6(cb6Var, (byte) 3));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var4, k1f.o(-1, 48));
                    }
                    if (vy0Var2 == null) {
                        frameLayout = eVar.getParentLayout().getOverlayContainerView();
                    } else {
                        frameLayout = vy0Var2.c;
                    }
                    if (frameLayout != null) {
                        cb6.a(frameLayout2, frameLayout, fArr);
                        float f5 = fArr[1];
                        k91 k91Var = new k91(cb6Var, context2, frameLayout, (byte) 12);
                        jb jbVar = new jb(k91Var, (byte) 6);
                        frameLayout.getViewTreeObserver().addOnPreDrawListener(jbVar);
                        frameLayout.addView(k91Var, k1f.c(-1.0f, -1));
                        k91Var.setAlpha(0.0f);
                        k91Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredHeight(), 0));
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        cb6Var.s = o8Var;
                        o8Var.setOnDismissListener(new lh4(cb6Var, k91Var, frameLayout, jbVar, (byte) 1));
                        cb6Var.s.setOutsideTouchable(true);
                        cb6Var.s.setFocusable(true);
                        cb6Var.s.setBackgroundDrawable(new ColorDrawable(0));
                        cb6Var.s.setAnimationStyle(2131755192);
                        cb6Var.s.setInputMethodMode(2);
                        cb6Var.s.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new va6(cb6Var, (byte) 2));
                        if (bm.R1()) {
                            f = f5 + frameLayout.getPaddingTop();
                            f2 = 0.0f - frameLayout.getPaddingLeft();
                        } else {
                            f = f5;
                            f2 = 0.0f;
                        }
                        cb6Var.s.showAtLocation(frameLayout, 0, (int) (frameLayout.getX() + ((frameLayout.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - bm.M(16.0f)) + f2), (int) (frameLayout.getY() + f + frameLayout2.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                wm6 wm6Var = (wm6) this.c;
                String str = (String) this.d;
                String str2 = (String) this.e;
                String str3 = (String) this.b;
                wz5 K = wz5.K(wm6Var.w, wm6Var.a);
                K.b(2131232192, kh6.M0(2131745143, null), new tb5(wm6Var, str, str2, str3, (byte) 19), false);
                K.Y(5);
                K.c0();
                return;
            case 13:
                String str4 = (String) this.c;
                HashSet hashSet = (HashSet) this.e;
                xea xeaVar = (xea) this.b;
                if (!TextUtils.equals(str4, (String) this.d)) {
                    if (!hashSet.remove(str4)) {
                        hashSet.add(str4);
                    }
                    xeaVar.run();
                    return;
                }
                return;
            case 14:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                zkb zkbVar = (zkb) this.e;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                ie8 ie8Var = ((de8) this.c).x;
                de8 de8Var = ie8Var.T0;
                if (de8Var != null) {
                    de8Var.a();
                }
                storyItem.dialogId = ie8Var.b1;
                storyItem.messageId = storyItem.id;
                pa7 pa7Var2 = new pa7(ie8Var.c2, storyItem);
                pa7Var2.r0(false);
                zkbVar.L(new zc7(chat.id, pa7Var2, false));
                return;
            case 15:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) this.c).U2((TLRPC.EmojiStatus) this.d, (TLRPC.User) this.e, (xt1) this.b);
                return;
            case 16:
                n29 n29Var = (n29) this.c;
                j5b j5bVar = (j5b) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.e;
                ykc ykcVar = (ykc) this.b;
                ArrayList i8 = j5bVar.i();
                int i9 = 0;
                while (true) {
                    if (i9 < i8.size()) {
                        if (((TL_stars.SavedStarGift) i8.get(i9)).gift.id == n29Var.h1) {
                            savedStarGift = (TL_stars.SavedStarGift) i8.get(i9);
                            i = i9;
                        } else {
                            i9++;
                        }
                    } else {
                        savedStarGift = null;
                        i = -1;
                    }
                }
                if (savedStarGift != null) {
                    savedStarGift.pinned_to_top = false;
                    i8.set(i, savedStarGift2);
                    savedStarGift2.pinned_to_top = true;
                    ArrayList arrayList4 = j5bVar.l;
                    arrayList4.removeAll(i8);
                    if (j5bVar.e && !j5bVar.c) {
                        Collections.sort(arrayList4, new hma((byte) 6));
                    }
                    arrayList4.addAll(0, i8);
                    dv7.f(j5bVar.a).k(234, Long.valueOf(j5bVar.b), j5bVar);
                    j5bVar.q();
                    n29Var.dismiss();
                    ((m41) ykcVar.run()).I(2131624056, kh6.a0(null, null, 2131749982, h3b.o1(savedStarGift2.gift)), kh6.a0(null, null, 2131749983, h3b.o1(savedStarGift.gift))).j();
                    return;
                }
                return;
            case 17:
                wz5 J = wz5.J(((kj5) this.c).c, (iwb) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(bm.M(12.0f), bm.M(-32.0f));
                ((y0) this.d).a(J);
                return;
            case 18:
                ((VideoAds) this.c).lambda$show$7((wz5) this.d, (TLRPC.TL_sponsoredMessage) this.e, (Context) this.b, view);
                return;
            case 19:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (iwb) this.d, (Activity) this.c);
                alertDialog$Builder.a.S = kh6.M0(2131742722, null);
                alertDialog$Builder.a.U = kh6.M0(2131742723, null);
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                alertDialog$Builder.j(kh6.M0(2131751556, null), new v7a((gwc) this.e, (vy0) this.b, (byte) 25));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 20:
                l61 l61Var2 = (l61) this.c;
                l61Var2.setLoading(true);
                ((glc) this.d).a(new eyc(l61Var2, (vy0) this.e, (iwb) this.b, (byte) 1));
                return;
            case 21:
                h2d h2dVar = (h2d) this.c;
                iwb iwbVar2 = (iwb) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                iwb iwbVar3 = h2dVar.a;
                if (!TextUtils.isEmpty(h2dVar.s) && h2dVar.r != null) {
                    de[] deVarArr = new de[1];
                    LinearLayout linearLayout = new LinearLayout(h2dVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                    TLRPC.User user = h2dVar.r;
                    if (user != null) {
                        String l = bkc.l(user);
                        f4 = 12.0f;
                        f3 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(h2dVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                        lf0 lf0Var = new lf0(h2dVar.getContext());
                        lf0Var.setRoundRadius(bm.M(15.0f));
                        zc0 zc0Var = new zc0((iwb) null);
                        zc0Var.q(h2dVar.r);
                        lf0Var.g(h2dVar.r, zc0Var);
                        linearLayout2.addView(lf0Var, k1f.r(30, 30, 16));
                        TextView textView = new TextView(h2dVar.getContext());
                        int i10 = nwb.G6;
                        lxb.X(textView, i10, iwbVar2);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(kh6.a0(null, null, 2131742455, l));
                        textView.setTypeface(bm.o());
                        textView.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                        linearLayout2.addView(textView, k1f.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, k1f.r(-1, -2, 55));
                        ic6 ic6Var = new ic6(h2dVar.getContext(), null);
                        lxb.X(ic6Var, i10, iwbVar2);
                        lxb.G(ic6Var, nwb.Xc, iwbVar2);
                        ic6Var.setTextSize(1, 16.0f);
                        ic6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                        ic6Var.setText(bm.Q2(kh6.a0(null, null, 2131742783, bkc.r(h2dVar.r)), -1, 0, new gwc(deVarArr, runnable, (byte) 21), null));
                        linearLayout.addView(ic6Var, k1f.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f3 = 4.0f;
                        f4 = 12.0f;
                    }
                    FrameLayout frameLayout3 = new FrameLayout(h2dVar.getContext());
                    frameLayout3.setPadding(bm.M(f3), 0, bm.M(f3), 0);
                    TextView textView2 = new TextView(h2dVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    lxb.X(textView2, nwb.G6, iwbVar2);
                    textView2.setText(w1d.a0(h2dVar.s));
                    textView2.setPadding(bm.M(10.0f), bm.M(f4), bm.M(10.0f), bm.M(f4));
                    textView2.setTypeface(bm.q1("fonts/rmono.ttf"));
                    int i11 = nwb.a7;
                    int w0 = nwb.w0(i11, iwbVar3);
                    int w02 = nwb.w0(i11, iwbVar3);
                    int i12 = nwb.i6;
                    pg0 Z = nwb.Z(w0, nwb.v(w02, nwb.w0(i12, iwbVar3)), 10, 10);
                    hxb M = lxb.M(i11);
                    hxb p = lxb.p(i11, i12);
                    textView2.setBackground(Z);
                    lxb.j(textView2, Z, M, p, iwbVar2);
                    textView2.setGravity(17);
                    frameLayout3.addView(textView2, k1f.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout3, k1f.t(-1, -2, 55, 0, 14, 0, 0));
                    w7f.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new n15(h2dVar, deVarArr, runnable2, (byte) 28));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, iwbVar2, h2dVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(kh6.M0(2131747497, null), null);
                    deVarArr[0] = alertDialog$Builder2.o();
                    return;
                }
                return;
            default:
                l61 l61Var3 = (l61) this.c;
                jp9 jp9Var = (jp9) this.d;
                lr7 lr7Var = (lr7) this.e;
                iwb iwbVar4 = (iwb) this.b;
                if (!l61Var3.R) {
                    l61Var3.setLoading(true);
                    jp9Var.a(new cg7(l61Var3, lr7Var, iwbVar4, (byte) 20));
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
