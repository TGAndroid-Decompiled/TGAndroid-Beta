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

    public wg(j80 j80Var, Context context, int i, rxb rxbVar, i80 i80Var) {
        this.a = (byte) 3;
        this.c = j80Var;
        this.d = context;
        this.e = rxbVar;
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
                w39 w39Var = (w39) this.e;
                w39Var.a.o0(((nj) this.c).getValue() + 1, (((oj) this.d).getValue() + 1) * 60, w39Var.b);
                ((vy0) ((rjd) this.b).a).w0.run();
                return;
            case 1:
                ((bk) this.e).H(((int[]) this.c)[((kj) this.d).getValue()], 0, true);
                ((vy0) ((rjd) this.b).a).w0.run();
                return;
            case 2:
                ((bk) this.e).H(((int[]) this.c)[((qj) this.d).getValue()] * 60, 0, true);
                ((vy0) ((rjd) this.b).a).w0.run();
                return;
            case 3:
                ((j80) this.c).m();
                dk.k((Context) this.d, (rxb) this.e, new m0((i80) this.b, (byte) 26));
                return;
            case 4:
                ((gw1) this.d).V9((xa7) this.e, false, false);
                v11.t(((wp0) this.c).getContext(), Uri.parse((String) this.b), true, false, false, null, null, false, ij7.s1(wkc.t0).n4.J2.f, false, false);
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
                q06 I = q06.I(((vy0) this.c).c, (rxb) this.d, (ImageView) this.e);
                I.b(2131231850, fi6.M0(2131749198, null), (pu) this.b, false);
                I.q0 = true;
                I.d0(0.0f, -bm.M(6.0f));
                I.s = (short) 0;
                I.c0();
                return;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                xb7 xb7Var = (xb7) this.e;
                yc7 yc7Var = (yc7) this.b;
                int i3 = ChatActivityEnterView.U7;
                chatActivityEnterView.k7 = !chatActivityEnterView.k7;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    ((xa7) arrayList2.get(i4)).k.invert_media = chatActivityEnterView.k7;
                }
                xb7Var.a(!chatActivityEnterView.k7, true);
                if (!arrayList2.isEmpty()) {
                    yc7Var.d((xa7) arrayList2.get(0));
                }
                yc7Var.n(!chatActivityEnterView.k7);
                return;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                sa7 sa7Var = (sa7) this.d;
                xa7 xa7Var = (xa7) this.e;
                yc7 yc7Var2 = (yc7) this.b;
                int i5 = ChatActivityEnterView.U7;
                if (sa7Var != null) {
                    ArrayList arrayList3 = sa7Var.d;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList3.get(i6);
                        i6++;
                        ((xa7) obj2).k.invert_media = chatActivityEnterView2.k7;
                    }
                    sa7Var.a();
                } else {
                    xa7Var.k.invert_media = chatActivityEnterView2.k7;
                }
                chatActivityEnterView2.v0();
                yc7Var2.f(true);
                chatActivityEnterView2.k7 = false;
                return;
            case 10:
                b32 b32Var = (b32) this.c;
                Context context = (Context) this.d;
                c8 c8Var = (c8) this.e;
                rxb rxbVar = (rxb) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
                if (chatAttachAlertPhotoLayout != null) {
                    g9b.l1(context, chatAttachAlertPhotoLayout.getStarsPrice(), true, new xg2(b32Var, c8Var, (byte) 8), rxbVar);
                    return;
                }
                return;
            case 11:
                final xb6 xb6Var = (xb6) this.c;
                vy0 vy0Var2 = (vy0) this.d;
                e eVar = (e) this.e;
                Context context2 = (Context) this.b;
                float[] fArr = xb6Var.J;
                FrameLayout frameLayout2 = xb6Var.n;
                ImageView imageView = xb6Var.d;
                if (xb6Var.s == null) {
                    if (vy0Var2 == null && eVar != null && eVar.getSimpleActionBar() != null) {
                        q06 K = q06.K(eVar, imageView);
                        if (!xb6Var.y && xb6Var.H) {
                            z = true;
                        } else {
                            z = false;
                        }
                        K.l(2131232126, fi6.M0(2131751294, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                xb6 xb6Var2 = xb6Var;
                                switch (b) {
                                    case 0:
                                        xb6Var2.r.a();
                                        return;
                                    case 1:
                                        xb6Var2.g();
                                        return;
                                    default:
                                        xb6Var2.d();
                                        return;
                                }
                            }
                        }, z);
                        K.b(2131232330, fi6.M0(2131750423, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                xb6 xb6Var2 = xb6Var;
                                switch (b) {
                                    case 0:
                                        xb6Var2.r.a();
                                        return;
                                    case 1:
                                        xb6Var2.g();
                                        return;
                                    default:
                                        xb6Var2.d();
                                        return;
                                }
                            }
                        }, false);
                        K.m(2131232118, new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                xb6 xb6Var2 = xb6Var;
                                switch (b) {
                                    case 0:
                                        xb6Var2.r.a();
                                        return;
                                    case 1:
                                        xb6Var2.g();
                                        return;
                                    default:
                                        xb6Var2.d();
                                        return;
                                }
                            }
                        }, fi6.M0(2131745662, null), !xb6Var.G, true);
                        K.Y(5);
                        eVar.showSimpleMenu(imageView, K, true, -bm.M(8.0f), bm.M(8.0f));
                        return;
                    }
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                    if (!xb6Var.y && xb6Var.H) {
                        c8 c8Var2 = new c8(context2, true, false);
                        c8Var2.k(fi6.M0(2131751294, null), 2131232126, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, x2f.o(-1, 48));
                        c8Var2.setOnClickListener(new pb6(xb6Var, (byte) 0));
                    }
                    c8 c8Var3 = new c8(context2, true, false);
                    c8Var3.k(fi6.M0(2131750423, null), 2131232330, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, x2f.o(-1, 48));
                    c8Var3.setOnClickListener(new pb6(xb6Var, (byte) 1));
                    if (!xb6Var.G) {
                        c8 c8Var4 = new c8(context2, false, true);
                        c8Var4.k(fi6.M0(2131745662, null), 2131232118, null);
                        int i7 = vxb.j7;
                        c8Var4.d(vxb.v0(null, i7, false), vxb.v0(null, i7, false));
                        c8Var4.setOnClickListener(new pb6(xb6Var, (byte) 2));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var4, x2f.o(-1, 48));
                    }
                    if (vy0Var2 == null) {
                        frameLayout = eVar.getParentLayout().getOverlayContainerView();
                    } else {
                        frameLayout = vy0Var2.c;
                    }
                    if (frameLayout != null) {
                        xb6.a(frameLayout2, frameLayout, fArr);
                        float f4 = fArr[1];
                        n91 n91Var = new n91(xb6Var, context2, frameLayout, (byte) 11);
                        jb jbVar = new jb(n91Var, (byte) 5);
                        frameLayout.getViewTreeObserver().addOnPreDrawListener(jbVar);
                        frameLayout.addView(n91Var, x2f.c(-1.0f, -1));
                        n91Var.setAlpha(0.0f);
                        n91Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredHeight(), 0));
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        xb6Var.s = o8Var;
                        o8Var.setOnDismissListener(new xh4(xb6Var, n91Var, frameLayout, jbVar, (byte) 1));
                        xb6Var.s.setOutsideTouchable(true);
                        xb6Var.s.setFocusable(true);
                        xb6Var.s.setBackgroundDrawable(new ColorDrawable(0));
                        xb6Var.s.setAnimationStyle(2131755192);
                        xb6Var.s.setInputMethodMode(2);
                        xb6Var.s.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new qb6(xb6Var, (byte) 0));
                        if (bm.R1()) {
                            f4 += frameLayout.getPaddingTop();
                            f = 0.0f - frameLayout.getPaddingLeft();
                        } else {
                            f = 0.0f;
                        }
                        xb6Var.s.showAtLocation(frameLayout, 0, (int) (frameLayout.getX() + ((frameLayout.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - bm.M(16.0f)) + f), (int) (frameLayout.getY() + f4 + frameLayout2.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                sn6 sn6Var = (sn6) this.c;
                String str = (String) this.d;
                String str2 = (String) this.e;
                String str3 = (String) this.b;
                q06 K2 = q06.K(sn6Var.w, sn6Var.a);
                K2.b(2131232192, fi6.M0(2131745113, null), new eb5(sn6Var, str, str2, str3, (byte) 20), false);
                K2.Y(5);
                K2.c0();
                return;
            case 13:
                String str4 = (String) this.c;
                HashSet hashSet = (HashSet) this.e;
                ufa ufaVar = (ufa) this.b;
                if (!TextUtils.equals(str4, (String) this.d)) {
                    if (!hashSet.remove(str4)) {
                        hashSet.add(str4);
                    }
                    ufaVar.run();
                    return;
                }
                return;
            case 14:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                gmb gmbVar = (gmb) this.e;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                bf8 bf8Var = ((we8) this.c).x;
                we8 we8Var = bf8Var.U0;
                if (we8Var != null) {
                    we8Var.a();
                }
                storyItem.dialogId = bf8Var.c1;
                storyItem.messageId = storyItem.id;
                xa7 xa7Var2 = new xa7(bf8Var.d2, storyItem);
                xa7Var2.r0(false);
                gmbVar.L(new id7(chat.id, xa7Var2, false));
                return;
            case 15:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) this.c).V2((TLRPC.EmojiStatus) this.d, (TLRPC.User) this.e, (ut1) this.b);
                return;
            case 16:
                f39 f39Var = (f39) this.c;
                r6b r6bVar = (r6b) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.e;
                imc imcVar = (imc) this.b;
                ArrayList i8 = r6bVar.i();
                int i9 = 0;
                while (true) {
                    if (i9 < i8.size()) {
                        if (((TL_stars.SavedStarGift) i8.get(i9)).gift.id == f39Var.h1) {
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
                    ArrayList arrayList4 = r6bVar.l;
                    arrayList4.removeAll(i8);
                    if (r6bVar.e && !r6bVar.c) {
                        Collections.sort(arrayList4, new kna((byte) 6));
                    }
                    arrayList4.addAll(0, i8);
                    ov7.f(r6bVar.a).k(234, Long.valueOf(r6bVar.b), r6bVar);
                    r6bVar.q();
                    f39Var.dismiss();
                    ((m41) imcVar.run()).I(2131624056, fi6.a0(null, null, 2131749979, p4b.p1(savedStarGift2.gift)), fi6.a0(null, null, 2131749980, p4b.p1(savedStarGift.gift))).j();
                    return;
                }
                return;
            case 17:
                q06 J = q06.J(((ek5) this.c).c, (rxb) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(bm.M(12.0f), bm.M(-32.0f));
                ((y0) this.d).a(J);
                return;
            case 18:
                ((VideoAds) this.c).lambda$show$7((q06) this.d, (TLRPC.TL_sponsoredMessage) this.e, (Context) this.b, view);
                return;
            case 19:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (rxb) this.d, (Activity) this.c);
                alertDialog$Builder.a.S = fi6.M0(2131742691, null);
                alertDialog$Builder.a.U = fi6.M0(2131742692, null);
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                alertDialog$Builder.j(fi6.M0(2131751557, null), new u0a((qxc) this.e, (vy0) this.b, (byte) 28));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 20:
                o61 o61Var2 = (o61) this.c;
                o61Var2.setLoading(true);
                ((qmc) this.d).a(new ozc(o61Var2, (vy0) this.e, (rxb) this.b, (byte) 1));
                return;
            case 21:
                r3d r3dVar = (r3d) this.c;
                rxb rxbVar2 = (rxb) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                rxb rxbVar3 = r3dVar.a;
                if (!TextUtils.isEmpty(r3dVar.s) && r3dVar.r != null) {
                    de[] deVarArr = new de[1];
                    LinearLayout linearLayout = new LinearLayout(r3dVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                    TLRPC.User user = r3dVar.r;
                    if (user != null) {
                        String l = klc.l(user);
                        f3 = 12.0f;
                        f2 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(r3dVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                        mf0 mf0Var = new mf0(r3dVar.getContext());
                        mf0Var.setRoundRadius(bm.M(15.0f));
                        ad0 ad0Var = new ad0((rxb) null);
                        ad0Var.q(r3dVar.r);
                        mf0Var.g(r3dVar.r, ad0Var);
                        linearLayout2.addView(mf0Var, x2f.r(30, 30, 16));
                        TextView textView = new TextView(r3dVar.getContext());
                        int i10 = vxb.A6;
                        xyb.X(textView, i10, rxbVar2);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(fi6.a0(null, null, 2131742421, l));
                        textView.setTypeface(bm.o());
                        textView.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                        linearLayout2.addView(textView, x2f.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, x2f.r(-1, -2, 55));
                        dd6 dd6Var = new dd6(r3dVar.getContext(), null);
                        xyb.X(dd6Var, i10, rxbVar2);
                        xyb.G(dd6Var, vxb.Rc, rxbVar2);
                        dd6Var.setTextSize(1, 16.0f);
                        dd6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                        dd6Var.setText(bm.Q2(fi6.a0(null, null, 2131742752, klc.r(r3dVar.r)), -1, 0, new qxc(deVarArr, runnable, (byte) 21), null));
                        linearLayout.addView(dd6Var, x2f.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f2 = 4.0f;
                        f3 = 12.0f;
                    }
                    FrameLayout frameLayout3 = new FrameLayout(r3dVar.getContext());
                    frameLayout3.setPadding(bm.M(f2), 0, bm.M(f2), 0);
                    TextView textView2 = new TextView(r3dVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    xyb.X(textView2, vxb.A6, rxbVar2);
                    textView2.setText(h3d.b0(r3dVar.s));
                    textView2.setPadding(bm.M(10.0f), bm.M(f3), bm.M(10.0f), bm.M(f3));
                    textView2.setTypeface(bm.q1("fonts/rmono.ttf"));
                    int i11 = vxb.U6;
                    int u0 = vxb.u0(i11, rxbVar3);
                    int u02 = vxb.u0(i11, rxbVar3);
                    int i12 = vxb.c6;
                    tv9 W = vxb.W(u0, vxb.s(u02, vxb.u0(i12, rxbVar3)), 10, 10);
                    tyb M = xyb.M(i11);
                    tyb p = xyb.p(i11, i12);
                    textView2.setBackground(W);
                    xyb.j(textView2, W, M, p, rxbVar2);
                    textView2.setGravity(17);
                    frameLayout3.addView(textView2, x2f.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout3, x2f.t(-1, -2, 55, 0, 14, 0, 0));
                    h9f.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new rx4(r3dVar, deVarArr, runnable2, (byte) 29));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, rxbVar2, r3dVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(fi6.M0(2131747473, null), null);
                    deVarArr[0] = alertDialog$Builder2.o();
                    return;
                }
                return;
            default:
                o61 o61Var3 = (o61) this.c;
                qo9 qo9Var = (qo9) this.d;
                ur7 ur7Var = (ur7) this.e;
                rxb rxbVar4 = (rxb) this.b;
                if (!o61Var3.R) {
                    o61Var3.setLoading(true);
                    qo9Var.a(new ut7(o61Var3, ur7Var, rxbVar4, (byte) 19));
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
