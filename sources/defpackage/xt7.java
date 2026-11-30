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
public abstract class xt7 {
    public static nx0 a;

    public static e31 a() {
        Context context;
        Context context2;
        e S = LaunchActivity.S();
        HashSet hashSet = xw0.b1;
        if (!hashSet.isEmpty()) {
            Iterator it = hashSet.iterator();
            xw0 xw0Var = null;
            while (it.hasNext()) {
                xw0 xw0Var2 = (xw0) it.next();
                if (xw0Var2.a1) {
                    xw0Var = xw0Var2;
                }
            }
            if (xw0Var != null) {
                if (S != null && S.getParentActivity() != null) {
                    context2 = S.getParentActivity();
                } else {
                    context2 = LaunchActivity.H1;
                    if (context2 == null) {
                        context2 = a.b;
                    }
                }
                return new e31(p11.a(context2), null);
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
                return new e31(p11.a(context), null);
            }
        }
        if (S != null && S.getLastSheet() != null && S.getLastSheet().j() != null) {
            return S.getLastSheet().j();
        }
        return e31.b0(S);
    }

    public static void b(boolean z, int i, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, TLRPC.UrlAuthResult urlAuthResult, String str, TLRPC.UrlAuthResult urlAuthResult2, String str2, boolean z2, rv0 rv0Var) {
        final Context context;
        trb trbVar;
        String str3;
        boolean z3;
        ?? r8;
        boolean z4;
        tob tobVar;
        String str4;
        d51 d51Var;
        d51 d51Var2;
        ArrayList arrayList;
        e S;
        String str5;
        e S2;
        Context context2;
        if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
            TLRPC.TL_urlAuthResultAccepted tL_urlAuthResultAccepted = (TLRPC.TL_urlAuthResultAccepted) urlAuthResult;
            if (rv0Var == null || (!TextUtils.isEmpty(tL_messages_requestUrlAuth.in_app_origin) && TextUtils.equals(rv0Var.getOriginHost(), tL_messages_requestUrlAuth.in_app_origin))) {
                if (!TextUtils.isEmpty(tL_urlAuthResultAccepted.url)) {
                    if (rv0Var != null) {
                        rv0Var.v("oauth_result_confirmed", rv0.x(tL_urlAuthResultAccepted.url, "result_url"));
                        return;
                    }
                    e S3 = LaunchActivity.S();
                    if (S3 != null) {
                        n01.w(S3.getContext(), tL_urlAuthResultAccepted.url, true);
                        return;
                    }
                    return;
                }
                boolean z5 = urlAuthResult2 instanceof TLRPC.TL_urlAuthResultRequest;
                if (z5) {
                    TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) urlAuthResult2;
                    if (tL_urlAuthResultRequest.is_app) {
                        str5 = !TextUtils.isEmpty(tL_urlAuthResultRequest.verified_app_name) ? tL_urlAuthResultRequest.verified_app_name : xd6.M0(2131743472, null);
                    } else {
                        str5 = tL_urlAuthResultRequest.domain;
                    }
                } else {
                    str5 = null;
                }
                if (!TextUtils.isEmpty(str5)) {
                    a().I(2131623990, xd6.M0(2131753111, null), hl.M2(xrb.w0(null, xrb.xj, false), xd6.a0(null, null, z5 && ((TLRPC.TL_urlAuthResultRequest) urlAuthResult2).request_phone_number && !z2 ? 2131753110 : 2131753112, str5))).j();
                }
                if (rv0Var != null) {
                    rv0Var.v("oauth_result_confirmed", rv0.x(null, "result_url"));
                } else if (z && (S2 = LaunchActivity.S()) != null && (context2 = S2.getContext()) != null) {
                    hl.e3(new zf1(context2, (byte) 5), 800L);
                }
            }
        } else if (urlAuthResult instanceof TLRPC.TL_urlAuthResultDefault) {
            if (rv0Var != null) {
                return;
            }
            if (!TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                e S4 = LaunchActivity.S();
                if (S4 != null) {
                    jj.n0(S4, tL_messages_requestUrlAuth.url, false, urlAuthResult2 == null);
                }
            } else if (!TextUtils.isEmpty(str) && (S = LaunchActivity.S()) != null) {
                jj.n0(S, str, false, urlAuthResult2 == null);
            }
        } else if (urlAuthResult instanceof TLRPC.TL_urlAuthResultRequest) {
            final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) urlAuthResult;
            final e S5 = LaunchActivity.S();
            if (S5 == null || (context = S5.getContext()) == null) {
                return;
            }
            trb resourceProvider = S5.getResourceProvider();
            nx0 h = jl9.h(1, S5.getResourceProvider(), context, false);
            FrameLayout frameLayout = new FrameLayout(context);
            h.O = frameLayout;
            ArrayList arrayList2 = new ArrayList();
            boolean isTestBackend = ConnectionsManager.getInstance(i).isTestBackend();
            arrayList2.clear();
            for (int i2 = 0; i2 < 4; i2++) {
                if (wec.h(i2).o() && ConnectionsManager.getInstance(i2).isTestBackend() == isTestBackend) {
                    arrayList2.add(Integer.valueOf(i2));
                }
            }
            Collections.sort(arrayList2, new xo7((byte) 1));
            boolean z6 = tL_messages_requestUrlAuth.peer != null;
            boolean z7 = tL_urlAuthResultRequest2.is_app;
            FrameLayout frameLayout2 = new FrameLayout(context);
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = hl.M(14.0f);
            int i3 = xrb.i5;
            Drawable b0 = xrb.b0(M, S5.getThemedColor(i3));
            rsb M2 = vsb.M(i3);
            frameLayout3.setBackground(b0);
            vsb.j(frameLayout3, b0, M2, null, resourceProvider);
            de0 de0Var = new de0(context);
            de0Var.setRoundRadius(hl.M(14.0f));
            de0Var.getImageReceiver().B0 = true;
            rb0 rb0Var = new rb0((trb) null);
            final int[] iArr = {i};
            TLRPC.User f = wec.h(iArr[0]).f();
            rb0Var.q(f);
            de0Var.g(f, rb0Var);
            frameLayout3.addView(de0Var, rwe.e(28, 28, 115));
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = xrb.r5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            vsb.s(imageView, i4, resourceProvider, mode);
            imageView.setImageResource(2131230876);
            frameLayout3.addView(imageView, rwe.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, rwe.e(52, 28, 17));
            ArrayList arrayList3 = arrayList2;
            frameLayout2.setPadding(hl.M(8.0f), hl.M(4.0f), hl.M(8.0f), 0);
            frameLayout.addView(frameLayout2, rwe.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
            c3f.a(frameLayout2);
            if (arrayList3.size() <= 1 || tL_messages_requestUrlAuth.peer != null) {
                frameLayout2.setVisibility(8);
            }
            LinearLayout i5 = jl9.i(context, 1);
            frameLayout.addView(i5, rwe.e(-1, -1, 119));
            de0 de0Var2 = new de0(context);
            de0Var2.setRoundRadius(hl.M(40.0f));
            rb0 rb0Var2 = new rb0((trb) null);
            rb0Var2.q(tL_urlAuthResultRequest2.bot);
            de0Var2.g(tL_urlAuthResultRequest2.bot, rb0Var2);
            i5.addView(de0Var2, rwe.t(80, 80, 49, 0, 21, 0, 16));
            if (tL_urlAuthResultRequest2.is_app) {
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.verified_app_name)) {
                    trbVar = null;
                    str3 = xd6.M0(2131743472, null);
                } else {
                    str3 = tL_urlAuthResultRequest2.verified_app_name;
                    trbVar = null;
                }
            } else {
                trbVar = null;
                str3 = tL_urlAuthResultRequest2.domain;
            }
            int i6 = xrb.j5;
            TextView b = r4f.b(context, 20.0f, i6, true, trbVar);
            b.setGravity(17);
            final String str6 = str3;
            b.setText(hl.N2(xd6.a0(null, null, 2131753098, str3), xrb.Fi, S5.getResourceProvider(), null, false));
            i5.addView(b, rwe.s(-1, -2, 49, 32.0f, 0.0f, 32.0f, 9.66f));
            TextView b2 = r4f.b(context, 14.0f, i6, false, null);
            b2.setGravity(17);
            b2.setText(hl.T2(xd6.M0(z7 ? 2131753119 : z6 ? 2131753117 : 2131753099, null)));
            i5.addView(b2, rwe.t(-1, -2, 49, 32, 0, 32, 24));
            if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) && TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                z3 = z7;
            } else {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setClipToPadding(false);
                linearLayout.setClipChildren(false);
                linearLayout.setOrientation(1);
                int M3 = hl.M(16.0f);
                int i7 = xrb.d6;
                Drawable d0 = xrb.d0(M3, S5.getThemedColor(i7));
                rsb M4 = vsb.M(i7);
                linearLayout.setBackground(d0);
                vsb.j(linearLayout, d0, M4, null, resourceProvider);
                i5.addView(linearLayout, rwe.t(-1, -2, 55, 9, -3, 9, -3));
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser)) {
                    z3 = z7;
                } else {
                    LinearLayout i8 = jl9.i(context, 0);
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setImageResource(2131232031);
                    vsb.s(imageView2, i6, resourceProvider, mode);
                    i8.addView(imageView2, rwe.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    i8.addView(linearLayout2, rwe.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b3 = r4f.b(context, 16.0f, i6, false, null);
                    b3.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) ? "—" : tL_urlAuthResultRequest2.platform);
                    linearLayout2.addView(b3, rwe.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    TextView b4 = r4f.b(context, 13.0f, xrb.y6, false, null);
                    b4.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) ? "—" : tL_urlAuthResultRequest2.browser);
                    z3 = z7;
                    linearLayout2.addView(b4, rwe.r(-1, -2, 55));
                    linearLayout.addView(i8, rwe.o(-1, -2));
                }
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                    r8 = 0;
                    z4 = false;
                } else {
                    LinearLayout i9 = jl9.i(context, 0);
                    ImageView imageView3 = new ImageView(context);
                    imageView3.setImageResource(2131232037);
                    vsb.s(imageView3, i6, resourceProvider, mode);
                    i9.addView(imageView3, rwe.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(1);
                    i9.addView(linearLayout3, rwe.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b5 = r4f.b(context, 16.0f, i6, false, null);
                    b5.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.region) ? "—" : tL_urlAuthResultRequest2.region);
                    linearLayout3.addView(b5, rwe.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    r8 = 0;
                    z4 = false;
                    TextView b6 = r4f.b(context, 13.0f, xrb.y6, false, null);
                    b6.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.ip) ? "—" : xd6.a0(null, null, 2131753118, tL_urlAuthResultRequest2.ip));
                    linearLayout3.addView(b6, rwe.r(-1, -2, 55));
                    linearLayout.addView(i9, rwe.o(-1, -2));
                }
                TextView b7 = r4f.b(context, 14.0f, xrb.y6, z4, r8);
                b7.setText(xd6.M0(2131753116, r8));
                i5.addView(b7, rwe.t(-1, -2, 55, 22, 5, 22, 20));
            }
            if (tL_urlAuthResultRequest2.request_write_access) {
                FrameLayout frameLayout4 = new FrameLayout(context);
                int M5 = hl.M(16.0f);
                int i10 = xrb.d6;
                InsetDrawable d02 = xrb.d0(M5, S5.getThemedColor(i10));
                rsb M6 = vsb.M(i10);
                frameLayout4.setBackground(d02);
                vsb.j(frameLayout4, d02, M6, null, resourceProvider);
                tob tobVar2 = new tob(context, S5.getResourceProvider());
                tobVar2.f(xd6.M0(2131753121, null), true, false);
                int themedColor = S5.getThemedColor(i10);
                int i11 = xrb.i6;
                hf0 Z = xrb.Z(themedColor, S5.getThemedColor(i11), 16, 16);
                rsb M7 = vsb.M(i10);
                rsb M8 = vsb.M(i11);
                tobVar2.setBackground(Z);
                vsb.j(tobVar2, Z, M7, M8, resourceProvider);
                tobVar2.setOnClickListener(new tt7(tobVar2, (byte) 0));
                frameLayout4.addView(tobVar2, rwe.e(-1, -1, 119));
                i5.addView(frameLayout4, rwe.t(-1, -2, 7, 9, -3, 9, -3));
                TextView b8 = r4f.b(context, 14.0f, xrb.y6, false, null);
                b8.setText(xd6.a0(null, null, 2131753120, jfc.r(tL_urlAuthResultRequest2.bot)));
                i5.addView(b8, rwe.t(-1, -2, 55, 22, 6, 22, 20));
                tobVar = tobVar2;
            } else {
                tobVar = null;
            }
            LinearLayout i12 = jl9.i(context, 0);
            d51 d51Var3 = new d51(S5.getResourceProvider(), context, true);
            d51Var3.setRoundRadius(24);
            int i13 = xrb.p7;
            d51Var3.setColor(S5.getThemedColor(i13));
            if (d51Var3.getBackground() != null) {
                Drawable background = d51Var3.getBackground();
                rsb M9 = vsb.M(i13);
                d51Var3.setBackground(background);
                str4 = null;
                vsb.j(d51Var3, background, M9, null, resourceProvider);
            } else {
                str4 = null;
            }
            d51Var3.setText(xd6.M0(2131751561, str4));
            i12.addView(d51Var3, rwe.q(-1, 48, 1.0f, 119, 0, 0, 5, 0));
            d51 d51Var4 = new d51(S5.getResourceProvider(), context, true);
            d51Var4.setRoundRadius(24);
            d51Var4.setText(xd6.M0(2131753109, null));
            i12.addView(d51Var4, rwe.q(-1, 48, 1.0f, 119, 5, 0, 0, 0));
            i5.addView(i12, rwe.t(-1, -2, 7, 12, 12, 12, 8));
            h.z0 = new wt7(d51Var4);
            boolean[] zArr = {false};
            nx0[] nx0VarArr = {null};
            TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = {null};
            h.u0(xrb.a7);
            String[] strArr = {str2};
            tob tobVar3 = tobVar;
            ut7 ut7Var = new ut7(iArr, d51Var4, d51Var3, tL_messages_requestUrlAuth, h, z, str, urlAuthResult2, strArr, z2, rv0Var, str6, resourceProvider);
            d51 d51Var5 = d51Var4;
            d51 d51Var6 = d51Var3;
            if (tL_urlAuthResultRequest2.user_id_hint != 0 && wec.h(i).e() != tL_urlAuthResultRequest2.user_id_hint) {
                int size = arrayList3.size();
                int i14 = 0;
                while (i14 < size) {
                    arrayList = arrayList3;
                    Object obj = arrayList.get(i14);
                    i14++;
                    Integer num = (Integer) obj;
                    d51Var = d51Var5;
                    d51Var2 = d51Var6;
                    if (wec.h(num.intValue()).e() == tL_urlAuthResultRequest2.user_id_hint) {
                        ut7Var.a(num);
                        break;
                    }
                    d51Var6 = d51Var2;
                    d51Var5 = d51Var;
                    arrayList3 = arrayList;
                }
            }
            d51Var = d51Var5;
            d51Var2 = d51Var6;
            arrayList = arrayList3;
            frameLayout2.setOnClickListener(new nh(h, frameLayout3, arrayList, iArr, ut7Var, (byte) 10));
            boolean[] zArr2 = new boolean[1];
            final d51 d51Var7 = d51Var2;
            final d51 d51Var8 = d51Var;
            d51Var7.setOnClickListener(new x63(d51Var8, tL_messages_requestUrlAuth, zArr2, h, d51Var7, rv0Var, i));
            final boolean[] zArr3 = new boolean[1];
            final te teVar = new te(tL_urlAuthResultRequest2, strArr, context, i, new vt7(d51Var8, d51Var7, tL_urlAuthResultRequest2, inputtonconnectoauthsessionArr, tL_messages_requestUrlAuth, strArr, tobVar3, zArr3, zArr, iArr, zArr2, h, str6, resourceProvider, z, str, rv0Var), S5, (byte) 7);
            final boolean z8 = z6;
            final boolean z9 = z3;
            d51Var8.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    String str7;
                    if (!d51.this.R && !d51Var7.R) {
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                        boolean z10 = tL_urlAuthResultRequest3.request_phone_number;
                        final te teVar2 = teVar;
                        if (z10) {
                            TLRPC.User f2 = wec.h(iArr[0]).f();
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S5.getResourceProvider(), context);
                            String M0 = xd6.M0(2131753105, null);
                            id idVar = alertDialog$Builder.a;
                            idVar.S = M0;
                            if (z8 && !z9) {
                                str7 = jfc.r(tL_urlAuthResultRequest3.bot);
                            } else {
                                str7 = str6;
                            }
                            ka8 f3 = ka8.f();
                            idVar.U = hl.T2(xd6.a0(null, null, 2131753102, str7, f3.e("+" + f2.phone).replaceAll(" ", " ")));
                            String M02 = xd6.M0(2131753103, null);
                            final boolean[] zArr4 = zArr3;
                            alertDialog$Builder.g(M02, new fd() {
                                @Override
                                public final void u(id idVar2, int i15) {
                                    byte b9 = r3;
                                    te teVar3 = teVar2;
                                    boolean[] zArr5 = zArr4;
                                    switch (b9) {
                                        case 0:
                                            zArr5[0] = false;
                                            teVar3.run();
                                            return;
                                        default:
                                            zArr5[0] = true;
                                            teVar3.run();
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.j(xd6.M0(2131753104, null), new fd() {
                                @Override
                                public final void u(id idVar2, int i15) {
                                    byte b9 = r3;
                                    te teVar3 = teVar2;
                                    boolean[] zArr5 = zArr4;
                                    switch (b9) {
                                        case 0:
                                            zArr5[0] = false;
                                            teVar3.run();
                                            return;
                                        default:
                                            zArr5[0] = true;
                                            teVar3.run();
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.c(-2);
                            alertDialog$Builder.o();
                            return;
                        }
                        teVar2.run();
                    }
                }
            });
            h.setOnDismissListener(new mu0(zArr, inputtonconnectoauthsessionArr, nx0VarArr, new nx0[1]));
            nx0 nx0Var = a;
            if (nx0Var != null) {
                nx0Var.dismiss();
                a = null;
            }
            x55 x55Var = new x55(tL_urlAuthResultRequest2, h, nx0VarArr, context, iArr, resourceProvider, zArr, inputtonconnectoauthsessionArr, teVar);
            if (tL_urlAuthResultRequest2.match_codes_first && !tL_urlAuthResultRequest2.match_codes.isEmpty() && TextUtils.isEmpty(strArr[0])) {
                a = c(context, i, tL_urlAuthResultRequest2.match_codes, str6, new st7(context, strArr, tL_messages_requestUrlAuth, i, x55Var, str6, resourceProvider), false, new d66(zArr2, rv0Var, tL_messages_requestUrlAuth, i, (byte) 14), S5.getResourceProvider());
            } else {
                x55Var.run();
            }
        }
    }

    public static nx0 c(Context context, int i, ArrayList arrayList, String str, ngc ngcVar, boolean z, Runnable runnable, trb trbVar) {
        int i2;
        int i3;
        ab1 ab1Var;
        int i4;
        nx0[] nx0VarArr = new nx0[1];
        nx0 h = jl9.h(1, null, context, false);
        LinearLayout i5 = jl9.i(context, 1);
        h.O = i5;
        TextView textView = new TextView(context);
        textView.setTypeface(hl.o());
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        vsb.X(textView, xrb.G6, trbVar);
        i5.addView(textView, rwe.t(-1, -2, 1, 0, 25, 0, 19));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, hl.M(19.0f), 0, hl.M(19.0f));
        i5.addView(linearLayout, rwe.t(-1, -2, 1, 0, 0, 0, 0));
        if (ConnectionsManager.getInstance(i).isTestBackend()) {
            i2 = 0;
            while (i2 < 4) {
                if (wec.h(i2).o() && !ConnectionsManager.getInstance(i2).isTestBackend()) {
                    break;
                }
                i2++;
            }
        }
        i2 = i;
        de0[] de0VarArr = new de0[arrayList.size()];
        boolean z2 = true;
        int i6 = 0;
        while (i6 < arrayList.size()) {
            String str2 = (String) arrayList.get(i6);
            FrameLayout frameLayout = new FrameLayout(context);
            int M = hl.M(70.0f);
            int i7 = xrb.G6;
            nx0 nx0Var = h;
            int i8 = i6;
            ShapeDrawable K = xrb.K(M, xrb.p1(0.05f, xrb.v0(i7, trbVar)));
            rsb K2 = vsb.K(0.05f, i7);
            frameLayout.setBackground(K);
            vsb.j(frameLayout, K, K2, null, trbVar);
            xv3 f = bw3.f(str2);
            if (f == null) {
                ab1Var = new ab1(new mob(str2, 30.0f, hl.o()), trbVar, (byte) 3);
                z2 = false;
            } else {
                ab1Var = f;
            }
            de0 de0Var = new de0(context);
            de0VarArr[i8] = de0Var;
            de0Var.getImageReceiver().d = i2;
            de0Var.k(null, null, null, null, ab1Var, null);
            lq7.i(de0Var);
            frameLayout.addView(de0Var, rwe.e(40, 40, 17));
            if (i8 == 0) {
                i4 = 0;
            } else {
                i4 = 24;
            }
            linearLayout.addView(frameLayout, rwe.t(70, 70, 16, i4, 0, 0, 0));
            c3f.a(frameLayout);
            frameLayout.setOnClickListener(new dy4(nx0VarArr, ngcVar, str2, (byte) 10));
            i6 = i8 + 1;
            h = nx0Var;
        }
        nx0 nx0Var2 = h;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
        qu6.d0(i2).m0(tL_inputStickerSetShortName, null, false, false, new c55(arrayList, de0VarArr, (byte) 12));
        if (z2) {
            i3 = 2131753100;
        } else {
            i3 = 2131753101;
        }
        textView.setText(xd6.M0(i3, null));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 12.0f);
        vsb.X(textView2, xrb.y6, trbVar);
        textView2.setText(hl.N2(xd6.a0(null, null, 2131753108, str), xrb.Fi, null, null, false));
        i5.addView(textView2, rwe.t(-1, -2, 1, 0, 23, 0, 11));
        d51 i9 = irb.i(24, trbVar, context, true);
        if (z) {
            i9.e();
            i9.setText(xd6.M0(2131752562, null));
        } else {
            int i10 = xrb.p7;
            i9.setColor(xrb.v0(i10, trbVar));
            if (i9.getBackground() != null) {
                Drawable background = i9.getBackground();
                rsb M2 = vsb.M(i10);
                i9.setBackground(background);
                vsb.j(i9, background, M2, null, trbVar);
            }
            i9.setText(xd6.M0(2131751561, null));
        }
        i5.addView(i9, rwe.t(-1, 48, 7, 12, 12, 12, 12));
        i9.setOnClickListener(new dy4(i9, nx0VarArr, runnable, (byte) 11));
        nx0Var2.show();
        nx0VarArr[0] = nx0Var2;
        return nx0Var2;
    }
}
