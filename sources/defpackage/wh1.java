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
public final class wh1 extends p65 implements nu7 {
    public final long S;
    public FrameLayout T;
    public rw4 U;
    public n82 V;
    public yb W;

    public wh1(long j) {
        this.S = j;
        this.N = true;
        this.M = am.M(60.0f);
    }

    public static int B0(wh1 wh1Var) {
        return wh1Var.currentAccount;
    }

    public static int C0(wh1 wh1Var) {
        return wh1Var.currentAccount;
    }

    public static void K0(android.content.Context r34, int r35, final org.telegram.tgnet.tl.TL_payments.starRefProgram r36, long r37, defpackage.ewb r39, boolean r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh1.K0(android.content.Context, int, org.telegram.tgnet.tl.TL_payments$starRefProgram, long, ewb, boolean):void");
    }

    public static vy0 L0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, ewb ewbVar) {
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
        vy0 h = gp9.h(1, ewbVar, context, false);
        TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout j2 = gp9.j(context, 1);
        j2.setPadding(am.M(16.0f), am.M(20.0f), am.M(16.0f), am.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        int M = am.M(40.0f);
        if (connectedbotstarref.revoked) {
            i2 = jwb.lk;
        } else {
            i2 = jwb.Di;
        }
        Drawable K = jwb.K(M, jwb.w0(i2, ewbVar));
        if (connectedbotstarref.revoked) {
            i3 = jwb.lk;
        } else {
            i3 = jwb.Di;
        }
        dxb M2 = hxb.M(i3);
        view.setBackground(K);
        hxb.j(view, K, M2, null, ewbVar);
        frameLayout.addView(view, b1f.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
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
        frameLayout.addView(imageView, b1f.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M3 = am.M(50.0f);
            int i10 = jwb.h5;
            Drawable b0 = jwb.b0(M3, jwb.w0(i10, ewbVar));
            dxb M4 = hxb.M(i10);
            frameLayout2.setBackground(b0);
            hxb.j(frameLayout2, b0, M4, null, ewbVar);
            frameLayout.addView(frameLayout2, b1f.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(am.o());
            textView.setTextSize(1, 12.0f);
            int M5 = am.M(9.5f);
            if (connectedbotstarref.revoked) {
                i8 = jwb.lk;
            } else {
                i8 = jwb.jk;
            }
            Drawable b02 = jwb.b0(M5, jwb.w0(i8, ewbVar));
            if (connectedbotstarref.revoked) {
                i9 = jwb.lk;
            } else {
                i9 = jwb.jk;
            }
            dxb M6 = hxb.M(i9);
            textView.setBackground(b02);
            hxb.j(textView, b02, M6, null, ewbVar);
            textView.setTextColor(-1);
            textView.setPadding(am.M(6.66f), 0, am.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            wo2 wo2Var = new wo2(2131231979, 0);
            wo2Var.I = 0.937f;
            wo2Var.J = 0.937f;
            wo2Var.r = -am.M(1.33f);
            wo2Var.s = am.M(1.0f);
            wo2Var.H = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, b1f.d(-1, 19.0f, 119, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, b1f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i11 = jwb.G6;
        hxb.X(textView2, i11, ewbVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(jh6.M0(2131752451, null));
        textView2.setTypeface(am.o());
        j2.addView(textView2, b1f.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M7 = am.M(28.0f);
        int i12 = jwb.a7;
        ShapeDrawable b03 = jwb.b0(M7, jwb.w0(i12, ewbVar));
        dxb M8 = hxb.M(i12);
        linearLayout3.setBackground(b03);
        hxb.j(linearLayout3, b03, M8, null, ewbVar);
        lf0 lf0Var = new lf0(context);
        lf0Var.setRoundRadius(am.M(14.0f));
        zc0 zc0Var = new zc0((ewb) null);
        linearLayout3.addView(lf0Var, b1f.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        hxb.X(textView3, i11, ewbVar);
        textView3.setText(fi3.k(i, connectedbotstarref.bot_id));
        zc0Var.q(X1);
        lf0Var.g(X1, zc0Var);
        linearLayout3.addView(textView3, b1f.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i13 = jwb.r5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        hxb.s(imageView2, i13, ewbVar, mode);
        imageView2.setImageResource(2131232723);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, b1f.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, b1f.t(-2, 28, 1, 4, 0, 4, 0));
        n7f.a(linearLayout3);
        TextView textView4 = new TextView(context);
        hxb.X(textView4, i11, ewbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(am.V2(jh6.M0(2131752453, null)));
            vy0Var = h;
            i5 = i13;
            linearLayout = linearLayout3;
        } else {
            int i14 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i15 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (i14 < 0) {
                String K0 = ec.K0(i15);
                String r = rjc.r(X1);
                int i16 = connectedbotstarref.duration_months;
                vy0Var = h;
                i5 = i13;
                if (i16 <= 0) {
                    G2 = jh6.M0(2131752470, null);
                    c2 = 0;
                } else if (i16 >= 12 && i16 % 12 == 0) {
                    c2 = 0;
                    G2 = jh6.G(i16 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = jh6.G(i16, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = K0;
                objArr[1] = r;
                objArr[2] = G2;
                gp9.r(null, null, 2131752454, objArr, textView4);
            } else {
                vy0Var = h;
                i5 = i13;
                String K02 = ec.K0(i15);
                String r2 = rjc.r(X1);
                int i17 = connectedbotstarref.duration_months;
                if (i17 <= 0) {
                    G = jh6.M0(2131752470, null);
                    i6 = 3;
                    c = 0;
                } else {
                    if (i17 >= 12 && i17 % 12 == 0) {
                        c = 0;
                        G = jh6.G(i17 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    } else {
                        c = 0;
                        G = jh6.G(i17, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    }
                    i6 = 3;
                }
                Object[] objArr2 = new Object[i6];
                objArr2[c] = K02;
                objArr2[1] = r2;
                objArr2[2] = G;
                gp9.r(null, null, 2131752452, objArr2, textView4);
            }
        }
        j2.addView(textView4, b1f.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (!connectedbotstarref.revoked) {
            TextView textView5 = new TextView(context);
            hxb.X(textView5, i11, ewbVar);
            textView5.setTextSize(1, 14.0f);
            gp9.q(textView5, 17, null, 2131752455);
            j2.addView(textView5, b1f.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            ShapeDrawable b04 = jwb.b0(am.M(28.0f), jwb.w0(i12, ewbVar));
            dxb M9 = hxb.M(i12);
            linearLayout4.setBackground(b04);
            hxb.j(linearLayout4, b04, M9, null, ewbVar);
            lf0 lf0Var2 = new lf0(context);
            lf0Var2.setRoundRadius(am.M(14.0f));
            zc0 zc0Var2 = new zc0((ewb) null);
            linearLayout4.addView(lf0Var2, b1f.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            hxb.X(textView6, i11, ewbVar);
            if (j >= 0) {
                TLRPC.User X12 = li7.s1(i).X1(Long.valueOf(j));
                zc0Var2.q(X12);
                lf0Var2.g(X12, zc0Var2);
                textView6.setText(rjc.r(X12));
                i7 = i12;
            } else {
                i7 = i12;
                TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-j));
                zc0Var2.p(M0);
                lf0Var2.g(M0, zc0Var2);
                if (M0 == null) {
                    str2 = "";
                } else {
                    str2 = M0.title;
                }
                textView6.setText(str2);
            }
            linearLayout4.addView(textView6, b1f.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            hxb.s(imageView3, i5, ewbVar, mode);
            imageView3.setImageResource(2131230876);
            linearLayout4.addView(imageView3, b1f.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, b1f.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        } else {
            i7 = i12;
            linearLayout2 = null;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        hxb.X(textView7, i11, ewbVar);
        int M10 = am.M(8.0f);
        int i18 = i7;
        int w0 = jwb.w0(i18, ewbVar);
        int w02 = jwb.w0(i18, ewbVar);
        int i19 = jwb.i6;
        int v = jwb.v(w02, jwb.w0(i19, ewbVar));
        pg0 i0 = jwb.i0(M10, M10, M10, M10, w0, v, v);
        dxb M11 = hxb.M(i18);
        dxb p = hxb.p(i18, i19);
        textView7.setBackground(i0);
        hxb.j(textView7, i0, M11, p, ewbVar);
        textView7.setPadding(am.M(16.0f), am.M(14.66f), am.M(16.0f), am.M(14.66f));
        String str3 = connectedbotstarref.url;
        if (str3 != null && str3.startsWith("https://")) {
            str = connectedbotstarref.url.substring(8);
        } else {
            str = connectedbotstarref.url;
        }
        textView7.setText(str);
        j2.addView(textView7, b1f.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        l61 l61Var = new l61(ewbVar, context, true);
        if (!connectedbotstarref.revoked) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new wo2(2131232114, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) jh6.M0(2131752461, null));
            l61Var.i(spannableStringBuilder2, false, true);
        } else {
            l61Var.i(jh6.M0(2131752456, null), false, true);
        }
        j2.addView(l61Var, b1f.o(-1, 48));
        hc6 hc6Var = new hc6(context, ewbVar);
        long j3 = connectedbotstarref.participants;
        if (j3 <= 0) {
            G3 = jh6.a0(null, null, 2131752459, rjc.r(X1));
        } else {
            G3 = jh6.G((int) j3, "ChannelAffiliateProgramLinkOpened", rjc.r(X1));
        }
        hc6Var.setText(G3);
        hc6Var.setGravity(17);
        hc6Var.setTextSize(1, 12.0f);
        hxb.X(hc6Var, jwb.B6, ewbVar);
        hxb.G(hc6Var, jwb.Xc, ewbVar);
        j2.addView(hc6Var, b1f.t(-1, -2, 49, 14, 12, 14, 2));
        vy0 vy0Var2 = vy0Var;
        vy0Var2.N = j2;
        bf7 bf7Var = new bf7(connectedbotstarref, vy0Var2, ewbVar, X1, (byte) 24);
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new u81(bf7Var, (byte) 7));
        }
        oh1 oh1Var = new oh1(connectedbotstarref, i, vy0Var2, context, j, ewbVar, bf7Var);
        vy0 vy0Var3 = vy0Var2;
        l61Var.setOnClickListener(oh1Var);
        vy0Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            tu0.g(i).n();
            tu0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            oh1 oh1Var2 = new oh1(i, vy0Var3, ewbVar, linearLayout5, j, context, connectedbotstarref);
            vy0Var3 = vy0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(oh1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new cd1(vy0Var3, connectedbotstarref2, (byte) 1));
        vy0Var3.H(jwb.h5);
        e S = LaunchActivity.S();
        if (!am.R1() && S != null && !am.v1(S)) {
            vy0Var3.U(S);
        }
        vy0Var3.show();
        return vy0Var3;
    }

    public final void E0(java.util.ArrayList r18, defpackage.rhc r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh1.E0(java.util.ArrayList, rhc):void");
    }

    public final void F0(Context context, int i) {
        yb ybVar = this.W;
        if (ybVar != null) {
            Object obj = ybVar.G(i).H;
            if (obj instanceof TL_payments.starRefProgram) {
                K0(context, this.currentAccount, (TL_payments.starRefProgram) obj, this.S, this.resourceProvider, false);
            } else if (obj instanceof TL_payments.connectedBotStarRef) {
                L0(context, this.currentAccount, (TL_payments.connectedBotStarRef) obj, this.S, this.resourceProvider);
            }
        }
    }

    public final void G0(TLObject tLObject, ce ceVar) {
        if (tLObject instanceof TL_payments.connectedStarRefBots) {
            TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
            tu0 g = tu0.g(this.currentAccount);
            long j = this.S;
            qu0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            li7.s1(i).k4(connectedstarrefbots.users, false);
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
            ru7.f(i).k(ru7.P3, Long.valueOf(d.b));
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
        ceVar.dismiss();
    }

    public final void H0(TL_payments.connectedBotStarRef connectedbotstarref) {
        ce ceVar = new ce(3, null, getParentActivity());
        ceVar.r(200L);
        TL_payments.editConnectedStarRefBot editconnectedstarrefbot = new TL_payments.editConnectedStarRefBot();
        editconnectedstarrefbot.link = connectedbotstarref.url;
        editconnectedstarrefbot.peer = li7.s1(this.currentAccount).j1(this.S);
        editconnectedstarrefbot.revoked = true;
        getConnectionsManager().sendRequest(editconnectedstarrefbot, new jm(this, ceVar, (byte) 10));
    }

    public final void I0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = jh6.M0(2131748734, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = am.V2(jh6.a0(null, null, 2131748733, rjc.r(user)));
        alertDialog$Builder.j(jh6.M0(2131748732, null), new q11(this, connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean J0(Context context, View view, int i) {
        yb ybVar = this.W;
        if (ybVar != null) {
            Object obj = ybVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User X1 = li7.s1(this.currentAccount).X1(Long.valueOf(connectedbotstarref.bot_id));
                uz5 K = uz5.K(this, view);
                K.l(2131232082, jh6.M0(2131746366, null), new i41(this, X1, (byte) 21), X1.bot_has_main_app);
                K.l(2131232082, jh6.M0(2131752887, null), new i41(this, connectedbotstarref, (byte) 22), !X1.bot_has_main_app);
                K.b(2131232214, jh6.M0(2131751721, null), new xw0(this, connectedbotstarref, X1, (byte) 16), false);
                K.m(2131232205, new bf7(this, context, X1, connectedbotstarref, (byte) 23), jh6.M0(2131748732, null), !connectedbotstarref.revoked, true);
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
        this.F = am.M(238.0f);
        n82 n82Var = new n82(context, (byte) 4);
        this.V = n82Var;
        hxb.h(jwb.i5, null, n82Var);
        super.createView(context);
        this.T = new FrameLayout(context);
        rw4 rw4Var = new rw4(context, 1, 3);
        this.U = rw4Var;
        rw4Var.setImportantForAccessibility(4);
        hw4 hw4Var = this.U.b;
        hw4Var.z = jwb.Uk;
        hw4Var.A = jwb.Vk;
        hw4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, b1f.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        k0(jh6.M0(2131752441, null), am.V2(jh6.M0(2131752442, null)), this.T, null);
        this.c.setOnItemClickListener(new l0(this, context, (byte) 4));
        this.c.setOnItemLongClickListener(new q11(this, context, (byte) 8));
        he3 he3Var = new he3();
        he3Var.m = false;
        he3Var.C = false;
        he3Var.o(r63.h);
        he3Var.n(350L);
        this.c.setItemAnimator(he3Var);
        this.c.setOnScrollListener(new y(this, (byte) 14));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yb ybVar;
        int i3 = ru7.P3;
        long j = this.S;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                yb ybVar2 = this.W;
                if (ybVar2 != null) {
                    ybVar2.O(true);
                }
                tu0.g(this.currentAccount).d(j).a();
            }
        } else if (i == ru7.O3 && ((Long) objArr[0]).longValue() == j && (ybVar = this.W) != null) {
            ybVar.O(true);
        }
    }

    @Override
    public final df9 l0() {
        yb ybVar = new yb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.W = ybVar;
        return ybVar;
    }

    @Override
    public final k3b n0() {
        xb xbVar = new xb(getParentActivity(), (byte) 1);
        xbVar.c();
        return xbVar;
    }

    @Override
    public final boolean onFragmentCreate() {
        ru7.f(this.currentAccount).b(this, ru7.P3);
        ru7.f(this.currentAccount).b(this, ru7.O3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ru7.f(this.currentAccount).n(this, ru7.P3);
        ru7.f(this.currentAccount).n(this, ru7.O3);
    }

    @Override
    public final void onPause() {
        super.onPause();
        rw4 rw4Var = this.U;
        if (rw4Var != null) {
            rw4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        rw4 rw4Var = this.U;
        if (rw4Var != null) {
            rw4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }
}
