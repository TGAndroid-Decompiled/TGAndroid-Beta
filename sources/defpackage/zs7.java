package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;
public abstract class zs7 {
    public static my0 a;

    public static d41 a() {
        Context context;
        Context context2;
        e S = LaunchActivity.S();
        HashSet hashSet = wx0.b1;
        if (!hashSet.isEmpty()) {
            Iterator it = hashSet.iterator();
            wx0 wx0Var = null;
            while (it.hasNext()) {
                wx0 wx0Var2 = (wx0) it.next();
                if (wx0Var2.a1) {
                    wx0Var = wx0Var2;
                }
            }
            if (wx0Var != null) {
                if (S != null && S.getParentActivity() != null) {
                    context2 = S.getParentActivity();
                } else {
                    context2 = LaunchActivity.H1;
                    if (context2 == null) {
                        context2 = a.b;
                    }
                }
                return new d41(o21.a(context2), null);
            }
        }
        HashSet hashSet2 = o.d1;
        if (!hashSet2.isEmpty()) {
            Iterator it2 = hashSet2.iterator();
            o oVar = null;
            while (it2.hasNext()) {
                o oVar2 = (o) it2.next();
                if (oVar2.W) {
                    oVar = oVar2;
                }
            }
            if (oVar != null) {
                if (S != null && S.getParentActivity() != null) {
                    context = S.getParentActivity();
                } else {
                    context = LaunchActivity.H1;
                    if (context == null) {
                        context = a.b;
                    }
                }
                return new d41(o21.a(context), null);
            }
        }
        if (S != null && S.getLastSheet() != null && S.getLastSheet().j() != null) {
            return S.getLastSheet().j();
        }
        return d41.b0(S);
    }

