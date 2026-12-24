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

    public xh(u90 u90Var, Context context, int i, h8c h8cVar, t90 t90Var) {
        this.a = (byte) 3;
        this.c = u90Var;
        this.d = context;
        this.e = h8cVar;
        this.b = t90Var;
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
                mc9 mc9Var = (mc9) this.e;
                mc9Var.a.u0(((ok) this.c).getValue() + 1, (((pk) this.d).getValue() + 1) * 60, mc9Var.b);
                ((i01) ((fxd) this.b).b).z0.run();
                return;
            case 1:
                ((cl) this.e).B(((int[]) this.c)[((lk) this.d).getValue()], 0, true);
                ((i01) ((fxd) this.b).b).z0.run();
                return;
            case 2:
                ((cl) this.e).B(((int[]) this.c)[((rk) this.d).getValue()] * 60, 0, true);
                ((i01) ((fxd) this.b).b).z0.run();
                return;
            case 3:
                ((u90) this.c).m();
                el.k((Context) this.d, (h8c) this.e, new l0((t90) this.b, (byte) 28));
                return;
            case 4:
                ((yx1) this.d).fa((fi7) this.e, false, false);
                m31.t(((mr0) this.c).getContext(), Uri.parse((String) this.b), true, false, false, null, null, false, pq7.v1(hwc.w0).r4.P2.f, false, false);
                return;
            case 5:
                String[] strArr = (String[]) this.c;
                ArrayList arrayList = (ArrayList) this.e;
                f81 f81Var = (f81) this.b;
                strArr[0] = ((jw0) this.d).a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    iw0 iw0Var = (iw0) obj;
                    iw0Var.b.a(TextUtils.equals(iw0Var.a, strArr[0]), true);
                }
                if (strArr[0] == null) {
                    z2 = false;
                }
                f81Var.setEnabled(z2);
                return;
            case 6:
                boolean[] zArr = (boolean[]) this.c;
                dx0 dx0Var = (dx0) this.d;
                String[] strArr2 = (String[]) this.e;
                i01 i01Var = (i01) this.b;
                if (!zArr[0]) {
                    zArr[0] = true;
                    dx0Var.a(strArr2[0]);
                }
                i01Var.dismiss();
                return;
            case 7:
                g76 I = g76.I(((i01) this.c).c, (h8c) this.d, (ImageView) this.e);
                I.b(2131231855, xo6.M0(2131749116, null), (rv) this.b, false);
                I.q0 = true;
                I.d0(0.0f, -cn.M(6.0f));
                I.s = (short) 0;
                I.c0();
                return;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                fj7 fj7Var = (fj7) this.e;
                fk7 fk7Var = (fk7) this.b;
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView.F8 = !chatActivityEnterView.F8;
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    ((fi7) arrayList2.get(i3)).k.invert_media = chatActivityEnterView.F8;
                }
                fj7Var.a(!chatActivityEnterView.F8, true);
                if (!arrayList2.isEmpty()) {
                    fk7Var.d((fi7) arrayList2.get(0));
                }
                fk7Var.n(!chatActivityEnterView.F8);
                return;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                ai7 ai7Var = (ai7) this.d;
                fi7 fi7Var = (fi7) this.e;
                fk7 fk7Var2 = (fk7) this.b;
                float f4 = ChatActivityEnterView.s9;
                if (ai7Var != null) {
                    ArrayList arrayList3 = ai7Var.d;
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        ((fi7) obj2).k.invert_media = chatActivityEnterView2.F8;
                    }
                    ai7Var.a();
                } else {
                    fi7Var.k.invert_media = chatActivityEnterView2.F8;
                }
                chatActivityEnterView2.x0();
                fk7Var2.f(true);
                chatActivityEnterView2.F8 = false;
                return;
            case 10:
                a52 a52Var = (a52) this.c;
                Context context = (Context) this.d;
                c8 c8Var = (c8) this.e;
                h8c h8cVar = (h8c) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = a52Var.s1;
                if (chatAttachAlertPhotoLayout != null) {
                    djb.s1(context, chatAttachAlertPhotoLayout.getStarsPrice(), true, new ej2(a52Var, c8Var, (byte) 10), h8cVar);
                    return;
                }
                return;
            case 11:
                final pi6 pi6Var = (pi6) this.c;
                i01 i01Var2 = (i01) this.d;
                e eVar = (e) this.e;
                Context context2 = (Context) this.b;
                float[] fArr = pi6Var.M;
                FrameLayout frameLayout2 = pi6Var.n;
                ImageView imageView = pi6Var.d;
                if (pi6Var.s == null) {
                    if (i01Var2 == null && eVar != null && eVar.getSimpleActionBar() != null) {
                        g76 K = g76.K(eVar, imageView);
                        if (!pi6Var.y && pi6Var.K) {
                            z = true;
                        } else {
                            z = false;
                        }
                        K.l(2131232131, xo6.M0(2131751258, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                pi6 pi6Var2 = pi6Var;
                                switch (b) {
                                    case 0:
                                        pi6Var2.r.a();
                                        return;
                                    case 1:
                                        pi6Var2.g();
                                        return;
                                    default:
                                        pi6Var2.d();
                                        return;
                                }
                            }
                        }, z);
                        K.b(2131232335, xo6.M0(2131750353, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                pi6 pi6Var2 = pi6Var;
                                switch (b) {
                                    case 0:
                                        pi6Var2.r.a();
                                        return;
                                    case 1:
                                        pi6Var2.g();
                                        return;
                                    default:
                                        pi6Var2.d();
                                        return;
                                }
                            }
                        }, false);
                        K.m(2131232123, new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                pi6 pi6Var2 = pi6Var;
                                switch (b) {
                                    case 0:
                                        pi6Var2.r.a();
                                        return;
                                    case 1:
                                        pi6Var2.g();
                                        return;
                                    default:
                                        pi6Var2.d();
                                        return;
                                }
                            }
                        }, xo6.M0(2131745581, null), !pi6Var.J, true);
                        K.Y(5);
                        eVar.showSimpleMenu(imageView, K, true, -cn.M(8.0f), cn.M(8.0f));
                        return;
                    }
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                    if (!pi6Var.y && pi6Var.K) {
                        c8 c8Var2 = new c8(context2, true, false);
                        c8Var2.k(xo6.M0(2131751258, null), 2131232131, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, mgf.o(-1, 48));
                        c8Var2.setOnClickListener(new hi6(pi6Var, (byte) 0));
                    }
                    c8 c8Var3 = new c8(context2, true, false);
                    c8Var3.k(xo6.M0(2131750353, null), 2131232335, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, mgf.o(-1, 48));
                    c8Var3.setOnClickListener(new hi6(pi6Var, (byte) 1));
                    if (!pi6Var.J) {
                        c8 c8Var4 = new c8(context2, false, true);
                        c8Var4.k(xo6.M0(2131745581, null), 2131232123, null);
                        int i5 = l8c.j7;
                        c8Var4.d(l8c.v0(null, i5, false), l8c.v0(null, i5, false));
                        c8Var4.setOnClickListener(new hi6(pi6Var, (byte) 2));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var4, mgf.o(-1, 48));
                    }
                    if (i01Var2 == null) {
                        frameLayout = eVar.getParentLayout().getOverlayContainerView();
                    } else {
                        frameLayout = i01Var2.c;
                    }
                    if (frameLayout != null) {
                        pi6.a(frameLayout2, frameLayout, fArr);
                        float f5 = fArr[1];
                        eb1 eb1Var = new eb1(pi6Var, context2, frameLayout, (byte) 11);
                        jb jbVar = new jb(eb1Var, (byte) 5);
                        frameLayout.getViewTreeObserver().addOnPreDrawListener(jbVar);
                        frameLayout.addView(eb1Var, mgf.c(-1.0f, -1));
                        eb1Var.setAlpha(0.0f);
                        eb1Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredHeight(), 0));
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        pi6Var.s = o8Var;
                        o8Var.setOnDismissListener(new tm4(pi6Var, eb1Var, frameLayout, jbVar, (byte) 1));
                        pi6Var.s.setOutsideTouchable(true);
                        pi6Var.s.setFocusable(true);
                        pi6Var.s.setBackgroundDrawable(new ColorDrawable(0));
                        pi6Var.s.setAnimationStyle(2131755192);
                        pi6Var.s.setInputMethodMode(2);
                        pi6Var.s.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new ii6(pi6Var, (byte) 0));
                        if (cn.S1()) {
                            f5 += frameLayout.getPaddingTop();
                            f = 0.0f - frameLayout.getPaddingLeft();
                        } else {
                            f = 0.0f;
                        }
                        pi6Var.s.showAtLocation(frameLayout, 0, (int) (frameLayout.getX() + ((frameLayout.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - cn.M(16.0f)) + f), (int) (frameLayout.getY() + f5 + frameLayout2.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                nu6 nu6Var = (nu6) this.c;
                String str = (String) this.d;
                String str2 = (String) this.e;
                String str3 = (String) this.b;
                g76 K2 = g76.K(nu6Var.w, nu6Var.a);
                K2.b(2131232197, xo6.M0(2131745032, null), new xi5((Object) nu6Var, str, (Serializable) str2, (Object) str3, (byte) 18), false);
                K2.Y(5);
                K2.c0();
                return;
            case 13:
                String str4 = (String) this.c;
                HashSet hashSet = (HashSet) this.e;
                zoa zoaVar = (zoa) this.b;
                if (!TextUtils.equals(str4, (String) this.d)) {
                    if (!hashSet.remove(str4)) {
                        hashSet.add(str4);
                    }
                    zoaVar.run();
                    return;
                }
                return;
            case 14:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                lwb lwbVar = (lwb) this.e;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                jn8 jn8Var = ((en8) this.c).x;
                en8 en8Var = jn8Var.X0;
                if (en8Var != null) {
                    en8Var.a();
                }
                storyItem.dialogId = jn8Var.f1;
                storyItem.messageId = storyItem.id;
                fi7 fi7Var2 = new fi7(jn8Var.g2, storyItem);
                fi7Var2.s0(false);
                lwbVar.L(new qk7(chat.id, fi7Var2, false));
                return;
            case 15:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) this.c).g3((TLRPC.EmojiStatus) this.d, (TLRPC.User) this.e, (kv1) this.b);
                return;
            case 16:
                rb9 rb9Var = (rb9) this.c;
                pgb pgbVar = (pgb) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.e;
                cyc cycVar = (cyc) this.b;
                ArrayList i6 = pgbVar.i();
                int i7 = 0;
                while (true) {
                    if (i7 < i6.size()) {
                        if (((TL_stars.SavedStarGift) i6.get(i7)).gift.id == rb9Var.k1) {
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
                    ArrayList arrayList4 = pgbVar.l;
                    arrayList4.removeAll(i6);
                    if (pgbVar.e && !pgbVar.c) {
                        Collections.sort(arrayList4, new zfa((byte) 12));
                    }
                    arrayList4.addAll(0, i6);
                    j38.f(pgbVar.a).k(237, Long.valueOf(pgbVar.b), pgbVar);
                    pgbVar.q();
                    rb9Var.dismiss();
                    ((d61) cycVar.run()).I(2131624071, xo6.a0(null, null, 2131749909, meb.s1(savedStarGift2.gift)), xo6.a0(null, null, 2131749910, meb.s1(savedStarGift.gift))).j();
                    return;
                }
                return;
            case 17:
                g76 J = g76.J(((iq5) this.c).c, (h8c) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(cn.M(12.0f), cn.M(-32.0f));
                ((x0) this.d).a(J);
                return;
            case 18:
                ((VideoAds) this.c).lambda$show$7((g76) this.d, (TLRPC.TL_sponsoredMessage) this.e, (Context) this.b, view);
                return;
            case 19:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (h8c) this.d, (Activity) this.c);
                alertDialog$Builder.a.V = xo6.M0(2131742578, null);
                alertDialog$Builder.a.X = xo6.M0(2131742579, null);
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                alertDialog$Builder.j(xo6.M0(2131751521, null), new sgd((a9d) this.e, (i01) this.b, (byte) 0));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 20:
                f81 f81Var2 = (f81) this.c;
                f81Var2.setLoading(true);
                ((kyc) this.d).a(new xcd(f81Var2, (i01) this.e, (h8c) this.b, (byte) 1));
                return;
            case 21:
                bhd bhdVar = (bhd) this.c;
                h8c h8cVar2 = (h8c) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                h8c h8cVar3 = bhdVar.a;
                if (!TextUtils.isEmpty(bhdVar.s) && bhdVar.r != null) {
                    ef[] efVarArr = new ef[1];
                    LinearLayout linearLayout = new LinearLayout(bhdVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
                    TLRPC.User user = bhdVar.r;
                    if (user != null) {
                        String l = uwc.l(user);
                        f2 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(bhdVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                        yg0 yg0Var = new yg0(bhdVar.getContext());
                        yg0Var.setRoundRadius(cn.M(15.0f));
                        le0 le0Var = new le0((h8c) null);
                        le0Var.q(bhdVar.r);
                        yg0Var.g(bhdVar.r, le0Var);
                        linearLayout2.addView(yg0Var, mgf.r(30, 30, 16));
                        TextView textView = new TextView(bhdVar.getContext());
                        int i8 = l8c.A6;
                        n9c.X(textView, i8, h8cVar2);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(xo6.a0(null, null, 2131742307, l));
                        textView.setTypeface(cn.o());
                        textView.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                        linearLayout2.addView(textView, mgf.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, mgf.r(-1, -2, 55));
                        vj6 vj6Var = new vj6(bhdVar.getContext(), null);
                        n9c.X(vj6Var, i8, h8cVar2);
                        n9c.G(vj6Var, l8c.Rc, h8cVar2);
                        vj6Var.setTextSize(1, 16.0f);
                        vj6Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                        vj6Var.setText(cn.R2(xo6.a0(null, null, 2131742640, uwc.r(bhdVar.r)), -1, 0, new a9d(efVarArr, runnable, (byte) 24), null));
                        linearLayout.addView(vj6Var, mgf.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f2 = 4.0f;
                    }
                    FrameLayout frameLayout3 = new FrameLayout(bhdVar.getContext());
                    frameLayout3.setPadding(cn.M(f2), 0, cn.M(f2), 0);
                    TextView textView2 = new TextView(bhdVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    n9c.X(textView2, l8c.A6, h8cVar2);
                    textView2.setText(pgd.h0(bhdVar.s));
                    textView2.setPadding(cn.M(10.0f), cn.M(12.0f), cn.M(10.0f), cn.M(12.0f));
                    textView2.setTypeface(cn.r1("fonts/rmono.ttf"));
                    int i9 = l8c.U6;
                    int u0 = l8c.u0(i9, h8cVar3);
                    int u02 = l8c.u0(i9, h8cVar3);
                    int i10 = l8c.c6;
                    l4a X = l8c.X(u0, l8c.s(u02, l8c.u0(i10, h8cVar3)), 10, 10);
                    j9c M = n9c.M(i9);
                    j9c p = n9c.p(i9, i10);
                    textView2.setBackground(X);
                    n9c.j(textView2, X, M, p, h8cVar2);
                    textView2.setGravity(17);
                    frameLayout3.addView(textView2, mgf.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout3, mgf.t(-1, -2, 55, 0, 14, 0, 0));
                    anf.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new r75(bhdVar, efVarArr, runnable2, (byte) 28));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, h8cVar2, bhdVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(xo6.M0(2131747393, null), null);
                    efVarArr[0] = alertDialog$Builder2.o();
                    return;
                }
                return;
            default:
                f81 f81Var3 = (f81) this.c;
                scd scdVar = (scd) this.d;
                oz7 oz7Var = (oz7) this.e;
                h8c h8cVar4 = (h8c) this.b;
                if (!f81Var3.U) {
                    f81Var3.setLoading(true);
                    scdVar.a(new n18(f81Var3, oz7Var, h8cVar4, (byte) 23));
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
