package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;
public final class vw5 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public vw5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a(View view) {
        int i;
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        privacySettingsActivity.getClass();
        ((AlertDialog$Builder) this.c).a.M0.run();
        Integer num = (Integer) view.getTag();
        if (num.intValue() == 0) {
            i = 30;
        } else if (num.intValue() == 1) {
            i = 90;
        } else if (num.intValue() == 2) {
            i = 182;
        } else if (num.intValue() == 3) {
            i = 365;
        } else if (num.intValue() == 4) {
            i = 548;
        } else if (num.intValue() == 5) {
            i = 730;
        } else {
            i = 0;
        }
        hd hdVar = new hd(3, null, privacySettingsActivity.getParentActivity());
        hdVar.j0 = false;
        hdVar.show();
        TL_account.setAccountTTL setaccountttl = new TL_account.setAccountTTL();
        TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
        setaccountttl.ttl = tL_accountDaysTTL;
        tL_accountDaysTTL.days = i;
        privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new qp8(privacySettingsActivity, hdVar, setaccountttl, (byte) 1));
    }

    private final void b(View view) {
        fq8 fq8Var = (fq8) this.b;
        j49 j49Var = (j49) this.c;
        boolean z = fq8Var.w;
        fq8Var.w = !z;
        if (!z) {
            j49Var.H(36);
            j49Var.K(69);
        } else {
            j49Var.H(69);
            j49Var.K(99);
        }
        j49Var.start();
    }

    private final void c(View view) {
        RectF rectF = ProfileActivity.Z6;
        w21.e();
        n01.u(((ProfileActivity) this.b).getParentActivity(), ((TL_fragment.TL_collectibleInfo) this.c).url);
    }

    private final void d(View view) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.c;
        RectF rectF = ProfileActivity.Z6;
        long j = profileActivity.e1;
        long j2 = profileActivity.E1;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2 = chat.default_banned_rights;
        TLRPC.ChannelParticipant channelParticipant = profileActivity.H2;
        if (channelParticipant != null) {
            tL_chatBannedRights = channelParticipant.banned_rights;
        } else {
            tL_chatBannedRights = null;
        }
        yd2 yd2Var = new yd2(j, j2, null, tL_chatBannedRights2, tL_chatBannedRights, "", 1, true, false, null);
        yd2Var.Y0 = new ls8(profileActivity, chat, yd2Var);
        profileActivity.presentFragment(yd2Var);
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        int i;
        char c;
        char c2;
        String a0;
        int i2;
        int i3;
        TLRPC.TL_auth_sentCode tL_auth_sentCode;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Integer num;
        i88 i88Var;
        StringBuilder sb;
        int i9;
        long j;
        int i10;
        int i11;
        int i12 = 8;
        boolean z3 = false;
        int i13 = 1;
        switch (this.a) {
            case 0:
                cx5 cx5Var = (cx5) this.b;
                ax5 ax5Var = (ax5) this.c;
                TLRPC.InputPeer j1 = ce7.s1(cx5Var.a).j1(y57.B1(cx5Var.w1));
                if (cx5Var.v1 == 2) {
                    if (cx5Var.w1 != cx5Var.x1) {
                        if (cx5Var.s1.size() > 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ax5Var.a(j1, z, false, false);
                    }
                } else {
                    cx5Var.y1 = j1;
                }
                cx5Var.dismiss();
                return;
            case 1:
                py5 py5Var = (py5) this.b;
                e eVar = (e) this.c;
                py5Var.R.dismiss();
                if (py5Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i14 = py5Var.d0;
                    if (i14 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i14 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    dk3 dk3Var = new dk3(bundle);
                    dk3Var.E2 = new d44(py5Var, dk3Var, (byte) 9);
                    eVar.presentFragment(dk3Var);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putInt("type", py5Var.d0);
                e61 e61Var = new e61(bundle2);
                e61Var.d = py5Var.g0;
                e61Var.X();
                eVar.presentFragment(e61Var);
                return;
            case 2:
                e06[] e06VarArr = (e06[]) this.c;
                String str = LaunchActivity.C1;
                Integer num2 = (Integer) view.getTag();
                ((qc6[]) this.b)[0] = ((e06) view).getCurrentLocale();
                for (int i15 = 0; i15 < 2; i15++) {
                    e06 e06Var = e06VarArr[i15];
                    if (i15 == num2.intValue()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    e06Var.a.a(z2, true);
                }
                return;
            case 3:
                o56 o56Var = (o56) this.b;
                Context context = (Context) this.c;
                e eVar2 = o56Var.F2;
                int i16 = o56Var.c2;
                if (i16 != 11 && i16 != 34) {
                    if (i16 != 19 && i16 != 32 && !o56Var.k1()) {
                        if (i16 != 18 && i16 != 20 && i16 != 24 && i16 != 25 && i16 != 26 && i16 != 29 && i16 != 22 && i16 != 23 && i16 != 21 && i16 != 27 && i16 != 28 && i16 != 30 && i16 != 35) {
                            if (!pdc.h(o56Var.a).p() && !ce7.s1(o56Var.a).M3() && !o56Var.I2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, o56.m1(i16)));
                                    o56Var.dismiss();
                                    return;
                                }
                                return;
                            }
                            o56Var.dismiss();
                            return;
                        }
                        gl.g(o56Var.c1());
                        o56Var.dismiss();
                        return;
                    }
                    yg1 yg1Var = o56Var.X1;
                    if (yg1Var.b) {
                        if (pdc.h(o56Var.a).p() && on0.k()) {
                            ym0.i(o56Var.V1, o56Var);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, o56Var.J0, context);
                        alertDialog$Builder.a.S = sc6.M0(2131746753, null);
                        if (o56Var.j1()) {
                            i = 2131746751;
                        } else {
                            i = 2131746752;
                        }
                        alertDialog$Builder.a.U = gl.T2(sc6.M0(i, null));
                        alertDialog$Builder.j(sc6.M0(2131752109, null), new z46(o56Var, (byte) 0));
                        alertDialog$Builder.g(sc6.M0(2131752562, null), new kr5((byte) 10));
                        alertDialog$Builder.o();
                        return;
                    } else if (yg1Var.a) {
                        if (yg1Var.c == 0) {
                            if (yg1Var.e && on0.k()) {
                                o56Var.a2 = true;
                                o56Var.s2.e0 = false;
                                e eVar3 = o56Var.r1;
                                yg1 yg1Var2 = o56Var.X1;
                                r79 r79Var = new r79(eVar3, yg1Var2.h, yg1Var2.k);
                                r79Var.show();
                                r79Var.I0 = new o1(o56Var, (byte) 24);
                                return;
                            }
                            o56Var.a1();
                            return;
                        }
                        ?? frameLayout = new FrameLayout(o56Var.getContext());
                        de0 de0Var = new de0(o56Var.getContext());
                        de0Var.setRoundRadius(gl.M(30.0f));
                        frameLayout.addView(de0Var, que.c(60.0f, 60));
                        frameLayout.setClipChildren(false);
                        Paint paint = new Paint(1);
                        paint.setColor(pqb.w0(null, pqb.h5, false));
                        frameLayout.addView(new d56(o56Var.getContext(), paint, o56Var.getContext().getDrawable(2131231132)), que.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                        ImageView imageView = new ImageView(o56Var.getContext());
                        imageView.setImageResource(2131232064);
                        nrb.s(imageView, pqb.m6, null, PorterDuff.Mode.SRC_ATOP);
                        frameLayout.addView(imageView, que.e(24, 24, 17));
                        de0 de0Var2 = new de0(o56Var.getContext());
                        de0Var2.setRoundRadius(gl.M(30.0f));
                        frameLayout.addView(de0Var2, que.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                        ?? frameLayout2 = new FrameLayout(o56Var.getContext());
                        frameLayout2.addView(frameLayout, que.e(-2, 60, 1));
                        frameLayout2.setClipChildren(false);
                        TextView textView = new TextView(context);
                        textView.setLetterSpacing(0.025f);
                        nrb.X(textView, pqb.j5, null);
                        textView.setTextSize(1, 16.0f);
                        frameLayout2.addView(textView, que.t(-1, -2, 0, 24, 80, 24, 0));
                        rb0 rb0Var = new rb0((kqb) null);
                        TLRPC.Chat M0 = ce7.s1(o56Var.a).M0(Long.valueOf(-o56Var.X1.c));
                        rb0Var.p(M0);
                        de0Var.g(M0, rb0Var);
                        rb0 rb0Var2 = new rb0((kqb) null);
                        TLRPC.Chat M02 = ce7.s1(o56Var.a).M0(Long.valueOf(-o56Var.V1));
                        rb0Var2.p(M02);
                        de0Var2.g(M02, rb0Var2);
                        ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                        alertDialog$Builder2.n(frameLayout2);
                        ck9.r("ReplaceBoostChannelDescription", null, 2131745989, new Object[]{M0.title, M02.title}, textView);
                        alertDialog$Builder2.j(sc6.M0(2131745991, null), new z46(o56Var, (byte) 1));
                        alertDialog$Builder2.g(sc6.M0(2131752562, null), new kr5((byte) 11));
                        alertDialog$Builder2.o();
                        return;
                    } else {
                        int i17 = yg1Var.f;
                        if (i17 != 0) {
                            ym0.g(i17);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 4:
                ij.x((Context) this.c, sc6.M0(2131750834, null), sc6.M0(2131745230, null), -1L, new o66((y66) this.b, (byte) 0));
                return;
            case 5:
                y66 y66Var = (y66) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (y66Var.e == null) {
                    v66 v66Var = y66Var.f;
                    if (v66Var.e.h) {
                        int i18 = -y66Var.N;
                        y66Var.N = i18;
                        gl.B3(i18, v66Var, null);
                        return;
                    }
                    lnb lnbVar = (lnb) view;
                    Switch r3 = lnbVar.e;
                    lnbVar.setChecked(!r3.h);
                    w66 w66Var = y66Var.r;
                    if (r3.h) {
                        i12 = 0;
                    }
                    w66Var.setVisibility(i12);
                    gl.r(runnableArr[0]);
                    boolean z4 = r3.h;
                    v66 v66Var2 = y66Var.f;
                    if (z4) {
                        v66Var2.setChecked(false);
                        y66Var.f.setCheckBoxIcon(2131232532);
                        y66Var.h.setText(sc6.M0(2131754186, null));
                        r66 r66Var = new r66(y66Var, (byte) 1);
                        runnableArr[0] = r66Var;
                        gl.e3(r66Var, 60L);
                        return;
                    }
                    v66Var2.setCheckBoxIcon(0);
                    y66Var.h.setText(sc6.M0(2131754187, null));
                    r66 r66Var2 = new r66(y66Var, (byte) 2);
                    runnableArr[0] = r66Var2;
                    gl.d3(r66Var2);
                    return;
                }
                return;
            case 6:
                yd6 yd6Var = (yd6) this.b;
                yd6Var.A0((td6) this.c);
                sd6 sd6Var = yd6Var.P0;
                if (sd6Var != null) {
                    sd6Var.dismiss();
                    return;
                }
                return;
            case 7:
                ig6 ig6Var = (ig6) this.b;
                Context context2 = (Context) this.c;
                String string = ig6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj = new Object();
                    obj.a |= 256;
                    obj.b = indexOf;
                    int i19 = lastIndexOf + 1;
                    obj.c = i19;
                    spannableStringBuilder.setSpan(new ipb(obj, 0), indexOf, i19, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = sc6.M0(2131748474, null);
                SpannableStringBuilder T2 = gl.T2(sc6.M0(2131748478, null));
                int i20 = ig6Var.H;
                int i21 = i20 / 86400;
                int i22 = i20 % 86400;
                int i23 = i22 / 3600;
                int i24 = (i22 % 3600) / 60;
                if (i21 == 0 && i23 == 0) {
                    i24 = Math.max(1, i24);
                }
                if (i21 != 0 && i23 != 0) {
                    c = 0;
                    a0 = sc6.a0(null, null, 2131748481, sc6.G(i21, "Days", new Object[0]), sc6.G(i23, "Hours", new Object[0]));
                    c2 = 1;
                } else {
                    c = 0;
                    if (i23 != 0 && i24 != 0) {
                        c2 = 1;
                        a0 = sc6.a0(null, null, 2131748481, sc6.G(i23, "Hours", new Object[0]), sc6.G(i24, "Minutes", new Object[0]));
                    } else {
                        c2 = 1;
                        if (i21 != 0) {
                            a0 = sc6.a0(null, null, 2131748480, sc6.G(i21, "Days", new Object[0]));
                        } else if (i23 != 0) {
                            a0 = sc6.a0(null, null, 2131748480, sc6.G(i21, "Hours", new Object[0]));
                        } else {
                            a0 = sc6.a0(null, null, 2131748480, sc6.G(i24, "Minutes", new Object[0]));
                        }
                    }
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[c2] = a0;
                alertDialog$Builder3.a.U = gl.n0(T2, charSequenceArr);
                alertDialog$Builder3.j(sc6.M0(2131748482, null), new b15(ig6Var, (byte) 26));
                alertDialog$Builder3.g(sc6.M0(2131752562, null), null);
                alertDialog$Builder3.o();
                return;
            case 8:
                qg6 qg6Var = (qg6) this.b;
                Context context3 = (Context) this.c;
                vi6 vi6Var = qg6Var.E;
                if (vi6Var.W.getTag() == null) {
                    if (qg6Var.n.has_recovery) {
                        vi6Var.A1(0, true);
                        TLRPC.TL_auth_requestPasswordRecovery tL_auth_requestPasswordRecovery = new TLRPC.TL_auth_requestPasswordRecovery();
                        i2 = ((e) vi6Var).currentAccount;
                        ConnectionsManager.getInstance(i2).sendRequest(tL_auth_requestPasswordRecovery, new og6(qg6Var, (byte) 1), 10);
                        return;
                    }
                    gl.u1(qg6Var.a);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                    alertDialog$Builder4.a.S = sc6.M0(2131745790, null);
                    alertDialog$Builder4.a.U = sc6.M0(2131745792, null);
                    alertDialog$Builder4.j(sc6.M0(2131751998, null), null);
                    alertDialog$Builder4.g(sc6.M0(2131745836, null), new b15(qg6Var, (byte) 27));
                    alertDialog$Builder4.o();
                    return;
                }
                return;
            case 9:
                yh6 yh6Var = (yh6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = yh6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = yh6Var.s0) != null) {
                    yh6Var.v0.p1(bundle3, tL_auth_sentCode, true);
                    return;
                } else if (!yh6Var.g0) {
                    wh6 wh6Var = yh6Var.w;
                    if ((wh6Var == null || wh6Var.getVisibility() == 8) && !yh6Var.l0) {
                        if (yh6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = yh6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = yh6Var.c;
                            tL_auth_reportMissingCode.mnc = "";
                            try {
                                String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                if (!TextUtils.isEmpty(networkOperator)) {
                                    networkOperator.substring(0, 3);
                                    tL_auth_reportMissingCode.mnc = networkOperator.substring(3);
                                }
                                i3 = 1;
                            } catch (Exception e) {
                                i3 = 1;
                                yc4.g(e, true);
                            }
                            yh6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = sc6.M0(2131745790, null);
                            Object[] objArr = new Object[i3];
                            objArr[0] = yh6Var.b;
                            alertDialog$Builder5.a.U = gl.T2(sc6.a0(null, null, 2131751402, objArr));
                            alertDialog$Builder5.h(sc6.M0(2131751403, null), new d44(yh6Var, context4, (byte) 26));
                            alertDialog$Builder5.j(sc6.M0(2131751998, null), null);
                            alertDialog$Builder5.g(sc6.M0(2131751405, null), new nh6(yh6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            return;
                        } else if (yh6Var.v0.W.getTag() == null) {
                            yh6Var.v();
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else {
                    return;
                }
            case 10:
                ui6 ui6Var = (ui6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = ui6Var.R;
                if (toast != null) {
                    toast.cancel();
                    ui6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i25 = ui6Var.P;
                if (i25 > 0 && currentTimeMillis - ui6Var.Q > 1500) {
                    i4 = 0;
                    ui6Var.P = 0;
                    i5 = 0;
                } else {
                    i4 = 0;
                    i5 = i25;
                }
                int i26 = i5 + 1;
                ui6Var.P = i26;
                ui6Var.Q = currentTimeMillis;
                if (i26 >= 5) {
                    ui6Var.P = i4;
                    ui6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(ui6Var.getContext());
                    alertDialog$Builder6.a.S = sc6.M0(2131745206, null);
                    if (g11.a) {
                        i6 = 2131751596;
                    } else {
                        i6 = 2131751588;
                    }
                    alertDialog$Builder6.e(new String[]{sc6.M0(i6, null), sc6.M0(2131751570, null)}, new r20(ui6Var, (byte) 2));
                    alertDialog$Builder6.o();
                    return;
                } else if (i26 > 1) {
                    Toast makeText = Toast.makeText(context5, sc6.G(5 - i26, "DebugMenuLoginToast", new Object[0]), 0);
                    ui6Var.R = makeText;
                    makeText.show();
                    return;
                } else {
                    return;
                }
            case 11:
                y57 y57Var = (y57) this.c;
                g87 g87Var = ((e87) this.b).d;
                if (!g87Var.b0(y57Var)) {
                    g87Var.getOrCreateStoryViewer().J(g87Var.getParentActivity(), y57Var.l, a9b.a(g87Var.f));
                    return;
                }
                return;
            case 12:
                ((zn7) this.b).finishPreviewFragment();
                ((ln7) this.c).run();
                return;
            case 13:
                jz0 jz0Var = (jz0) this.c;
                if (!((hu7) this.b).g2) {
                    jz0Var.run();
                    return;
                }
                return;
            case 14:
                lv7 lv7Var = (lv7) this.b;
                gfc gfcVar = (gfc) this.c;
                d51 d51Var = lv7Var.q1;
                if (d51Var.e0 && !d51Var.R) {
                    gl.u1(lv7Var.n1);
                    gfcVar.a(Long.valueOf(lv7Var.s1));
                    return;
                }
                return;
            case 15:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                EditTextBoldCursor editTextBoldCursor = passcodeActivity.h;
                if (atomicBoolean.get()) {
                    i7 = 144;
                } else {
                    i7 = 128;
                }
                editTextBoldCursor.setInputType(i7 | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                ImageView imageView2 = passcodeActivity.s;
                if (atomicBoolean.get()) {
                    i8 = pqb.l6;
                } else {
                    i8 = pqb.H6;
                }
                nrb.s(imageView2, i8, null, PorterDuff.Mode.SRC_ATOP);
                return;
            case 16:
                ((p) this.b).m0(view, (String) this.c);
                return;
            case 17:
                m88 m88Var = (m88) this.b;
                ((teb) m88Var.A1).h(new an8(m88Var.t0.f, 14, false));
                ((nx0) this.c).dismiss();
                return;
            case 18:
                m88 m88Var2 = (m88) this.b;
                q9b q9bVar = (q9b) this.c;
                cfb cfbVar = m88Var2.t0;
                if (q9bVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    int i27 = (q9bVar.b.longValue() > 0L ? 1 : (q9bVar.b.longValue() == 0L ? 0 : -1));
                    Long l = q9bVar.b;
                    if (i27 >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (q9bVar.e && (num = q9bVar.d) != null) {
                        bundle4.putInt("message_id", num.intValue());
                        cfbVar.L(new cv1(bundle4));
                        return;
                    }
                    cfbVar.L(new ProfileActivity(bundle4, null));
                    return;
                }
                w21 Q = new e31(m88Var2.M0, m88Var2.l0).Q(2131624012, 36, sc6.M0(2131744310, null));
                Q.a = 3;
                Q.k(true);
                return;
            case 19:
                m88 m88Var3 = ((h88) this.b).x;
                uy3 alert = ((jab) this.c).getAlert();
                if (alert != null && (i88Var = m88Var3.A1) != null) {
                    ((teb) i88Var).h(alert);
                    m88Var3.d1.a();
                    return;
                }
                return;
            case 20:
                p98 p98Var = (p98) this.b;
                kqb kqbVar = (kqb) this.c;
                ArrayList arrayList = p98Var.F1;
                ArrayList arrayList2 = p98Var.G1;
                e eVar4 = p98Var.s1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = p98Var.H1;
                if (p98Var.D1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(p98Var.getContext());
                    alertDialog$Builder7.a.S = sc6.M0(2131754437, null);
                    alertDialog$Builder7.g(sc6.M0(2131752562, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{sc6.M0(2131751674, null), sc6.M0(2131754368, null)}, new l98(p98Var));
                    alertDialog$Builder7.o();
                    return;
                }
                if (!tL_userContact_old2.restriction_reason.isEmpty()) {
                    sb = new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text);
                } else {
                    sb = new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", uv2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                }
                int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf2 >= 0) {
                    tL_userContact_old2.phone = null;
                    int size = arrayList2.size() - 1;
                    while (size >= 0) {
                        fl flVar = (fl) arrayList2.get(size);
                        boolean z5 = flVar.d;
                        int i28 = i13;
                        ?? r8 = flVar.a;
                        if (z5) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = flVar.c(z3);
                            }
                            for (int i29 = z3; i29 < r8.size(); i29++) {
                                sb.insert(lastIndexOf2, ((String) r8.get(i29)) + "\n");
                            }
                        }
                        size--;
                        i13 = i28;
                        z3 = false;
                    }
                    i9 = i13;
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        fl flVar2 = (fl) arrayList.get(size2);
                        boolean z6 = flVar2.d;
                        ArrayList arrayList3 = flVar2.a;
                        if (z6) {
                            for (int size3 = arrayList3.size() - 1; size3 >= 0; size3 += -1) {
                                sb.insert(lastIndexOf2, ((String) arrayList3.get(size3)) + "\n");
                            }
                        }
                    }
                    tL_userContact_old2.restriction_reason.clear();
                    TLRPC.RestrictionReason restrictionReason = new TLRPC.RestrictionReason();
                    restrictionReason.text = sb.toString();
                    restrictionReason.reason = "";
                    restrictionReason.platform = "";
                    tL_userContact_old2.restriction_reason.add(restrictionReason);
                } else {
                    i9 = 1;
                }
                boolean z7 = eVar4 instanceof cv1;
                if (z7) {
                    cv1 cv1Var = (cv1) eVar4;
                    if (cv1Var.W7()) {
                        ij.J(p98Var.getContext(), cv1Var.a(), new f98(p98Var), kqbVar);
                        return;
                    }
                }
                if (z7) {
                    j = ((cv1) eVar4).a();
                } else {
                    j = 0;
                }
                ij.X(p98Var.a, j, i9, new sj7(p98Var, (byte) 14));
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                gv5 gv5Var = (gv5) this.c;
                Drawable[] drawableArr = PhotoViewer.d9;
                if (photoViewer.S4 != null) {
                    gv5Var.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof cv1) {
                        ((cv1) eVar5).Y9(photoViewer.S4, false, true);
                    }
                    n01.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, ce7.s1(photoViewer.U).l4.I2.f, false, false);
                    return;
                }
                return;
            case 22:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                Activity activity = (Activity) this.c;
                Drawable[] drawableArr2 = PhotoViewer.d9;
                if (!photoViewer2.K0() && !photoViewer2.r) {
                    int i30 = photoViewer2.O4;
                    if (i30 >= 0 && i30 < photoViewer2.f7.size()) {
                        Object obj2 = photoViewer2.f7.get(photoViewer2.O4);
                        if (obj2 instanceof rp6) {
                            rp6 rp6Var = (rp6) obj2;
                            if (!rp6Var.b || rp6Var.d()) {
                                rp6Var.z = Boolean.valueOf(!rp6Var.c());
                                photoViewer2.k1.setPhotoState(rp6Var.c());
                                boolean c3 = rp6Var.c();
                                jh5 jh5Var = photoViewer2.l1;
                                if (jh5Var != null) {
                                    jh5Var.f(true);
                                    photoViewer2.l1 = null;
                                }
                                if (photoViewer2.F != null) {
                                    photoViewer2.l1 = new jh5(photoViewer2.F, 3);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                                    if (c3) {
                                        i10 = 2131746980;
                                    } else {
                                        i10 = 2131746979;
                                    }
                                    SpannableStringBuilder append = spannableStringBuilder2.append((CharSequence) sc6.M0(i10, null));
                                    if (c3) {
                                        i11 = 2131231874;
                                    } else {
                                        i11 = 2131231876;
                                    }
                                    append.setSpan(new fn2(i11, 0), 0, 1, 33);
                                    photoViewer2.l1.u(append);
                                    photoViewer2.f0.addView(photoViewer2.l1, que.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                                    photoViewer2.l1.setTranslationY(photoViewer2.Q0.getTranslationY());
                                    photoViewer2.l1.p(0.0f, (photoViewer2.k1.getWidth() / 2.0f) + photoViewer2.k1.getX() + photoViewer2.I0.getX());
                                    jh5 jh5Var2 = photoViewer2.l1;
                                    jh5Var2.r0 = new tg(jh5Var2, (byte) 6);
                                    jh5Var2.d = 3500L;
                                    jh5Var2.w();
                                }
                                kha.d1 = rp6Var.c();
                                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", kha.d1).apply();
                                return;
                            }
                        }
                    }
                    if (photoViewer2.k1.getTag() == null) {
                        if (photoViewer2.p8) {
                            b0c b0cVar = photoViewer2.n1;
                            b0c b0cVar2 = b0cVar;
                            if (b0cVar == null) {
                                ?? r32 = photoViewer2.f0;
                                ?? textView2 = new TextView(activity);
                                textView2.d = new ibb(textView2, (byte) 28);
                                textView2.setBackgroundDrawable(pqb.b0(gl.M(3.0f), -871296751));
                                textView2.setTextColor(-1);
                                textView2.setTextSize(1, 14.0f);
                                textView2.setPadding(gl.M(8.0f), gl.M(7.0f), gl.M(8.0f), gl.M(7.0f));
                                textView2.setGravity(16);
                                r32.addView(textView2, que.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                                textView2.setVisibility(8);
                                photoViewer2.n1 = textView2;
                                b0cVar2 = textView2;
                            }
                            b0cVar2.setText(sc6.M0(2131743230, "VideoQualityIsTooLow"));
                            b0c b0cVar3 = photoViewer2.n1;
                            zgc zgcVar = photoViewer2.k1;
                            ibb ibbVar = b0cVar3.d;
                            if (zgcVar != null) {
                                b0cVar3.a = zgcVar;
                                b0cVar3.a();
                                b0cVar3.c = true;
                                gl.r(ibbVar);
                                gl.e3(ibbVar, 2000L);
                                ViewPropertyAnimator viewPropertyAnimator = b0cVar3.b;
                                if (viewPropertyAnimator != null) {
                                    viewPropertyAnimator.setListener(null);
                                    b0cVar3.b.cancel();
                                    b0cVar3.b = null;
                                }
                                if (b0cVar3.getVisibility() != 0) {
                                    b0cVar3.setAlpha(0.0f);
                                    b0cVar3.setVisibility(0);
                                    ViewPropertyAnimator listener = b0cVar3.animate().setDuration(300L).alpha(1.0f).setListener(null);
                                    b0cVar3.b = listener;
                                    listener.start();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    photoViewer2.h2(true);
                    photoViewer2.x1(1);
                    return;
                }
                return;
            case 23:
                g72.f0((cv1) this.c, 41026, new sj7((zi8) this.b, (byte) 15), null);
                return;
            case 24:
                ((gv5) this.b).N((gv5) this.c);
                return;
            case 25:
                a(view);
                return;
            case 26:
                b(view);
                return;
            case 27:
                c(view);
                return;
            case 28:
                d(view);
                return;
            default:
                hz8 hz8Var = (hz8) this.b;
                d44 d44Var = (d44) this.c;
                if (hz8Var.K.getTag() == null) {
                    int max = (int) Math.max(1.0f, hz8Var.getValue());
                    yd6 yd6Var2 = (yd6) d44Var.b;
                    TLRPC.User user = (TLRPC.User) d44Var.c;
                    if (yd6Var2.getLocationController().h(yd6Var2.m0) == null) {
                        AlertDialog$Builder alertDialog$Builder8 = new AlertDialog$Builder(yd6Var2.getParentActivity());
                        alertDialog$Builder8.a.S = sc6.M0(2131745173, null);
                        alertDialog$Builder8.a.U = sc6.M0(2131745174, null);
                        alertDialog$Builder8.j(sc6.M0(2131745175, null), new af(yd6Var2, user, max, (byte) 8));
                        alertDialog$Builder8.g(sc6.M0(2131752562, null), null);
                        yd6Var2.showDialog(alertDialog$Builder8.a);
                    } else {
                        yd6Var2.O.M = true;
                        yd6Var2.c.setImageResource(2131232219);
                        yd6Var2.p0().k(0L, 24, Integer.valueOf(max), user, null, null);
                        yd6Var2.getLocationController().o(max, yd6Var2.m0, true);
                        z3 = true;
                    }
                    if (z3) {
                        hz8Var.a();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
