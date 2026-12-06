package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.JsPromptResult;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.android.billingclient.api.Purchase;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.TwoStepVerificationActivity;
public final class we implements o7, uw7, nd9, nv2, td, p98, td9, q36, vj, na9, zc0, rl3, f62, ak7 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public we(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        TL_stars.StarsAmount starsAmount;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                ((gw1) obj3).x9((f97) obj2, (k97) obj, i, i2);
                return;
            case 12:
                gw1 gw1Var = (gw1) obj3;
                gw1Var.getClass();
                gw1Var.zb((TLRPC.BotInlineResult) obj2, z, i, ((Long) obj).longValue());
                return;
            case 13:
                gw1 gw1Var2 = (gw1) obj3;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                k97 k97Var = (k97) obj;
                if (z) {
                    if (suggestedPost != null) {
                        starsAmount = suggestedPost.price;
                    } else {
                        starsAmount = null;
                    }
                    ck m = ck.m(starsAmount);
                    long j = i;
                    TLRPC.SuggestedPost suggestedPost2 = new TLRPC.SuggestedPost();
                    if (m != null && !m.l()) {
                        suggestedPost2.price = m.q();
                    }
                    if (j > 0) {
                        suggestedPost2.schedule_date = (int) j;
                        suggestedPost2.flags |= 1;
                    }
                    if (k97Var != null && k97Var.k != null) {
                        gw1Var2.getMessagesController().e(k97Var, suggestedPost2);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                h62 h62Var = (h62) obj3;
                h62Var.F0.b((TLRPC.TL_messageMediaGeo) obj2, h62Var.G0, z, i, ((Long) obj).longValue());
                h62Var.d.W(true);
                return;
            default:
                t82 t82Var = (t82) obj3;
                t82Var.v0.c((TLRPC.TL_messageMediaToDo) obj2, null, null, null, z, i, ((Long) obj).longValue());
                t82Var.d.W(true);
                return;
        }
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void a(String str) {
        gw1 gw1Var = (gw1) this.b;
        hr0 hr0Var = (hr0) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        String language = fg6.D0().y.getLanguage();
        if (str != null && ((!str.equals(language) || str.equals("und")) && !gl9.c0().contains(str))) {
            hr0Var.setOnClickListener(new bi(gw1Var, str, language, charSequence, hr0Var, (byte) 4));
        } else {
            hr0Var.setClickable(false);
        }
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        o92 o92Var = (o92) this.b;
        ql0 ql0Var = (ql0) this.c;
        b32 b32Var = (b32) this.d;
        op9 op9Var = o92Var.K;
        if (messageMedia != null && messageMedia.geo != null) {
            co9 co9Var = op9Var.S3;
            if (co9Var != null) {
                co9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) ql0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            co9 co9Var2 = op9Var.S3;
            if (co9Var2 != null) {
                co9Var2.h();
            }
            o92Var.r0(true);
            b32Var.W(true);
            op9Var.post(new z82(o92Var, ql0Var, (byte) 0));
        }
    }

    @Override
    public final boolean mo5c(float f, float f2, int i, final View view) {
        String str;
        int i2;
        final l81 l81Var = (l81) this.b;
        ce9 ce9Var = (ce9) this.c;
        e eVar = (e) this.d;
        a91 a91Var = l81Var.f;
        m81 m81Var = (m81) ce9Var.getAdapter();
        final t81 t81Var = (t81) m81Var.e.get(i);
        if (!(view instanceof r81) && !(view instanceof sqa)) {
            p81 p81Var = a91Var.G;
            if (p81Var != null) {
                p81Var.g(t81Var.c, t81Var.d, true);
            }
            return true;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(a91Var.getContext(), null);
        if (view instanceof sqa) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232428, fg6.M0(2131752622, null), false, null).setOnClickListener(new bi(l81Var, t81Var, m81Var, ce9Var, view, (byte) 2));
            str = null;
        } else if (((r81) view).b.getChildAt(0) instanceof cma) {
            str = null;
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232306, fg6.M0(2131746895, null), false, null).setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    View view3 = view;
                    t81 t81Var2 = t81Var;
                    l81 l81Var2 = l81Var;
                    switch (b) {
                        case 0:
                            l81Var2.f.b(t81Var2.d, (r81) view3);
                            o8 o8Var = l81Var2.a;
                            if (o8Var != null) {
                                o8Var.d(true);
                                return;
                            }
                            return;
                        default:
                            l81Var2.f.b(t81Var2.d, (r81) view3);
                            o8 o8Var2 = l81Var2.a;
                            if (o8Var2 != null) {
                                o8Var2.d(true);
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            str = null;
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232428, fg6.M0(2131752622, null), false, null).setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    View view3 = view;
                    t81 t81Var2 = t81Var;
                    l81 l81Var2 = l81Var;
                    switch (b) {
                        case 0:
                            l81Var2.f.b(t81Var2.d, (r81) view3);
                            o8 o8Var = l81Var2.a;
                            if (o8Var != null) {
                                o8Var.d(true);
                                return;
                            }
                            return;
                        default:
                            l81Var2.f.b(t81Var2.d, (r81) view3);
                            o8 o8Var2 = l81Var2.a;
                            if (o8Var2 != null) {
                                o8Var2.d(true);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        g81 g81Var = t81Var.d;
        if (g81Var.b != 0 && g81Var.g != 0) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232430, fg6.M0(2131743146, str), false, null).setOnClickListener(new c0(l81Var, t81Var, eVar, (byte) 12));
        }
        if (!a91Var.h.j.contains(t81Var.d)) {
            i2 = 2131745345;
        } else {
            i2 = 2131751416;
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232365, fg6.M0(i2, str), false, null).setOnClickListener(new t(l81Var, t81Var, (byte) 28));
        l81Var.a = xj.N(eVar, actionBarPopupWindow$ActionBarPopupWindowLayout, view, (int) f, (int) f2);
        a91Var.getRootView().dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        return true;
    }

    @Override
    public final void d(int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                vx0 vx0Var = (vx0) obj3;
                y08 y08Var = (y08) obj2;
                String str = (String) obj;
                if (i != 3) {
                    y08Var.dismiss();
                }
                vx0Var.d.E.D(str, ez6.C(i).toLowerCase(Locale.ROOT), false);
                return;
            default:
                y08 y08Var2 = (y08) obj3;
                w32 w32Var = (w32) obj2;
                String str2 = (String) obj;
                if (i != 3) {
                    y08Var2.dismiss();
                }
                w32Var.getWebViewContainer().D(str2, ez6.C(i).toLowerCase(Locale.ROOT), false);
                return;
        }
    }

    @Override
    public final void e(kj0 kj0Var) {
        Object valueOf;
        Purchase purchase = (Purchase) this.c;
        Runnable runnable = (Runnable) this.d;
        StringBuilder sb = new StringBuilder("BillingController consumeGiftPurchase ");
        sb.append((TLRPC.InputStorePaymentPurpose) this.b);
        sb.append(" ");
        sb.append(purchase.a());
        sb.append(" ");
        sb.append(purchase.b());
        sb.append(" done: ");
        int i = kj0Var.a;
        if (i == 0) {
            valueOf = "OK";
        } else {
            valueOf = Integer.valueOf(i);
        }
        sb.append(valueOf);
        sb.append(" ");
        to9.s(kj0Var.c, sb);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void f(pa9 pa9Var, int i) {
        int i2;
        FrameLayout frameLayout = (FrameLayout) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        int[] iArr = (int[]) this.d;
        if (frameLayout != null) {
            int measuredWidth = frameLayout.getMeasuredWidth();
            int measuredHeight = frameLayout.getMeasuredHeight();
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(pa9Var.getMeasuredWidth(), 1073741824), 0);
            i2 = frameLayout.getMeasuredHeight() + ul.M(8.0f);
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        } else {
            i2 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], to9.w(52.0f, i2, i), true);
    }

    @Override
    public final void g(int i) {
        vj vjVar = (vj) this.b;
        boolean[] zArr = (boolean[]) this.c;
        in6 in6Var = (in6) this.d;
        if (i == 1) {
            vjVar.B(2147483646, 0, zArr[0]);
            ((qy0) in6Var.a).w0.run();
        }
    }

    @Override
    public final void h(ww7 ww7Var, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                xj.g(null, null, 0L, 0L, 0, (ww7) obj3, (ti) obj2, (vi) obj);
                return;
            default:
                xj.g(null, null, 0L, 0L, 0, (ww7) obj3, (cj) obj2, (dj) obj);
                return;
        }
    }

    @Override
    public final void k(hd0 hd0Var) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        qv1 qv1Var = (qv1) this.b;
        switch (b) {
            case 15:
                qd2 qd2Var = (qd2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                int ordinal = hd0Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 3) {
                        if (ordinal != 4) {
                            if (ordinal == 5) {
                                qv1Var.a.Ca(user);
                                return;
                            }
                            return;
                        }
                        qv1Var.c(user);
                        return;
                    }
                    qv1Var.j(qd2Var, user);
                    return;
                }
                qv1Var.n(user, false);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                qd2 qd2Var2 = (qd2) obj;
                int ordinal2 = hd0Var.ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 != 1 && ordinal2 != 2) {
                        if (ordinal2 != 4) {
                            if (ordinal2 == 5) {
                                qv1Var.a.Aa(chat);
                                return;
                            }
                            return;
                        }
                        qv1Var.a(chat);
                        return;
                    }
                    qv1Var.i(qd2Var2, chat, 0, false);
                    return;
                }
                qv1Var.l(chat);
                return;
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        String str = null;
        switch (this.a) {
            case 5:
                Activity activity = (Activity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                cv0 cv0Var = (cv0) this.d;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    activity.startActivity(intent);
                } catch (Exception e) {
                    if4.g(e, true);
                }
                zArr[0] = true;
                Boolean bool = Boolean.FALSE;
                cv0Var.a(bool, bool);
                return;
            case 6:
                boolean[] zArr2 = (boolean[]) this.c;
                JsPromptResult jsPromptResult = (JsPromptResult) this.b;
                fw3 fw3Var = (fw3) this.d;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jsPromptResult.confirm(fw3Var.getText().toString());
                    return;
                }
                return;
            case 8:
                ((boolean[]) this.c)[0] = true;
                ((mkc) this.b).a(Boolean.FALSE);
                ((wd[]) this.d)[0].dismiss();
                return;
            case 17:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                k97 k97Var = (k97) this.c;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.d;
                int i2 = ChatActivityEnterView.W7;
                Activity activity2 = chatActivityEnterView.D3;
                if (activity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                    activity2.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                    chatActivityEnterView.X3 = k97Var;
                    chatActivityEnterView.Y3 = keyboardButtonProto;
                    return;
                }
                vea.B(chatActivityEnterView.R).n0(k97Var, keyboardButtonProto);
                return;
            case 20:
                b32 b32Var = (b32) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i3 = b32Var.N2;
                if (tL_attachMenuBot != null) {
                    TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                    tL_messages_toggleBotInAttachMenu.bot = qh7.s1(i3).q1(user);
                    tL_messages_toggleBotInAttachMenu.enabled = false;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_toggleBotInAttachMenu, new dm(b32Var, tL_attachMenuBot, (byte) 19), 66);
                    return;
                }
                yw6.d0(i3).P1(user.id);
                return;
            case 22:
                u52 u52Var = (u52) this.b;
                s52 s52Var = (s52) this.c;
                ni2 ni2Var = (ni2) this.d;
                TextView textView = u52Var.j0;
                if (s52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i4 = -u52Var.H0;
                    u52Var.H0 = i4;
                    ul.C3(i4, s52Var, null);
                    return;
                }
                String trim = s52Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    str = trim;
                }
                u52Var.E0 = str;
                u52Var.F0 = !ni2Var.b();
                if (TextUtils.isEmpty(u52Var.E0)) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(u52Var.E0);
                    textView.setVisibility(0);
                }
                u52Var.y0();
                wdVar.dismiss();
                u52Var.m0();
                return;
            case 25:
                View view = (View) this.c;
                view.setTag(null);
                ((t82) this.b).l0(view, (to8) this.d, false);
                return;
            case 27:
                lb2 lb2Var = (lb2) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                View view2 = (View) this.d;
                ob2 ob2Var = lb2Var.a.j3;
                if (tL_username.editable) {
                    if (ob2Var.s0 == null) {
                        ob2Var.s0 = Boolean.valueOf(tL_username.active);
                    }
                    tL_username.active = !tL_username.active;
                } else {
                    TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername = new TLRPC.TL_channels_toggleUsername();
                    TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                    TLRPC.Chat chat = ob2Var.Y;
                    tL_inputChannel.channel_id = chat.id;
                    tL_inputChannel.access_hash = chat.access_hash;
                    tL_channels_toggleUsername.channel = tL_inputChannel;
                    tL_channels_toggleUsername.username = tL_username.username;
                    boolean z = tL_username.active;
                    tL_channels_toggleUsername.active = !z;
                    ob2Var.getConnectionsManager().sendRequest(tL_channels_toggleUsername, new zj1(lb2Var, tL_channels_toggleUsername, tL_username, z, (byte) 2));
                    ob2Var.Q.add(tL_username.username);
                    ((yf1) view2).setLoading(true);
                }
                ob2Var.b0();
                return;
            default:
                hc2 hc2Var = (hc2) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.d;
                if (((TLRPC.ChatFull) this.c).hidden_prehistory) {
                    hc2Var.getMessagesController().q5(chat2.id, false);
                }
                hc2Var.d0(chat2, null);
                return;
        }
    }

    @Override
    public final int run() {
        e eVar = (e) this.b;
        String str = (String) this.c;
        ce9 ce9Var = (ce9) this.d;
        int i = -1;
        try {
            Field declaredField = eVar.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            i = declaredField.getInt(eVar);
            ((l96) ce9Var.getLayoutManager()).g1(i, ul.M(60.0f));
            declaredField.setAccessible(false);
            return i;
        } catch (Throwable unused) {
            return i;
        }
    }

    @Override
    public final boolean s(xl3 xl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l7c l7cVar) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
        TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) this.d;
        int i3 = ChatActivityEnterView.W7;
        gw1 gw1Var = chatActivityEnterView.E3;
        TLRPC.Message message = ((k97) this.c).k;
        long j = message.from_id.user_id;
        long j2 = message.via_bot_id;
        if (j2 != 0) {
            j = j2;
        }
        TLRPC.User X1 = qh7.s1(chatActivityEnterView.S.a).X1(Long.valueOf(j));
        if (X1 == null) {
            xl3Var.finishFragment();
            return true;
        }
        long j3 = ((fk7) arrayList.get(0)).a;
        yw6 d0 = yw6.d0(chatActivityEnterView.R);
        d0.U1(j3, 0L, "@" + ijc.p(X1) + " " + tL_inlineButtonTypeSwitchInline.query, null, null, null, null, 0L, true, false, null);
        if (j3 != chatActivityEnterView.F3) {
            if (!ai3.B(j3)) {
                Bundle bundle = new Bundle();
                if (ai3.D(j3)) {
                    bundle.putLong("user_id", j3);
                } else {
                    bundle.putLong("chat_id", -j3);
                }
                if (qh7.s1(chatActivityEnterView.S.a).C(bundle, xl3Var, null, null)) {
                    if (gw1Var.presentFragment(new gw1(bundle), true)) {
                        if (!ul.Q1()) {
                            gw1Var.removeSelfFromStack();
                        }
                    } else {
                        xl3Var.finishFragment();
                        return true;
                    }
                }
                return true;
            }
            xl3Var.finishFragment();
            return true;
        }
        xl3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean u(xl3 xl3Var) {
        return false;
    }

    public we(boolean[] zArr, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = zArr;
        this.b = obj;
        this.d = obj2;
    }

    @Override
    public final void j() {
    }

    @Override
    public final void o(float f) {
    }

    @Override
    public final void run(long j) {
        ((lf2) this.b).k0((TLRPC.TL_inputCheckPasswordSRP) this.c, (TwoStepVerificationActivity) this.d, j);
    }
}
