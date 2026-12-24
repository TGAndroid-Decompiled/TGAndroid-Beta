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
import org.telegram.tlgen.TLMethod_payments_editConnectedStarRefBot;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class wh1 extends s75 implements tw7 {
    public final long S;
    public FrameLayout T;
    public ox4 U;
    public i82 V;
    public zb W;

    public wh1(long j) {
        this.S = j;
        this.N = true;
        this.M = bm.M(60.0f);
    }

    public static int B0(wh1 wh1Var) {
        return wh1Var.currentAccount;
    }

    public static int C0(wh1 wh1Var) {
        return wh1Var.currentAccount;
    }

    public static k0c D0(wh1 wh1Var) {
        return wh1Var.resourceProvider;
    }

    public static void K0(android.content.Context r34, int r35, final org.telegram.tgnet.tl.TL_payments.starRefProgram r36, long r37, defpackage.k0c r39, boolean r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh1.K0(android.content.Context, int, org.telegram.tgnet.tl.TL_payments$starRefProgram, long, k0c, boolean):void");
    }

    public static ry0 L0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, k0c k0cVar) {
        int i2;
        int i3;
        int i4;
        float f;
        float f2;
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        ry0 ry0Var;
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
        ry0 g = nu9.g(1, k0cVar, context, false);
        TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout i10 = nu9.i(context, 1);
        i10.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
        i10.setClipChildren(false);
        i10.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        int M = bm.M(40.0f);
        if (connectedbotstarref.revoked) {
            i2 = p0c.fk;
        } else {
            i2 = p0c.xi;
        }
        Drawable I = p0c.I(M, p0c.u0(i2, k0cVar));
        if (connectedbotstarref.revoked) {
            i3 = p0c.fk;
        } else {
            i3 = p0c.xi;
        }
        n1c M2 = r1c.M(i3);
        view.setBackground(I);
        r1c.j(view, I, M2, null, k0cVar);
        frameLayout.addView(view, o6f.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        if (connectedbotstarref.revoked) {
            i4 = 2131232220;
        } else {
            i4 = 2131232214;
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
        frameLayout.addView(imageView, o6f.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M3 = bm.M(50.0f);
            int i11 = p0c.b5;
            Drawable Z = p0c.Z(M3, p0c.u0(i11, k0cVar));
            n1c M4 = r1c.M(i11);
            frameLayout2.setBackground(Z);
            r1c.j(frameLayout2, Z, M4, null, k0cVar);
            frameLayout.addView(frameLayout2, o6f.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(bm.o());
            textView.setTextSize(1, 12.0f);
            int M5 = bm.M(9.5f);
            if (connectedbotstarref.revoked) {
                i8 = p0c.fk;
            } else {
                i8 = p0c.dk;
            }
            Drawable Z2 = p0c.Z(M5, p0c.u0(i8, k0cVar));
            if (connectedbotstarref.revoked) {
                i9 = p0c.fk;
            } else {
                i9 = p0c.dk;
            }
            n1c M6 = r1c.M(i9);
            textView.setBackground(Z2);
            r1c.j(textView, Z2, M6, null, k0cVar);
            textView.setTextColor(-1);
            textView.setPadding(bm.M(6.66f), 0, bm.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            gp2 gp2Var = new gp2(2131231983, 0);
            gp2Var.I = 0.937f;
            gp2Var.J = 0.937f;
            gp2Var.r = -bm.M(1.33f);
            gp2Var.s = bm.M(1.0f);
            gp2Var.H = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(gp2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, o6f.d(-1, 19.0f, 119, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        i10.addView(frameLayout, o6f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i12 = p0c.A6;
        r1c.X(textView2, i12, k0cVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(wi6.M0(2131752451, null));
        textView2.setTypeface(bm.o());
        i10.addView(textView2, o6f.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M7 = bm.M(28.0f);
        int i13 = p0c.U6;
        ShapeDrawable Z3 = p0c.Z(M7, p0c.u0(i13, k0cVar));
        n1c M8 = r1c.M(i13);
        linearLayout3.setBackground(Z3);
        r1c.j(linearLayout3, Z3, M8, null, k0cVar);
        mf0 mf0Var = new mf0(context);
        mf0Var.setRoundRadius(bm.M(14.0f));
        ad0 ad0Var = new ad0((k0c) null);
        linearLayout3.addView(mf0Var, o6f.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        r1c.X(textView3, i12, k0cVar);
        textView3.setText(qi3.k(i, connectedbotstarref.bot_id));
        ad0Var.q(Z1);
        mf0Var.g(Z1, ad0Var);
        linearLayout3.addView(textView3, o6f.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i14 = p0c.l5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        r1c.s(imageView2, i14, k0cVar, mode);
        imageView2.setImageResource(2131232727);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, o6f.t(-2, -2, 16, 5, 0, 8, 0));
        i10.addView(linearLayout3, o6f.t(-2, 28, 1, 4, 0, 4, 0));
        cdf.a(linearLayout3);
        TextView textView4 = new TextView(context);
        r1c.X(textView4, i12, k0cVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(bm.W2(wi6.M0(2131752453, null)));
            ry0Var = g;
            i5 = i14;
            linearLayout = linearLayout3;
        } else {
            int i15 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i16 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (i15 < 0) {
                String K0 = fc.K0(i16);
                String r = moc.r(Z1);
                int i17 = connectedbotstarref.duration_months;
                ry0Var = g;
                i5 = i14;
                if (i17 <= 0) {
                    G2 = wi6.M0(2131752470, null);
                    c2 = 0;
                } else if (i17 >= 12 && i17 % 12 == 0) {
                    c2 = 0;
                    G2 = wi6.G(i17 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = wi6.G(i17, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = K0;
                objArr[1] = r;
                objArr[2] = G2;
                nu9.r(null, null, 2131752454, objArr, textView4);
            } else {
                ry0Var = g;
                i5 = i14;
                String K02 = fc.K0(i16);
                String r2 = moc.r(Z1);
                int i18 = connectedbotstarref.duration_months;
                if (i18 <= 0) {
                    G = wi6.M0(2131752470, null);
                    i6 = 3;
                    c = 0;
                } else {
                    if (i18 >= 12 && i18 % 12 == 0) {
                        c = 0;
                        G = wi6.G(i18 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    } else {
                        c = 0;
                        G = wi6.G(i18, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    }
                    i6 = 3;
                }
                Object[] objArr2 = new Object[i6];
                objArr2[c] = K02;
                objArr2[1] = r2;
                objArr2[2] = G;
                nu9.r(null, null, 2131752452, objArr2, textView4);
            }
        }
        i10.addView(textView4, o6f.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (!connectedbotstarref.revoked) {
            TextView textView5 = new TextView(context);
            r1c.X(textView5, i12, k0cVar);
            textView5.setTextSize(1, 14.0f);
            nu9.q(textView5, 17, null, 2131752455);
            i10.addView(textView5, o6f.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            ShapeDrawable Z4 = p0c.Z(bm.M(28.0f), p0c.u0(i13, k0cVar));
            n1c M9 = r1c.M(i13);
            linearLayout4.setBackground(Z4);
            r1c.j(linearLayout4, Z4, M9, null, k0cVar);
            mf0 mf0Var2 = new mf0(context);
            mf0Var2.setRoundRadius(bm.M(14.0f));
            ad0 ad0Var2 = new ad0((k0c) null);
            linearLayout4.addView(mf0Var2, o6f.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            r1c.X(textView6, i12, k0cVar);
            if (j >= 0) {
                TLRPC.User Z12 = pk7.u1(i).Z1(Long.valueOf(j));
                ad0Var2.q(Z12);
                mf0Var2.g(Z12, ad0Var2);
                textView6.setText(moc.r(Z12));
                i7 = i13;
            } else {
                i7 = i13;
                TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-j));
                ad0Var2.p(M0);
                mf0Var2.g(M0, ad0Var2);
                if (M0 == null) {
                    str2 = "";
                } else {
                    str2 = M0.title;
                }
                textView6.setText(str2);
            }
            linearLayout4.addView(textView6, o6f.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            r1c.s(imageView3, i5, k0cVar, mode);
            imageView3.setImageResource(2131230876);
            linearLayout4.addView(imageView3, o6f.t(-2, -2, 16, 2, 0, 5, 0));
            i10.addView(linearLayout4, o6f.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        } else {
            i7 = i13;
            linearLayout2 = null;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        r1c.X(textView7, i12, k0cVar);
        int M10 = bm.M(8.0f);
        int i19 = i7;
        int u0 = p0c.u0(i19, k0cVar);
        int u02 = p0c.u0(i19, k0cVar);
        int i20 = p0c.c6;
        int s = p0c.s(u02, p0c.u0(i20, k0cVar));
        tx9 h0 = p0c.h0(M10, M10, M10, M10, u0, s, s);
        n1c M11 = r1c.M(i19);
        n1c p = r1c.p(i19, i20);
        textView7.setBackground(h0);
        r1c.j(textView7, h0, M11, p, k0cVar);
        textView7.setPadding(bm.M(16.0f), bm.M(14.66f), bm.M(16.0f), bm.M(14.66f));
        String str3 = connectedbotstarref.url;
        if (str3 != null && str3.startsWith("https://")) {
            str = connectedbotstarref.url.substring(8);
        } else {
            str = connectedbotstarref.url;
        }
        textView7.setText(str);
        i10.addView(textView7, o6f.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        l61 l61Var = new l61(k0cVar, context, true);
        if (!connectedbotstarref.revoked) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new gp2(2131232118, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) wi6.M0(2131752461, null));
            l61Var.i(spannableStringBuilder2, false, true);
        } else {
            l61Var.i(wi6.M0(2131752456, null), false, true);
        }
        i10.addView(l61Var, o6f.o(-1, 48));
        ud6 ud6Var = new ud6(context, k0cVar);
        long j2 = connectedbotstarref.participants;
        if (j2 <= 0) {
            G3 = wi6.a0(null, null, 2131752459, moc.r(Z1));
        } else {
            G3 = wi6.G((int) j2, "ChannelAffiliateProgramLinkOpened", moc.r(Z1));
        }
        ud6Var.setText(G3);
        ud6Var.setGravity(17);
        ud6Var.setTextSize(1, 12.0f);
        r1c.X(ud6Var, p0c.v6, k0cVar);
        r1c.G(ud6Var, p0c.Rc, k0cVar);
        i10.addView(ud6Var, o6f.t(-1, -2, 49, 14, 12, 14, 2));
        ry0 ry0Var2 = ry0Var;
        ry0Var2.N = i10;
        og7 og7Var = new og7(connectedbotstarref, ry0Var2, k0cVar, Z1, (byte) 24);
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new u81(og7Var, (byte) 7));
        }
        oh1 oh1Var = new oh1(connectedbotstarref, i, ry0Var2, context, j, k0cVar, og7Var);
        ry0 ry0Var3 = ry0Var2;
        l61Var.setOnClickListener(oh1Var);
        ry0Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            pu0.g(i).n();
            pu0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            oh1 oh1Var2 = new oh1(i, ry0Var3, k0cVar, linearLayout5, j, context, connectedbotstarref);
            ry0Var3 = ry0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(oh1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new cd1(ry0Var3, connectedbotstarref2, (byte) 1));
        ry0Var3.H(p0c.b5);
        e T = LaunchActivity.T();
        if (!bm.S1() && T != null && !bm.w1(T)) {
            ry0Var3.U(T);
        }
        ry0Var3.show();
        return ry0Var3;
    }

    public final void E0(java.util.ArrayList r18, defpackage.jmc r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh1.E0(java.util.ArrayList, jmc):void");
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
            pu0 g = pu0.g(this.currentAccount);
            long j = this.S;
            mu0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            pk7.u1(i).m4(connectedstarrefbots.users, false);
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
            xw7.f(i).k(xw7.S3, Long.valueOf(d.b));
            d.a();
            nu0 e = pu0.g(this.currentAccount).e(j);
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
        TLMethod_payments_editConnectedStarRefBot tLMethod_payments_editConnectedStarRefBot = new TLMethod_payments_editConnectedStarRefBot();
        tLMethod_payments_editConnectedStarRefBot.link = connectedbotstarref.url;
        tLMethod_payments_editConnectedStarRefBot.peer = pk7.u1(this.currentAccount).l1(this.S);
        tLMethod_payments_editConnectedStarRefBot.revoked = true;
        getConnectionsManager().sendRequest(tLMethod_payments_editConnectedStarRefBot, new km(this, deVar, (byte) 10));
    }

    public final void I0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = wi6.M0(2131748676, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.W2(wi6.a0(null, null, 2131748675, moc.r(user)));
        alertDialog$Builder.j(wi6.M0(2131748674, null), new n11(this, connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean J0(Context context, View view, int i) {
        zb zbVar = this.W;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User Z1 = pk7.u1(this.currentAccount).Z1(Long.valueOf(connectedbotstarref.bot_id));
                g16 K = g16.K(this, view);
                K.l(2131232086, wi6.M0(2131746300, null), new f41(this, Z1, (byte) 21), Z1.bot_has_main_app);
                K.l(2131232086, wi6.M0(2131752887, null), new f41(this, connectedbotstarref, (byte) 22), !Z1.bot_has_main_app);
                K.b(2131232218, wi6.M0(2131751718, null), new tw0(this, connectedbotstarref, Z1, (byte) 16), false);
                K.m(2131232209, new og7(this, context, Z1, connectedbotstarref, (byte) 23), wi6.M0(2131748674, null), !connectedbotstarref.revoked, true);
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
        i82 i82Var = new i82(context, (byte) 4);
        this.V = i82Var;
        r1c.h(p0c.c5, null, i82Var);
        super.createView(context);
        this.T = new FrameLayout(context);
        ox4 ox4Var = new ox4(context, 1, 3);
        this.U = ox4Var;
        ox4Var.setImportantForAccessibility(4);
        ex4 ex4Var = this.U.b;
        ex4Var.z = p0c.Ok;
        ex4Var.A = p0c.Pk;
        ex4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, o6f.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        j0(wi6.M0(2131752441, null), bm.W2(wi6.M0(2131752442, null)), this.T, null);
        this.c.setOnItemClickListener(new l0(this, context, (byte) 4));
        this.c.setOnItemLongClickListener(new n11(this, context, (byte) 8));
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(a73.h);
        qe3Var.n(350L);
        this.c.setItemAnimator(qe3Var);
        this.c.setOnScrollListener(new y(this, (byte) 14));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zb zbVar;
        int i3 = xw7.S3;
        long j = this.S;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                zb zbVar2 = this.W;
                if (zbVar2 != null) {
                    zbVar2.O(true);
                }
                pu0.g(this.currentAccount).d(j).a();
            }
        } else if (i == xw7.R3 && ((Long) objArr[0]).longValue() == j && (zbVar = this.W) != null) {
            zbVar.O(true);
        }
    }

    @Override
    public final gi9 k0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.W = zbVar;
        return zbVar;
    }

    @Override
    public final v6b m0() {
        yb ybVar = new yb(getParentActivity(), (byte) 1);
        ybVar.c();
        return ybVar;
    }

    @Override
    public final boolean onFragmentCreate() {
        xw7.f(this.currentAccount).b(this, xw7.S3);
        xw7.f(this.currentAccount).b(this, xw7.R3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        xw7.f(this.currentAccount).n(this, xw7.S3);
        xw7.f(this.currentAccount).n(this, xw7.R3);
    }

    @Override
    public final void onPause() {
        super.onPause();
        ox4 ox4Var = this.U;
        if (ox4Var != null) {
            ox4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ox4 ox4Var = this.U;
        if (ox4Var != null) {
            ox4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }
}
