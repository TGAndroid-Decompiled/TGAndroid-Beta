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
public final class zh1 extends h75 implements nv7 {
    public final long S;
    public FrameLayout T;
    public gx4 U;
    public n82 V;
    public zb W;

    public zh1(long j) {
        this.S = j;
        this.N = true;
        this.M = bm.M(60.0f);
    }

    public static int B0(zh1 zh1Var) {
        return zh1Var.currentAccount;
    }

    public static int C0(zh1 zh1Var) {
        return zh1Var.currentAccount;
    }

    public static void K0(android.content.Context r34, int r35, final org.telegram.tgnet.tl.TL_payments.starRefProgram r36, long r37, defpackage.yxb r39, boolean r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zh1.K0(android.content.Context, int, org.telegram.tgnet.tl.TL_payments$starRefProgram, long, yxb, boolean):void");
    }

    public static vy0 L0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, yxb yxbVar) {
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
        vy0 g = ps9.g(1, yxbVar, context, false);
        TLRPC.User X1 = lj7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout i10 = ps9.i(context, 1);
        i10.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
        i10.setClipChildren(false);
        i10.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        int M = bm.M(40.0f);
        if (connectedbotstarref.revoked) {
            i2 = cyb.fk;
        } else {
            i2 = cyb.xi;
        }
        Drawable H = cyb.H(M, cyb.u0(i2, yxbVar));
        if (connectedbotstarref.revoked) {
            i3 = cyb.fk;
        } else {
            i3 = cyb.xi;
        }
        azb M2 = ezb.M(i3);
        view.setBackground(H);
        ezb.j(view, H, M2, null, yxbVar);
        frameLayout.addView(view, h3f.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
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
        frameLayout.addView(imageView, h3f.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M3 = bm.M(50.0f);
            int i11 = cyb.b5;
            Drawable Y = cyb.Y(M3, cyb.u0(i11, yxbVar));
            azb M4 = ezb.M(i11);
            frameLayout2.setBackground(Y);
            ezb.j(frameLayout2, Y, M4, null, yxbVar);
            frameLayout.addView(frameLayout2, h3f.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(bm.o());
            textView.setTextSize(1, 12.0f);
            int M5 = bm.M(9.5f);
            if (connectedbotstarref.revoked) {
                i8 = cyb.fk;
            } else {
                i8 = cyb.dk;
            }
            Drawable Y2 = cyb.Y(M5, cyb.u0(i8, yxbVar));
            if (connectedbotstarref.revoked) {
                i9 = cyb.fk;
            } else {
                i9 = cyb.dk;
            }
            azb M6 = ezb.M(i9);
            textView.setBackground(Y2);
            ezb.j(textView, Y2, M6, null, yxbVar);
            textView.setTextColor(-1);
            textView.setPadding(bm.M(6.66f), 0, bm.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            ip2 ip2Var = new ip2(2131231979, 0);
            ip2Var.I = 0.937f;
            ip2Var.J = 0.937f;
            ip2Var.r = -bm.M(1.33f);
            ip2Var.s = bm.M(1.0f);
            ip2Var.H = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, h3f.d(-1, 19.0f, 119, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        i10.addView(frameLayout, h3f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i12 = cyb.A6;
        ezb.X(textView2, i12, yxbVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(hi6.M0(2131752451, null));
        textView2.setTypeface(bm.o());
        i10.addView(textView2, h3f.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M7 = bm.M(28.0f);
        int i13 = cyb.U6;
        ShapeDrawable Y3 = cyb.Y(M7, cyb.u0(i13, yxbVar));
        azb M8 = ezb.M(i13);
        linearLayout3.setBackground(Y3);
        ezb.j(linearLayout3, Y3, M8, null, yxbVar);
        mf0 mf0Var = new mf0(context);
        mf0Var.setRoundRadius(bm.M(14.0f));
        ad0 ad0Var = new ad0((yxb) null);
        linearLayout3.addView(mf0Var, h3f.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        ezb.X(textView3, i12, yxbVar);
        textView3.setText(si3.k(i, connectedbotstarref.bot_id));
        ad0Var.q(X1);
        mf0Var.g(X1, ad0Var);
        linearLayout3.addView(textView3, h3f.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i14 = cyb.l5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ezb.s(imageView2, i14, yxbVar, mode);
        imageView2.setImageResource(2131232723);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, h3f.t(-2, -2, 16, 5, 0, 8, 0));
        i10.addView(linearLayout3, h3f.t(-2, 28, 1, 4, 0, 4, 0));
        r9f.a(linearLayout3);
        TextView textView4 = new TextView(context);
        ezb.X(textView4, i12, yxbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(bm.V2(hi6.M0(2131752453, null)));
            vy0Var = g;
            i5 = i14;
            linearLayout = linearLayout3;
        } else {
            int i15 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i16 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (i15 < 0) {
                String K0 = fc.K0(i16);
                String r = rlc.r(X1);
                int i17 = connectedbotstarref.duration_months;
                vy0Var = g;
                i5 = i14;
                if (i17 <= 0) {
                    G2 = hi6.M0(2131752470, null);
                    c2 = 0;
                } else if (i17 >= 12 && i17 % 12 == 0) {
                    c2 = 0;
                    G2 = hi6.G(i17 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = hi6.G(i17, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = K0;
                objArr[1] = r;
                objArr[2] = G2;
                ps9.q(null, null, 2131752454, objArr, textView4);
            } else {
                vy0Var = g;
                i5 = i14;
                String K02 = fc.K0(i16);
                String r2 = rlc.r(X1);
                int i18 = connectedbotstarref.duration_months;
                if (i18 <= 0) {
                    G = hi6.M0(2131752470, null);
                    i6 = 3;
                    c = 0;
                } else {
                    if (i18 >= 12 && i18 % 12 == 0) {
                        c = 0;
                        G = hi6.G(i18 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    } else {
                        c = 0;
                        G = hi6.G(i18, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    }
                    i6 = 3;
                }
                Object[] objArr2 = new Object[i6];
                objArr2[c] = K02;
                objArr2[1] = r2;
                objArr2[2] = G;
                ps9.q(null, null, 2131752452, objArr2, textView4);
            }
        }
        i10.addView(textView4, h3f.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (!connectedbotstarref.revoked) {
            TextView textView5 = new TextView(context);
            ezb.X(textView5, i12, yxbVar);
            textView5.setTextSize(1, 14.0f);
            ps9.p(textView5, 17, null, 2131752455);
            i10.addView(textView5, h3f.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            ShapeDrawable Y4 = cyb.Y(bm.M(28.0f), cyb.u0(i13, yxbVar));
            azb M9 = ezb.M(i13);
            linearLayout4.setBackground(Y4);
            ezb.j(linearLayout4, Y4, M9, null, yxbVar);
            mf0 mf0Var2 = new mf0(context);
            mf0Var2.setRoundRadius(bm.M(14.0f));
            ad0 ad0Var2 = new ad0((yxb) null);
            linearLayout4.addView(mf0Var2, h3f.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            ezb.X(textView6, i12, yxbVar);
            if (j >= 0) {
                TLRPC.User X12 = lj7.s1(i).X1(Long.valueOf(j));
                ad0Var2.q(X12);
                mf0Var2.g(X12, ad0Var2);
                textView6.setText(rlc.r(X12));
                i7 = i13;
            } else {
                i7 = i13;
                TLRPC.Chat M0 = lj7.s1(i).M0(Long.valueOf(-j));
                ad0Var2.p(M0);
                mf0Var2.g(M0, ad0Var2);
                if (M0 == null) {
                    str2 = "";
                } else {
                    str2 = M0.title;
                }
                textView6.setText(str2);
            }
            linearLayout4.addView(textView6, h3f.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            ezb.s(imageView3, i5, yxbVar, mode);
            imageView3.setImageResource(2131230876);
            linearLayout4.addView(imageView3, h3f.t(-2, -2, 16, 2, 0, 5, 0));
            i10.addView(linearLayout4, h3f.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        } else {
            i7 = i13;
            linearLayout2 = null;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        ezb.X(textView7, i12, yxbVar);
        int M10 = bm.M(8.0f);
        int i19 = i7;
        int u0 = cyb.u0(i19, yxbVar);
        int u02 = cyb.u0(i19, yxbVar);
        int i20 = cyb.c6;
        int s = cyb.s(u02, cyb.u0(i20, yxbVar));
        wv9 g0 = cyb.g0(M10, M10, M10, M10, u0, s, s);
        azb M11 = ezb.M(i19);
        azb p = ezb.p(i19, i20);
        textView7.setBackground(g0);
        ezb.j(textView7, g0, M11, p, yxbVar);
        textView7.setPadding(bm.M(16.0f), bm.M(14.66f), bm.M(16.0f), bm.M(14.66f));
        String str3 = connectedbotstarref.url;
        if (str3 != null && str3.startsWith("https://")) {
            str = connectedbotstarref.url.substring(8);
        } else {
            str = connectedbotstarref.url;
        }
        textView7.setText(str);
        i10.addView(textView7, h3f.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        o61 o61Var = new o61(yxbVar, context, true);
        if (!connectedbotstarref.revoked) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new ip2(2131232114, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) hi6.M0(2131752461, null));
            o61Var.i(spannableStringBuilder2, false, true);
        } else {
            o61Var.i(hi6.M0(2131752456, null), false, true);
        }
        i10.addView(o61Var, h3f.o(-1, 48));
        fd6 fd6Var = new fd6(context, yxbVar);
        long j2 = connectedbotstarref.participants;
        if (j2 <= 0) {
            G3 = hi6.a0(null, null, 2131752459, rlc.r(X1));
        } else {
            G3 = hi6.G((int) j2, "ChannelAffiliateProgramLinkOpened", rlc.r(X1));
        }
        fd6Var.setText(G3);
        fd6Var.setGravity(17);
        fd6Var.setTextSize(1, 12.0f);
        ezb.X(fd6Var, cyb.v6, yxbVar);
        ezb.G(fd6Var, cyb.Rc, yxbVar);
        i10.addView(fd6Var, h3f.t(-1, -2, 49, 14, 12, 14, 2));
        vy0 vy0Var2 = vy0Var;
        vy0Var2.N = i10;
        bg7 bg7Var = new bg7(connectedbotstarref, vy0Var2, yxbVar, X1, (byte) 24);
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new x81(bg7Var, (byte) 7));
        }
        rh1 rh1Var = new rh1(connectedbotstarref, i, vy0Var2, context, j, yxbVar, bg7Var);
        vy0 vy0Var3 = vy0Var2;
        o61Var.setOnClickListener(rh1Var);
        vy0Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            tu0.g(i).n();
            tu0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            rh1 rh1Var2 = new rh1(i, vy0Var3, yxbVar, linearLayout5, j, context, connectedbotstarref);
            vy0Var3 = vy0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(rh1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new fd1(vy0Var3, connectedbotstarref2, (byte) 1));
        vy0Var3.I(cyb.b5);
        e S = LaunchActivity.S();
        if (!bm.R1() && S != null && !bm.v1(S)) {
            vy0Var3.U(S);
        }
        vy0Var3.show();
        return vy0Var3;
    }

    public final void E0(java.util.ArrayList r18, defpackage.rjc r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zh1.E0(java.util.ArrayList, rjc):void");
    }

    public final void F0(Context context, int i) {
        zb zbVar = this.W;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof TL_payments.starRefProgram) {
                K0(context, this.currentAccount, (TL_payments.starRefProgram) obj, this.S, this.resourceProvider, false);
            } else if (obj instanceof TL_payments.connectedBotStarRef) {
                L0(context, this.currentAccount, (TL_payments.connectedBotStarRef) obj, this.S, this.resourceProvider);
            }
        }
    }

    public final void G0(TLObject tLObject, de deVar) {
        if (tLObject instanceof TL_payments.connectedStarRefBots) {
            TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
            tu0 g = tu0.g(this.currentAccount);
            long j = this.S;
            qu0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            lj7.s1(i).k4(connectedstarrefbots.users, false);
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
            rv7.f(i).k(rv7.P3, Long.valueOf(d.b));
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

    public final void H0(TL_payments.connectedBotStarRef connectedbotstarref) {
        de deVar = new de(3, null, getParentActivity());
        deVar.r(200L);
        TL_payments.editConnectedStarRefBot editconnectedstarrefbot = new TL_payments.editConnectedStarRefBot();
        editconnectedstarrefbot.link = connectedbotstarref.url;
        editconnectedstarrefbot.peer = lj7.s1(this.currentAccount).j1(this.S);
        editconnectedstarrefbot.revoked = true;
        getConnectionsManager().sendRequest(editconnectedstarrefbot, new km(this, deVar, (byte) 10));
    }

    public final void I0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = hi6.M0(2131748725, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.V2(hi6.a0(null, null, 2131748724, rlc.r(user)));
        alertDialog$Builder.j(hi6.M0(2131748723, null), new q11(this, connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean J0(Context context, View view, int i) {
        zb zbVar = this.W;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User X1 = lj7.s1(this.currentAccount).X1(Long.valueOf(connectedbotstarref.bot_id));
                s06 K = s06.K(this, view);
                K.l(2131232082, hi6.M0(2131746350, null), new i41(this, X1, (byte) 21), X1.bot_has_main_app);
                K.l(2131232082, hi6.M0(2131752887, null), new i41(this, connectedbotstarref, (byte) 22), !X1.bot_has_main_app);
                K.b(2131232214, hi6.M0(2131751721, null), new xw0(this, connectedbotstarref, X1, (byte) 16), false);
                K.m(2131232205, new bg7(this, context, X1, connectedbotstarref, (byte) 23), hi6.M0(2131748723, null), !connectedbotstarref.revoked, true);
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
        n82 n82Var = new n82(context, (byte) 4);
        this.V = n82Var;
        ezb.h(cyb.c5, null, n82Var);
        super.createView(context);
        this.T = new FrameLayout(context);
        gx4 gx4Var = new gx4(context, 1, 3);
        this.U = gx4Var;
        gx4Var.setImportantForAccessibility(4);
        ww4 ww4Var = this.U.b;
        ww4Var.z = cyb.Ok;
        ww4Var.A = cyb.Pk;
        ww4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, h3f.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        k0(hi6.M0(2131752441, null), bm.V2(hi6.M0(2131752442, null)), this.T, null);
        this.c.setOnItemClickListener(new l0(this, context, (byte) 4));
        this.c.setOnItemLongClickListener(new q11(this, context, (byte) 8));
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.c.setItemAnimator(ve3Var);
        this.c.setOnScrollListener(new y(this, (byte) 14));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zb zbVar;
        int i3 = rv7.P3;
        long j = this.S;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                zb zbVar2 = this.W;
                if (zbVar2 != null) {
                    zbVar2.O(true);
                }
                tu0.g(this.currentAccount).d(j).a();
            }
        } else if (i == rv7.O3 && ((Long) objArr[0]).longValue() == j && (zbVar = this.W) != null) {
            zbVar.O(true);
        }
    }

    @Override
    public final ig9 l0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.W = zbVar;
        return zbVar;
    }

    @Override
    public final z4b n0() {
        yb ybVar = new yb(getParentActivity(), (byte) 1);
        ybVar.c();
        return ybVar;
    }

    @Override
    public final boolean onFragmentCreate() {
        rv7.f(this.currentAccount).b(this, rv7.P3);
        rv7.f(this.currentAccount).b(this, rv7.O3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rv7.f(this.currentAccount).n(this, rv7.P3);
        rv7.f(this.currentAccount).n(this, rv7.O3);
    }

    @Override
    public final void onPause() {
        super.onPause();
        gx4 gx4Var = this.U;
        if (gx4Var != null) {
            gx4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        gx4 gx4Var = this.U;
        if (gx4Var != null) {
            gx4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }
}