    public static void b(boolean z, int i, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, TLRPC.UrlAuthResult urlAuthResult, String str, TLRPC.UrlAuthResult urlAuthResult2, String str2, boolean z2, qw0 qw0Var) {
        final Context context;
        wqb wqbVar;
        String str3;
        boolean z3;
        ?? r8;
        boolean z4;
        xnb xnbVar;
        String str4;
        c61 c61Var;
        c61 c61Var2;
        ArrayList arrayList;
        e S;
        String str5;
        e S2;
        Context context2;
        if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
            TLRPC.TL_urlAuthResultAccepted tL_urlAuthResultAccepted = (TLRPC.TL_urlAuthResultAccepted) urlAuthResult;
            if (qw0Var == null || (!TextUtils.isEmpty(tL_messages_requestUrlAuth.in_app_origin) && TextUtils.equals(qw0Var.getOriginHost(), tL_messages_requestUrlAuth.in_app_origin))) {
                if (!TextUtils.isEmpty(tL_urlAuthResultAccepted.url)) {
                    if (qw0Var != null) {
                        qw0Var.v("oauth_result_confirmed", qw0.x(tL_urlAuthResultAccepted.url, "result_url"));
                        return;
                    }
                    e S3 = LaunchActivity.S();
                    if (S3 != null) {
                        m11.w(S3.getContext(), tL_urlAuthResultAccepted.url, true);
                        return;
                    }
                    return;
                }
                boolean z5 = urlAuthResult2 instanceof TLRPC.TL_urlAuthResultRequest;
                if (z5) {
                    TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) urlAuthResult2;
                    if (tL_urlAuthResultRequest.is_app) {
                        str5 = !TextUtils.isEmpty(tL_urlAuthResultRequest.verified_app_name) ? tL_urlAuthResultRequest.verified_app_name : nd6.M0(2131743448, null);
                    } else {
                        str5 = tL_urlAuthResultRequest.domain;
                    }
                } else {
                    str5 = null;
                }
                if (!TextUtils.isEmpty(str5)) {
                    a().I(2131623990, nd6.M0(2131753087, null), hm.L2(brb.w0(null, brb.xj, false), nd6.a0(null, null, z5 && ((TLRPC.TL_urlAuthResultRequest) urlAuthResult2).request_phone_number && !z2 ? 2131753086 : 2131753088, str5))).j();
                }
                if (qw0Var != null) {
                    qw0Var.v("oauth_result_confirmed", qw0.x(null, "result_url"));
                } else if (z && (S2 = LaunchActivity.S()) != null && (context2 = S2.getContext()) != null) {
                    hm.d3(new xg1(context2, (byte) 5), 800L);
                }
            }
        } else if (urlAuthResult instanceof TLRPC.TL_urlAuthResultDefault) {
            if (qw0Var != null) {
                return;
            }
            if (!TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                e S4 = LaunchActivity.S();
                if (S4 != null) {
                    jk.n0(S4, tL_messages_requestUrlAuth.url, false, urlAuthResult2 == null);
                }
            } else if (!TextUtils.isEmpty(str) && (S = LaunchActivity.S()) != null) {
                jk.n0(S, str, false, urlAuthResult2 == null);
            }
        } else if (urlAuthResult instanceof TLRPC.TL_urlAuthResultRequest) {
            final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) urlAuthResult;
            final e S5 = LaunchActivity.S();
            if (S5 == null || (context = S5.getContext()) == null) {
                return;
            }
            wqb resourceProvider = S5.getResourceProvider();
            my0 h = mk9.h(1, S5.getResourceProvider(), context, false);
            FrameLayout frameLayout = new FrameLayout(context);
            h.O = frameLayout;
            ArrayList arrayList2 = new ArrayList();
            boolean isTestBackend = ConnectionsManager.getInstance(i).isTestBackend();
            arrayList2.clear();
            for (int i2 = 0; i2 < 4; i2++) {
                if (aec.h(i2).o() && ConnectionsManager.getInstance(i2).isTestBackend() == isTestBackend) {
                    arrayList2.add(Integer.valueOf(i2));
                }
            }
            Collections.sort(arrayList2, new jo7((byte) 1));
            boolean z6 = tL_messages_requestUrlAuth.peer != null;
            boolean z7 = tL_urlAuthResultRequest2.is_app;
            FrameLayout frameLayout2 = new FrameLayout(context);
            FrameLayout frameLayout3 = new FrameLayout(context);
            int L = hm.L(14.0f);
            int i3 = brb.i5;
            Drawable b0 = brb.b0(L, S5.getThemedColor(i3));
            wrb M = asb.M(i3);
            frameLayout3.setBackground(b0);
            asb.j(frameLayout3, b0, M, null, resourceProvider);
            df0 df0Var = new df0(context);
            df0Var.setRoundRadius(hm.L(14.0f));
            df0Var.getImageReceiver().B0 = true;
            rc0 rc0Var = new rc0((wqb) null);
            final int[] iArr = {i};
            TLRPC.User f = aec.h(iArr[0]).f();
            rc0Var.q(f);
            df0Var.g(f, rc0Var);
            frameLayout3.addView(df0Var, dve.e(28, 28, 115));
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = brb.r5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            asb.s(imageView, i4, resourceProvider, mode);
            imageView.setImageResource(2131230874);
            frameLayout3.addView(imageView, dve.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, dve.e(52, 28, 17));
            ArrayList arrayList3 = arrayList2;
            frameLayout2.setPadding(hm.L(8.0f), hm.L(4.0f), hm.L(8.0f), 0);
            frameLayout.addView(frameLayout2, dve.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
            s1f.a(frameLayout2);
            if (arrayList3.size() <= 1 || tL_messages_requestUrlAuth.peer != null) {
                frameLayout2.setVisibility(8);
            }
            LinearLayout j = mk9.j(context, 1);
            frameLayout.addView(j, dve.e(-1, -1, 119));
            df0 df0Var2 = new df0(context);
            df0Var2.setRoundRadius(hm.L(40.0f));
            rc0 rc0Var2 = new rc0((wqb) null);
            rc0Var2.q(tL_urlAuthResultRequest2.bot);
            df0Var2.g(tL_urlAuthResultRequest2.bot, rc0Var2);
            j.addView(df0Var2, dve.t(80, 80, 49, 0, 21, 0, 16));
            if (tL_urlAuthResultRequest2.is_app) {
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.verified_app_name)) {
                    wqbVar = null;
                    str3 = nd6.M0(2131743448, null);
                } else {
                    str3 = tL_urlAuthResultRequest2.verified_app_name;
                    wqbVar = null;
                }
            } else {
                wqbVar = null;
                str3 = tL_urlAuthResultRequest2.domain;
            }
            int i5 = brb.j5;
            TextView b = k3f.b(context, 20.0f, i5, true, wqbVar);
            b.setGravity(17);
            final String str6 = str3;
            b.setText(hm.M2(nd6.a0(null, null, 2131753074, str3), brb.Fi, S5.getResourceProvider(), null, false));
            j.addView(b, dve.s(-1, -2, 49, 32.0f, 0.0f, 32.0f, 9.66f));
            TextView b2 = k3f.b(context, 14.0f, i5, false, null);
            b2.setGravity(17);
            b2.setText(hm.S2(nd6.M0(z7 ? 2131753095 : z6 ? 2131753093 : 2131753075, null)));
            j.addView(b2, dve.t(-1, -2, 49, 32, 0, 32, 24));
            if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) && TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                z3 = z7;
            } else {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setClipToPadding(false);
                linearLayout.setClipChildren(false);
                linearLayout.setOrientation(1);
                int L2 = hm.L(16.0f);
                int i6 = brb.d6;
                Drawable d0 = brb.d0(L2, S5.getThemedColor(i6));
                wrb M2 = asb.M(i6);
                linearLayout.setBackground(d0);
                asb.j(linearLayout, d0, M2, null, resourceProvider);
                j.addView(linearLayout, dve.t(-1, -2, 55, 9, -3, 9, -3));
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser)) {
                    z3 = z7;
                } else {
                    LinearLayout j2 = mk9.j(context, 0);
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setImageResource(2131232029);
                    asb.s(imageView2, i5, resourceProvider, mode);
                    j2.addView(imageView2, dve.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    j2.addView(linearLayout2, dve.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b3 = k3f.b(context, 16.0f, i5, false, null);
                    b3.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) ? "—" : tL_urlAuthResultRequest2.platform);
                    linearLayout2.addView(b3, dve.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    TextView b4 = k3f.b(context, 13.0f, brb.y6, false, null);
                    b4.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) ? "—" : tL_urlAuthResultRequest2.browser);
                    z3 = z7;
                    linearLayout2.addView(b4, dve.r(-1, -2, 55));
                    linearLayout.addView(j2, dve.o(-1, -2));
                }
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                    r8 = 0;
                    z4 = false;
                } else {
                    LinearLayout j3 = mk9.j(context, 0);
                    ImageView imageView3 = new ImageView(context);
                    imageView3.setImageResource(2131232035);
                    asb.s(imageView3, i5, resourceProvider, mode);
                    j3.addView(imageView3, dve.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(1);
                    j3.addView(linearLayout3, dve.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b5 = k3f.b(context, 16.0f, i5, false, null);
                    b5.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.region) ? "—" : tL_urlAuthResultRequest2.region);
                    linearLayout3.addView(b5, dve.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    r8 = 0;
                    z4 = false;
                    TextView b6 = k3f.b(context, 13.0f, brb.y6, false, null);
                    b6.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.ip) ? "—" : nd6.a0(null, null, 2131753094, tL_urlAuthResultRequest2.ip));
                    linearLayout3.addView(b6, dve.r(-1, -2, 55));
                    linearLayout.addView(j3, dve.o(-1, -2));
                }
                TextView b7 = k3f.b(context, 14.0f, brb.y6, z4, r8);
                b7.setText(nd6.M0(2131753092, r8));
                j.addView(b7, dve.t(-1, -2, 55, 22, 5, 22, 20));
            }
            if (tL_urlAuthResultRequest2.request_write_access) {
                FrameLayout frameLayout4 = new FrameLayout(context);
                int L3 = hm.L(16.0f);
                int i7 = brb.d6;
                InsetDrawable d02 = brb.d0(L3, S5.getThemedColor(i7));
                wrb M3 = asb.M(i7);
                frameLayout4.setBackground(d02);
                asb.j(frameLayout4, d02, M3, null, resourceProvider);
                xnb xnbVar2 = new xnb(context, S5.getResourceProvider());
                xnbVar2.f(nd6.M0(2131753097, null), true, false);
                int themedColor = S5.getThemedColor(i7);
                int i8 = brb.i6;
                hg0 Z = brb.Z(themedColor, S5.getThemedColor(i8), 16, 16);
                wrb M4 = asb.M(i7);
                wrb M5 = asb.M(i8);
                xnbVar2.setBackground(Z);
                asb.j(xnbVar2, Z, M4, M5, resourceProvider);
                xnbVar2.setOnClickListener(new b97(xnbVar2, (byte) 2));
                frameLayout4.addView(xnbVar2, dve.e(-1, -1, 119));
                j.addView(frameLayout4, dve.t(-1, -2, 7, 9, -3, 9, -3));
                TextView b8 = k3f.b(context, 14.0f, brb.y6, false, null);
                b8.setText(nd6.a0(null, null, 2131753096, nec.r(tL_urlAuthResultRequest2.bot)));
                j.addView(b8, dve.t(-1, -2, 55, 22, 6, 22, 20));
                xnbVar = xnbVar2;
            } else {
                xnbVar = null;
            }
            LinearLayout j4 = mk9.j(context, 0);
            c61 c61Var3 = new c61(S5.getResourceProvider(), context, true);
            c61Var3.setRoundRadius(24);
            int i9 = brb.p7;
            c61Var3.setColor(S5.getThemedColor(i9));
            if (c61Var3.getBackground() != null) {
                Drawable background = c61Var3.getBackground();
                wrb M6 = asb.M(i9);
                c61Var3.setBackground(background);
                str4 = null;
                asb.j(c61Var3, background, M6, null, resourceProvider);
            } else {
                str4 = null;
            }
            c61Var3.setText(nd6.M0(2131751537, str4));
            j4.addView(c61Var3, dve.q(-1, 48, 1.0f, 119, 0, 0, 5, 0));
            c61 c61Var4 = new c61(S5.getResourceProvider(), context, true);
            c61Var4.setRoundRadius(24);
            c61Var4.setText(nd6.M0(2131753085, null));
            j4.addView(c61Var4, dve.q(-1, 48, 1.0f, 119, 5, 0, 0, 0));
            j.addView(j4, dve.t(-1, -2, 7, 12, 12, 12, 8));
            h.z0 = new ys7(c61Var4);
            boolean[] zArr = {false};
            my0[] my0VarArr = {null};
            TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = {null};
            h.u0(brb.a7);
            String[] strArr = {str2};
            xnb xnbVar3 = xnbVar;
            ws7 ws7Var = new ws7(iArr, c61Var4, c61Var3, tL_messages_requestUrlAuth, h, z, str, urlAuthResult2, strArr, z2, qw0Var, str6, resourceProvider);
            c61 c61Var5 = c61Var4;
            c61 c61Var6 = c61Var3;
            if (tL_urlAuthResultRequest2.user_id_hint != 0 && aec.h(i).e() != tL_urlAuthResultRequest2.user_id_hint) {
                int size = arrayList3.size();
                int i10 = 0;
                while (i10 < size) {
                    arrayList = arrayList3;
                    Object obj = arrayList.get(i10);
                    i10++;
                    Integer num = (Integer) obj;
                    c61Var = c61Var5;
                    c61Var2 = c61Var6;
                    if (aec.h(num.intValue()).e() == tL_urlAuthResultRequest2.user_id_hint) {
                        ws7Var.a(num);
                        break;
                    }
                    c61Var6 = c61Var2;
                    c61Var5 = c61Var;
                    arrayList3 = arrayList;
                }
            }
            c61Var = c61Var5;
            c61Var2 = c61Var6;
            arrayList = arrayList3;
            frameLayout2.setOnClickListener(new ni(h, frameLayout3, arrayList, iArr, ws7Var, (byte) 10));
            boolean[] zArr2 = new boolean[1];
            final c61 c61Var7 = c61Var2;
            final c61 c61Var8 = c61Var;
            c61Var7.setOnClickListener(new t73(c61Var8, tL_messages_requestUrlAuth, zArr2, h, c61Var7, qw0Var, i));
            final boolean[] zArr3 = new boolean[1];
            final uf ufVar = new uf(tL_urlAuthResultRequest2, strArr, context, i, new xs7(c61Var8, c61Var7, tL_urlAuthResultRequest2, inputtonconnectoauthsessionArr, tL_messages_requestUrlAuth, strArr, xnbVar3, zArr3, zArr, iArr, zArr2, h, str6, resourceProvider, z, str, qw0Var), S5, (byte) 7);
            final boolean z8 = z6;
            final boolean z9 = z3;
            c61Var8.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    String str7;
                    if (!c61.this.R && !c61Var7.R) {
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                        boolean z10 = tL_urlAuthResultRequest3.request_phone_number;
                        final uf ufVar2 = ufVar;
                        if (z10) {
                            TLRPC.User f2 = aec.h(iArr[0]).f();
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S5.getResourceProvider(), context);
                            String M0 = nd6.M0(2131753081, null);
                            ie ieVar = alertDialog$Builder.a;
                            ieVar.S = M0;
                            if (z8 && !z9) {
                                str7 = nec.r(tL_urlAuthResultRequest3.bot);
                            } else {
                                str7 = str6;
                            }
                            o98 f3 = o98.f();
                            ieVar.U = hm.S2(nd6.a0(null, null, 2131753078, str7, f3.e("+" + f2.phone).replaceAll(" ", " ")));
                            String M02 = nd6.M0(2131753079, null);
                            final boolean[] zArr4 = zArr3;
                            alertDialog$Builder.g(M02, new fe() {
                                @Override
                                public final void v(ie ieVar2, int i11) {
                                    byte b9 = r3;
                                    uf ufVar3 = ufVar2;
                                    boolean[] zArr5 = zArr4;
                                    switch (b9) {
                                        case 0:
                                            zArr5[0] = false;
                                            ufVar3.run();
                                            return;
                                        default:
                                            zArr5[0] = true;
                                            ufVar3.run();
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.j(nd6.M0(2131753080, null), new fe() {
                                @Override
                                public final void v(ie ieVar2, int i11) {
                                    byte b9 = r3;
                                    uf ufVar3 = ufVar2;
                                    boolean[] zArr5 = zArr4;
                                    switch (b9) {
                                        case 0:
                                            zArr5[0] = false;
                                            ufVar3.run();
                                            return;
                                        default:
                                            zArr5[0] = true;
                                            ufVar3.run();
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.c(-2);
                            alertDialog$Builder.o();
                            return;
                        }
                        ufVar2.run();
                    }
                }
            });
            h.setOnDismissListener(new mv0(zArr, inputtonconnectoauthsessionArr, my0VarArr, new my0[1]));
            my0 my0Var = a;
            if (my0Var != null) {
                my0Var.dismiss();
                a = null;
            }
            p55 p55Var = new p55(tL_urlAuthResultRequest2, h, my0VarArr, context, iArr, resourceProvider, zArr, inputtonconnectoauthsessionArr, ufVar);
            if (tL_urlAuthResultRequest2.match_codes_first && !tL_urlAuthResultRequest2.match_codes.isEmpty() && TextUtils.isEmpty(strArr[0])) {
                a = c(context, i, tL_urlAuthResultRequest2.match_codes, str6, new vs7(context, strArr, tL_messages_requestUrlAuth, i, p55Var, str6, resourceProvider), false, new v56(zArr2, qw0Var, tL_messages_requestUrlAuth, i, (byte) 15), S5.getResourceProvider());
            } else {
                p55Var.run();
            }
        }
    }

    public static my0 c(Context context, int i, ArrayList arrayList, String str, rfc rfcVar, boolean z, Runnable runnable, wqb wqbVar) {
        int i2;
        int i3;
        ac1 ac1Var;
        int i4;
        my0[] my0VarArr = new my0[1];
        my0 h = mk9.h(1, null, context, false);
        LinearLayout j = mk9.j(context, 1);
        h.O = j;
        TextView textView = new TextView(context);
        textView.setTypeface(hm.o());
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        asb.X(textView, brb.G6, wqbVar);
        j.addView(textView, dve.t(-1, -2, 1, 0, 25, 0, 19));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, hm.L(19.0f), 0, hm.L(19.0f));
        j.addView(linearLayout, dve.t(-1, -2, 1, 0, 0, 0, 0));
        if (ConnectionsManager.getInstance(i).isTestBackend()) {
            i2 = 0;
            while (i2 < 4) {
                if (aec.h(i2).o() && !ConnectionsManager.getInstance(i2).isTestBackend()) {
                    break;
                }
                i2++;
            }
        }
        i2 = i;
        df0[] df0VarArr = new df0[arrayList.size()];
        boolean z2 = true;
        int i5 = 0;
        while (i5 < arrayList.size()) {
            String str2 = (String) arrayList.get(i5);
            FrameLayout frameLayout = new FrameLayout(context);
            int L = hm.L(70.0f);
            int i6 = brb.G6;
            my0 my0Var = h;
            int i7 = i5;
            ShapeDrawable K = brb.K(L, brb.p1(0.05f, brb.v0(i6, wqbVar)));
            wrb K2 = asb.K(0.05f, i6);
            frameLayout.setBackground(K);
            asb.j(frameLayout, K, K2, null, wqbVar);
            qw3 f = uw3.f(str2);
            if (f == null) {
                ac1Var = new ac1(new qnb(str2, 30.0f, hm.o()), wqbVar, (byte) 3);
                z2 = false;
            } else {
                ac1Var = f;
            }
            df0 df0Var = new df0(context);
            df0VarArr[i7] = df0Var;
            df0Var.getImageReceiver().d = i2;
            df0Var.k(null, null, null, null, ac1Var, null);
            op7.i(df0Var);
            frameLayout.addView(df0Var, dve.e(40, 40, 17));
            if (i7 == 0) {
                i4 = 0;
            } else {
                i4 = 24;
            }
            linearLayout.addView(frameLayout, dve.t(70, 70, 16, i4, 0, 0, 0));
            s1f.a(frameLayout);
            frameLayout.setOnClickListener(new ey4(my0VarArr, rfcVar, str2, (byte) 10));
            i5 = i7 + 1;
            h = my0Var;
        }
        my0 my0Var2 = h;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
        iu6.d0(i2).m0(tL_inputStickerSetShortName, null, false, false, new i45(arrayList, df0VarArr, (byte) 12));
        if (z2) {
            i3 = 2131753076;
        } else {
            i3 = 2131753077;
        }
        textView.setText(nd6.M0(i3, null));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 12.0f);
        asb.X(textView2, brb.y6, wqbVar);
        textView2.setText(hm.M2(nd6.a0(null, null, 2131753084, str), brb.Fi, null, null, false));
        j.addView(textView2, dve.t(-1, -2, 1, 0, 23, 0, 11));
        c61 i8 = yqb.i(24, wqbVar, context, true);
        if (z) {
            i8.e();
            i8.setText(nd6.M0(2131752538, null));
        } else {
            int i9 = brb.p7;
            i8.setColor(brb.v0(i9, wqbVar));
            if (i8.getBackground() != null) {
                Drawable background = i8.getBackground();
                wrb M = asb.M(i9);
                i8.setBackground(background);
                asb.j(i8, background, M, null, wqbVar);
            }
            i8.setText(nd6.M0(2131751537, null));
        }
        j.addView(i8, dve.t(-1, 48, 7, 12, 12, 12, 12));
        i8.setOnClickListener(new ey4(i8, my0VarArr, runnable, (byte) 11));
        my0Var2.show();
        my0VarArr[0] = my0Var2;
        return my0Var2;
    }
}
