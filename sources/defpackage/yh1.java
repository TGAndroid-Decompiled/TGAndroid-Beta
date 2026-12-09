package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class yh1 extends p65 implements zu7 {
    public final long S;
    public FrameLayout T;
    public tw4 U;
    public q82 V;
    public zb W;

    public yh1(long j) {
        this.S = j;
        this.N = true;
        this.M = bm.M(60.0f);
    }

    public static int A0(yh1 yh1Var) {
        return yh1Var.currentAccount;
    }

    public static int B0(yh1 yh1Var) {
        return yh1Var.currentAccount;
    }

    public static void J0(android.content.Context r34, int r35, final org.telegram.tgnet.tl.TL_payments.starRefProgram r36, long r37, defpackage.iwb r39, boolean r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yh1.J0(android.content.Context, int, org.telegram.tgnet.tl.TL_payments$starRefProgram, long, iwb, boolean):void");
    }

    public static vy0 K0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, iwb iwbVar) {
        int i2;
        int i3;
        int i4;
        float f;
        float f2;
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        vy0 vy0Var;
        int i5;
        char c;
        String G;
        int i6;
        char c2;
        String G2;
        int i7;
        LinearLayout linearLayout2;
        String str;
        String G3;
        TL_payments.connectedBotStarRef connectedbotstarref2;
        String str2;
        int i8;
        int i9;
        if (connectedbotstarref == null || context == null) {
            return null;
        }
        vy0 h = op9.h(1, iwbVar, context, false);
        TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout j2 = op9.j(context, 1);
        j2.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        int M = bm.M(40.0f);
        if (connectedbotstarref.revoked) {
            i2 = nwb.lk;
        } else {
            i2 = nwb.Di;
        }
        Drawable K = nwb.K(M, nwb.w0(i2, iwbVar));
        if (connectedbotstarref.revoked) {
            i3 = nwb.lk;
        } else {
            i3 = nwb.Di;
        }
        hxb M2 = lxb.M(i3);
        view.setBackground(K);
        lxb.j(view, K, M2, null, iwbVar);
        frameLayout.addView(view, k1f.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        if (connectedbotstarref.revoked) {
            i4 = 2131232216;
        } else {
            i4 = 2131232210;
        }
        imageView.setImageResource(i4);
        if (connectedbotstarref.revoked) {
            f = 2.0f;
        } else {
            f = 1.8f;
        }
        imageView.setScaleX(f);
        if (connectedbotstarref.revoked) {
            f2 = 2.0f;
        } else {
            f2 = 1.8f;
        }
        imageView.setScaleY(f2);
        frameLayout.addView(imageView, k1f.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M3 = bm.M(50.0f);
            int i10 = nwb.h5;
            Drawable b0 = nwb.b0(M3, nwb.w0(i10, iwbVar));
            hxb M4 = lxb.M(i10);
            frameLayout2.setBackground(b0);
            lxb.j(frameLayout2, b0, M4, null, iwbVar);
            frameLayout.addView(frameLayout2, k1f.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(bm.o());
            textView.setTextSize(1, 12.0f);
            int M5 = bm.M(9.5f);
            if (connectedbotstarref.revoked) {
                i8 = nwb.lk;
            } else {
                i8 = nwb.jk;
            }
            Drawable b02 = nwb.b0(M5, nwb.w0(i8, iwbVar));
            if (connectedbotstarref.revoked) {
                i9 = nwb.lk;
            } else {
                i9 = nwb.jk;
            }
            hxb M6 = lxb.M(i9);
            textView.setBackground(b02);
            lxb.j(textView, b02, M6, null, iwbVar);
            textView.setTextColor(-1);
            textView.setPadding(bm.M(6.66f), 0, bm.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            wo2 wo2Var = new wo2(2131231979, 0);
            wo2Var.I = 0.937f;
            wo2Var.J = 0.937f;
            wo2Var.r = -bm.M(1.33f);
            wo2Var.s = bm.M(1.0f);
            wo2Var.H = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, k1f.d(-1, 19.0f, 119, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, k1f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i11 = nwb.G6;
        lxb.X(textView2, i11, iwbVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(kh6.M0(2131752450, null));
        textView2.setTypeface(bm.o());
        j2.addView(textView2, k1f.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M7 = bm.M(28.0f);
        int i12 = nwb.a7;
        ShapeDrawable b03 = nwb.b0(M7, nwb.w0(i12, iwbVar));
        hxb M8 = lxb.M(i12);
        linearLayout3.setBackground(b03);
        lxb.j(linearLayout3, b03, M8, null, iwbVar);
        lf0 lf0Var = new lf0(context);
        lf0Var.setRoundRadius(bm.M(14.0f));
        zc0 zc0Var = new zc0((iwb) null);
        linearLayout3.addView(lf0Var, k1f.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        lxb.X(textView3, i11, iwbVar);
        textView3.setText(gi3.k(i, connectedbotstarref.bot_id));
        zc0Var.q(X1);
        lf0Var.g(X1, zc0Var);
        linearLayout3.addView(textView3, k1f.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i13 = nwb.r5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        lxb.s(imageView2, i13, iwbVar, mode);
        imageView2.setImageResource(2131232723);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, k1f.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, k1f.t(-2, 28, 1, 4, 0, 4, 0));
        w7f.a(linearLayout3);
        TextView textView4 = new TextView(context);
        lxb.X(textView4, i11, iwbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(bm.V2(kh6.M0(2131752452, null)));
            vy0Var = h;
            i5 = i13;
            linearLayout = linearLayout3;
        } else {
            int i14 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i15 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (i14 < 0) {
                String J0 = fc.J0(i15);
                String r = bkc.r(X1);
                int i16 = connectedbotstarref.duration_months;
                vy0Var = h;
                i5 = i13;
                if (i16 <= 0) {
                    G2 = kh6.M0(2131752469, null);
                    c2 = 0;
                } else if (i16 >= 12 && i16 % 12 == 0) {
                    c2 = 0;
                    G2 = kh6.G(i16 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = kh6.G(i16, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = J0;
                objArr[1] = r;
                objArr[2] = G2;
                op9.r(null, null, 2131752453, objArr, textView4);
            } else {
                vy0Var = h;
                i5 = i13;
                String J02 = fc.J0(i15);
                String r2 = bkc.r(X1);
                int i17 = connectedbotstarref.duration_months;
                if (i17 <= 0) {
                    G = kh6.M0(2131752469, null);
                    i6 = 3;
                    c = 0;
                } else {
                    if (i17 >= 12 && i17 % 12 == 0) {
                        c = 0;
                        G = kh6.G(i17 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    } else {
                        c = 0;
                        G = kh6.G(i17, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    }
                    i6 = 3;
                }
                Object[] objArr2 = new Object[i6];
                objArr2[c] = J02;
                objArr2[1] = r2;
                objArr2[2] = G;
                op9.r(null, null, 2131752451, objArr2, textView4);
            }
        }
        j2.addView(textView4, k1f.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (!connectedbotstarref.revoked) {
            TextView textView5 = new TextView(context);
            lxb.X(textView5, i11, iwbVar);
            textView5.setTextSize(1, 14.0f);
            op9.q(textView5, 17, null, 2131752454);
            j2.addView(textView5, k1f.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            ShapeDrawable b04 = nwb.b0(bm.M(28.0f), nwb.w0(i12, iwbVar));
            hxb M9 = lxb.M(i12);
            linearLayout4.setBackground(b04);
            lxb.j(linearLayout4, b04, M9, null, iwbVar);
            lf0 lf0Var2 = new lf0(context);
            lf0Var2.setRoundRadius(bm.M(14.0f));
            zc0 zc0Var2 = new zc0((iwb) null);
            linearLayout4.addView(lf0Var2, k1f.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            lxb.X(textView6, i11, iwbVar);
            if (j >= 0) {
                TLRPC.User X12 = xi7.s1(i).X1(Long.valueOf(j));
                zc0Var2.q(X12);
                lf0Var2.g(X12, zc0Var2);
                textView6.setText(bkc.r(X12));
                i7 = i12;
            } else {
                i7 = i12;
                TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-j));
                zc0Var2.p(M0);
                lf0Var2.g(M0, zc0Var2);
                if (M0 == null) {
                    str2 = "";
                } else {
                    str2 = M0.title;
                }
                textView6.setText(str2);
            }
            linearLayout4.addView(textView6, k1f.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            lxb.s(imageView3, i5, iwbVar, mode);
            imageView3.setImageResource(2131230876);
            linearLayout4.addView(imageView3, k1f.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, k1f.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        } else {
            i7 = i12;
            linearLayout2 = null;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        lxb.X(textView7, i11, iwbVar);
        int M10 = bm.M(8.0f);
        int i18 = i7;
        int w0 = nwb.w0(i18, iwbVar);
        int w02 = nwb.w0(i18, iwbVar);
        int i19 = nwb.i6;
        int v = nwb.v(w02, nwb.w0(i19, iwbVar));
        pg0 i0 = nwb.i0(M10, M10, M10, M10, w0, v, v);
        hxb M11 = lxb.M(i18);
        hxb p = lxb.p(i18, i19);
        textView7.setBackground(i0);
        lxb.j(textView7, i0, M11, p, iwbVar);
        textView7.setPadding(bm.M(16.0f), bm.M(14.66f), bm.M(16.0f), bm.M(14.66f));
        String str3 = connectedbotstarref.url;
        if (str3 != null && str3.startsWith("https://")) {
            str = connectedbotstarref.url.substring(8);
        } else {
            str = connectedbotstarref.url;
        }
        textView7.setText(str);
        j2.addView(textView7, k1f.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        l61 l61Var = new l61(iwbVar, context, true);
        if (!connectedbotstarref.revoked) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new wo2(2131232114, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) kh6.M0(2131752460, null));
            l61Var.i(spannableStringBuilder2, false, true);
        } else {
            l61Var.i(kh6.M0(2131752455, null), false, true);
        }
        j2.addView(l61Var, k1f.o(-1, 48));
        ic6 ic6Var = new ic6(context, iwbVar);
        long j3 = connectedbotstarref.participants;
        if (j3 <= 0) {
            G3 = kh6.a0(null, null, 2131752458, bkc.r(X1));
        } else {
            G3 = kh6.G((int) j3, "ChannelAffiliateProgramLinkOpened", bkc.r(X1));
        }
        ic6Var.setText(G3);
        ic6Var.setGravity(17);
        ic6Var.setTextSize(1, 12.0f);
        lxb.X(ic6Var, nwb.B6, iwbVar);
        lxb.G(ic6Var, nwb.Xc, iwbVar);
        j2.addView(ic6Var, k1f.t(-1, -2, 49, 14, 12, 14, 2));
        vy0 vy0Var2 = vy0Var;
        vy0Var2.N = j2;
        nf7 nf7Var = new nf7(connectedbotstarref, vy0Var2, iwbVar, X1, (byte) 24);
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new u81(nf7Var, (byte) 7));
        }
        qh1 qh1Var = new qh1(connectedbotstarref, i, vy0Var2, context, j, iwbVar, nf7Var);
        vy0 vy0Var3 = vy0Var2;
        l61Var.setOnClickListener(qh1Var);
        vy0Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            tu0.g(i).n();
            tu0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            qh1 qh1Var2 = new qh1(i, vy0Var3, iwbVar, linearLayout5, j, context, connectedbotstarref);
            vy0Var3 = vy0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(qh1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new cd1(vy0Var3, connectedbotstarref2, (byte) 1));
        vy0Var3.I(nwb.h5);
        e S = LaunchActivity.S();
        if (!bm.R1() && S != null && !bm.v1(S)) {
            vy0Var3.U(S);
        }
        vy0Var3.show();
        return vy0Var3;
    }

    public final void D0(java.util.ArrayList r18, defpackage.bic r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yh1.D0(java.util.ArrayList, bic):void");
    }

    public final void E0(Context context, int i) {
        zb zbVar = this.W;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof TL_payments.starRefProgram) {
                J0(context, this.currentAccount, (TL_payments.starRefProgram) obj, this.S, this.resourceProvider, false);
            } else if (obj instanceof TL_payments.connectedBotStarRef) {
                K0(context, this.currentAccount, (TL_payments.connectedBotStarRef) obj, this.S, this.resourceProvider);
            }
        }
    }

    public final void F0(TLObject tLObject, de deVar) {
        if (tLObject instanceof TL_payments.connectedStarRefBots) {
            TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
            tu0 g = tu0.g(this.currentAccount);
            long j = this.S;
            qu0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            xi7.s1(i).k4(connectedstarrefbots.users, false);
            for (int i2 = 0; i2 < connectedstarrefbots.connected_bots.size(); i2++) {
                TL_payments.connectedBotStarRef connectedbotstarref = connectedstarrefbots.connected_bots.get(i2);
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        break;
                    } else if (((TL_payments.connectedBotStarRef) arrayList.get(i3)).bot_id == connectedbotstarref.bot_id) {
                        if (connectedbotstarref.revoked) {
                            arrayList.remove(i3);
                            d.c = Math.max(d.c - 1, 0);
                        } else {
                            arrayList.set(i3, connectedbotstarref);
                        }
                    } else {
                        i3++;
                    }
                }
            }
            dv7.f(i).k(dv7.P3, Long.valueOf(d.b));
            d.a();
            ru0 e = tu0.g(this.currentAccount).e(j);
            e.c = 0;
            e.d = false;
            e.i = false;
            e.f = 0L;
            e.j = null;
            e.h = false;
            e.a();
            this.W.O(true);
        }
        deVar.dismiss();
    }

    public final void G0(TL_payments.connectedBotStarRef connectedbotstarref) {
        de deVar = new de(3, null, getParentActivity());
        deVar.r(200L);
        TL_payments.editConnectedStarRefBot editconnectedstarrefbot = new TL_payments.editConnectedStarRefBot();
        editconnectedstarrefbot.link = connectedbotstarref.url;
        editconnectedstarrefbot.peer = xi7.s1(this.currentAccount).j1(this.S);
        editconnectedstarrefbot.revoked = true;
        getConnectionsManager().sendRequest(editconnectedstarrefbot, new km(this, deVar, (byte) 10));
    }

    public final void H0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = kh6.M0(2131748742, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.V2(kh6.a0(null, null, 2131748741, bkc.r(user)));
        alertDialog$Builder.j(kh6.M0(2131748740, null), new q11(this, connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean I0(Context context, View view, int i) {
        zb zbVar = this.W;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User X1 = xi7.s1(this.currentAccount).X1(Long.valueOf(connectedbotstarref.bot_id));
                wz5 K = wz5.K(this, view);
                K.l(2131232082, kh6.M0(2131746374, null), new i41(this, X1, (byte) 21), X1.bot_has_main_app);
                K.l(2131232082, kh6.M0(2131752886, null), new i41(this, connectedbotstarref, (byte) 22), !X1.bot_has_main_app);
                K.b(2131232214, kh6.M0(2131751720, null), new cw0(this, connectedbotstarref, X1, (byte) 17), false);
                K.m(2131232205, new nf7(this, context, X1, connectedbotstarref, (byte) 23), kh6.M0(2131748740, null), !connectedbotstarref.revoked, true);
                K.Y(5);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.H = false;
        this.F = bm.M(238.0f);
        q82 q82Var = new q82(context, (byte) 4);
        this.V = q82Var;
        lxb.h(nwb.i5, null, q82Var);
        super.createView(context);
        this.T = new FrameLayout(context);
        tw4 tw4Var = new tw4(context, 1, 3);
        this.U = tw4Var;
        tw4Var.setImportantForAccessibility(4);
        jw4 jw4Var = this.U.b;
        jw4Var.z = nwb.Uk;
        jw4Var.A = nwb.Vk;
        jw4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, k1f.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        j0(kh6.M0(2131752440, null), bm.V2(kh6.M0(2131752441, null)), this.T, null);
        this.c.setOnItemClickListener(new l0(this, context, (byte) 4));
        this.c.setOnItemLongClickListener(new q11(this, context, (byte) 8));
        je3 je3Var = new je3();
        je3Var.m = false;
        je3Var.C = false;
        je3Var.o(t63.h);
        je3Var.n(350L);
        this.c.setItemAnimator(je3Var);
        this.c.setOnScrollListener(new y(this, (byte) 14));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zb zbVar;
        int i3 = dv7.P3;
        long j = this.S;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                zb zbVar2 = this.W;
                if (zbVar2 != null) {
                    zbVar2.O(true);
                }
                tu0.g(this.currentAccount).d(j).a();
            }
        } else if (i == dv7.O3 && ((Long) objArr[0]).longValue() == j && (zbVar = this.W) != null) {
            zbVar.O(true);
        }
    }

    @Override
    public final mf9 k0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.W = zbVar;
        return zbVar;
    }

    @Override
    public final o3b m0() {
        yb ybVar = new yb(getParentActivity(), (byte) 1);
        ybVar.c();
        return ybVar;
    }

    @Override
    public final boolean onFragmentCreate() {
        dv7.f(this.currentAccount).b(this, dv7.P3);
        dv7.f(this.currentAccount).b(this, dv7.O3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        dv7.f(this.currentAccount).n(this, dv7.P3);
        dv7.f(this.currentAccount).n(this, dv7.O3);
    }

    @Override
    public final void onPause() {
        super.onPause();
        tw4 tw4Var = this.U;
        if (tw4Var != null) {
            tw4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        tw4 tw4Var = this.U;
        if (tw4Var != null) {
            tw4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }
}
