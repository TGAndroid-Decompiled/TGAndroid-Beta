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
public final class xy5 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public xy5(Object obj, Object obj2, byte b) {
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
        privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new cs8(privacySettingsActivity, hdVar, setaccountttl, (byte) 1));
    }

    private final void b(View view) {
        rs8 rs8Var = (rs8) this.b;
        r69 r69Var = (r69) this.c;
        boolean z = rs8Var.w;
        rs8Var.w = !z;
        if (!z) {
            r69Var.H(36);
            r69Var.K(69);
        } else {
            r69Var.H(69);
            r69Var.K(99);
        }
        r69Var.start();
    }

    private final void c(View view) {
        RectF rectF = ProfileActivity.Z6;
        h31.e();
        y01.u(((ProfileActivity) this.b).getParentActivity(), ((TL_fragment.TL_collectibleInfo) this.c).url);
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
        te2 te2Var = new te2(j, j2, null, tL_chatBannedRights2, tL_chatBannedRights, "", 1, true, false, null);
        te2Var.Y0 = new yu8(profileActivity, chat, te2Var);
        profileActivity.presentFragment(te2Var);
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
        TLRPC.TL_auth_sentCode tL_auth_sentCode;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Integer num;
        sa8 sa8Var;
        StringBuilder sb;
        int i8;
        long j;
        int i9;
        int i10;
        int i11 = 8;
        boolean z3 = false;
        int i12 = 1;
        switch (this.a) {
            case 0:
                ez5 ez5Var = (ez5) this.b;
                cz5 cz5Var = (cz5) this.c;
                TLRPC.InputPeer j1 = fg7.s1(ez5Var.a).j1(a87.B1(ez5Var.s1));
                if (ez5Var.r1 == 2) {
                    if (ez5Var.s1 != ez5Var.t1) {
                        if (ez5Var.o1.size() > 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cz5Var.a(j1, z, false, false);
                    }
                } else {
                    ez5Var.u1 = j1;
                }
                ez5Var.dismiss();
                return;
            case 1:
                q06 q06Var = (q06) this.b;
                e eVar = (e) this.c;
                q06Var.R.dismiss();
                if (q06Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i13 = q06Var.d0;
                    if (i13 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i13 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    yk3 yk3Var = new yk3(bundle);
                    yk3Var.E2 = new d54(q06Var, yk3Var, (byte) 9);
                    eVar.presentFragment(yk3Var);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putInt("type", q06Var.d0);
                p61 p61Var = new p61(bundle2);
                p61Var.d = q06Var.g0;
                p61Var.Y();
                eVar.presentFragment(p61Var);
                return;
            case 2:
                f26[] f26VarArr = (f26[]) this.c;
                String str = LaunchActivity.C1;
                Integer num2 = (Integer) view.getTag();
                ((se6[]) this.b)[0] = ((f26) view).getCurrentLocale();
                for (int i14 = 0; i14 < 2; i14++) {
                    f26 f26Var = f26VarArr[i14];
                    if (i14 == num2.intValue()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    f26Var.a.a(z2, true);
                }
                return;
            case 3:
                p76 p76Var = (p76) this.b;
                Context context = (Context) this.c;
                e eVar2 = p76Var.B2;
                int i15 = p76Var.Y1;
                if (i15 != 11 && i15 != 34) {
                    if (i15 != 19 && i15 != 32 && !p76Var.e1()) {
                        if (i15 != 18 && i15 != 20 && i15 != 24 && i15 != 25 && i15 != 26 && i15 != 29 && i15 != 22 && i15 != 23 && i15 != 21 && i15 != 27 && i15 != 28 && i15 != 30 && i15 != 35) {
                            if (!bgc.h(p76Var.a).p() && !fg7.s1(p76Var.a).M3() && !p76Var.E2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, p76.g1(i15)));
                                    p76Var.dismiss();
                                    return;
                                }
                                return;
                            }
                            p76Var.dismiss();
                            return;
                        }
                        gl.g(p76Var.W0());
                        p76Var.dismiss();
                        return;
                    }
                    kh1 kh1Var = p76Var.T1;
                    if (kh1Var.b) {
                        if (bgc.h(p76Var.a).p() && zn0.k()) {
                            jn0.i(p76Var.R1, p76Var);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, p76Var.H0, context);
                        alertDialog$Builder.a.S = ve6.M0(2131746753, null);
                        if (p76Var.d1()) {
                            i = 2131746751;
                        } else {
                            i = 2131746752;
                        }
                        alertDialog$Builder.a.U = gl.T2(ve6.M0(i, null));
                        alertDialog$Builder.j(ve6.M0(2131752109, null), new a76(p76Var, (byte) 0));
                        alertDialog$Builder.g(ve6.M0(2131752562, null), new b95((byte) 20));
                        alertDialog$Builder.o();
                        return;
                    } else if (kh1Var.a) {
                        if (kh1Var.c == 0) {
                            if (kh1Var.e && zn0.k()) {
                                p76Var.W1 = true;
                                p76Var.o2.e0 = false;
                                e eVar3 = p76Var.n1;
                                kh1 kh1Var2 = p76Var.T1;
                                z99 z99Var = new z99(eVar3, kh1Var2.h, kh1Var2.k);
                                z99Var.show();
                                z99Var.G0 = new o1(p76Var, (byte) 25);
                                return;
                            }
                            p76Var.U0();
                            return;
                        }
                        ?? frameLayout = new FrameLayout(p76Var.getContext());
                        ne0 ne0Var = new ne0(p76Var.getContext());
                        ne0Var.setRoundRadius(gl.M(30.0f));
                        frameLayout.addView(ne0Var, uxe.c(60.0f, 60));
                        frameLayout.setClipChildren(false);
                        Paint paint = new Paint(1);
                        paint.setColor(ctb.w0(null, ctb.h5, false));
                        frameLayout.addView(new e76(p76Var.getContext(), paint, p76Var.getContext().getDrawable(2131231132)), uxe.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                        ImageView imageView = new ImageView(p76Var.getContext());
                        imageView.setImageResource(2131232064);
                        aub.s(imageView, ctb.m6, null, PorterDuff.Mode.SRC_ATOP);
                        frameLayout.addView(imageView, uxe.e(24, 24, 17));
                        ne0 ne0Var2 = new ne0(p76Var.getContext());
                        ne0Var2.setRoundRadius(gl.M(30.0f));
                        frameLayout.addView(ne0Var2, uxe.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                        ?? frameLayout2 = new FrameLayout(p76Var.getContext());
                        frameLayout2.addView(frameLayout, uxe.e(-2, 60, 1));
                        frameLayout2.setClipChildren(false);
                        TextView textView = new TextView(context);
                        textView.setLetterSpacing(0.025f);
                        aub.X(textView, ctb.j5, null);
                        textView.setTextSize(1, 16.0f);
                        frameLayout2.addView(textView, uxe.t(-1, -2, 0, 24, 80, 24, 0));
                        bc0 bc0Var = new bc0((ysb) null);
                        TLRPC.Chat M0 = fg7.s1(p76Var.a).M0(Long.valueOf(-p76Var.T1.c));
                        bc0Var.p(M0);
                        ne0Var.g(M0, bc0Var);
                        bc0 bc0Var2 = new bc0((ysb) null);
                        TLRPC.Chat M02 = fg7.s1(p76Var.a).M0(Long.valueOf(-p76Var.R1));
                        bc0Var2.p(M02);
                        ne0Var2.g(M02, bc0Var2);
                        ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                        alertDialog$Builder2.n(frameLayout2);
                        mm9.q("ReplaceBoostChannelDescription", null, 2131745989, new Object[]{M0.title, M02.title}, textView);
                        alertDialog$Builder2.j(ve6.M0(2131745991, null), new a76(p76Var, (byte) 1));
                        alertDialog$Builder2.g(ve6.M0(2131752562, null), new b95((byte) 21));
                        alertDialog$Builder2.o();
                        return;
                    } else {
                        int i16 = kh1Var.f;
                        if (i16 != 0) {
                            jn0.g(i16);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 4:
                ij.x((Context) this.c, ve6.M0(2131750834, null), ve6.M0(2131745230, null), -1L, new p86((z86) this.b, (byte) 0));
                return;
            case 5:
                z86 z86Var = (z86) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (z86Var.e == null) {
                    w86 w86Var = z86Var.f;
                    if (w86Var.e.h) {
                        int i17 = -z86Var.N;
                        z86Var.N = i17;
                        gl.B3(i17, w86Var, null);
                        return;
                    }
                    zpb zpbVar = (zpb) view;
                    Switch r3 = zpbVar.e;
                    zpbVar.setChecked(!r3.h);
                    x86 x86Var = z86Var.r;
                    if (r3.h) {
                        i11 = 0;
                    }
                    x86Var.setVisibility(i11);
                    gl.r(runnableArr[0]);
                    boolean z4 = r3.h;
                    w86 w86Var2 = z86Var.f;
                    if (z4) {
                        w86Var2.setChecked(false);
                        z86Var.f.setCheckBoxIcon(2131232532);
                        z86Var.h.setText(ve6.M0(2131754186, null));
                        s86 s86Var = new s86(z86Var, (byte) 1);
                        runnableArr[0] = s86Var;
                        gl.e3(s86Var, 60L);
                        return;
                    }
                    w86Var2.setCheckBoxIcon(0);
                    z86Var.h.setText(ve6.M0(2131754187, null));
                    s86 s86Var2 = new s86(z86Var, (byte) 2);
                    runnableArr[0] = s86Var2;
                    gl.d3(s86Var2);
                    return;
                }
                return;
            case 6:
                bg6 bg6Var = (bg6) this.b;
                bg6Var.A0((wf6) this.c);
                vf6 vf6Var = bg6Var.P0;
                if (vf6Var != null) {
                    vf6Var.dismiss();
                    return;
                }
                return;
            case 7:
                li6 li6Var = (li6) this.b;
                Context context2 = (Context) this.c;
                String string = li6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj = new Object();
                    obj.a |= 256;
                    obj.b = indexOf;
                    int i18 = lastIndexOf + 1;
                    obj.c = i18;
                    spannableStringBuilder.setSpan(new vrb(obj, 0), indexOf, i18, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = ve6.M0(2131748474, null);
                SpannableStringBuilder T2 = gl.T2(ve6.M0(2131748478, null));
                int i19 = li6Var.H;
                int i20 = i19 / 86400;
                int i21 = i19 % 86400;
                int i22 = i21 / 3600;
                int i23 = (i21 % 3600) / 60;
                if (i20 == 0 && i22 == 0) {
                    i23 = Math.max(1, i23);
                }
                if (i20 != 0 && i22 != 0) {
                    c = 0;
                    a0 = ve6.a0(null, null, 2131748481, ve6.G(i20, "Days", new Object[0]), ve6.G(i22, "Hours", new Object[0]));
                    c2 = 1;
                } else {
                    c = 0;
                    if (i22 != 0 && i23 != 0) {
                        c2 = 1;
                        a0 = ve6.a0(null, null, 2131748481, ve6.G(i22, "Hours", new Object[0]), ve6.G(i23, "Minutes", new Object[0]));
                    } else {
                        c2 = 1;
                        if (i20 != 0) {
                            a0 = ve6.a0(null, null, 2131748480, ve6.G(i20, "Days", new Object[0]));
                        } else if (i22 != 0) {
                            a0 = ve6.a0(null, null, 2131748480, ve6.G(i20, "Hours", new Object[0]));
                        } else {
                            a0 = ve6.a0(null, null, 2131748480, ve6.G(i23, "Minutes", new Object[0]));
                        }
                    }
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[c2] = a0;
                alertDialog$Builder3.a.U = gl.n0(T2, charSequenceArr);
                alertDialog$Builder3.j(ve6.M0(2131748482, null), new u25(li6Var, (byte) 26));
                alertDialog$Builder3.g(ve6.M0(2131752562, null), null);
                alertDialog$Builder3.o();
                return;
            case 8:
                ti6 ti6Var = (ti6) this.b;
                Context context3 = (Context) this.c;
                yk6 yk6Var = ti6Var.E;
                if (yk6Var.W.getTag() == null) {
                    if (ti6Var.n.has_recovery) {
                        yk6Var.A1(0, true);
                        ConnectionsManager.getInstance(yk6.x0(yk6Var)).sendRequest(new TLRPC.TL_auth_requestPasswordRecovery(), new ri6(ti6Var, (byte) 1), 10);
                        return;
                    }
                    gl.u1(ti6Var.a);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                    alertDialog$Builder4.a.S = ve6.M0(2131745790, null);
                    alertDialog$Builder4.a.U = ve6.M0(2131745792, null);
                    alertDialog$Builder4.j(ve6.M0(2131751998, null), null);
                    alertDialog$Builder4.g(ve6.M0(2131745836, null), new u25(ti6Var, (byte) 27));
                    alertDialog$Builder4.o();
                    return;
                }
                return;
            case 9:
                bk6 bk6Var = (bk6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = bk6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = bk6Var.s0) != null) {
                    bk6Var.v0.p1(bundle3, tL_auth_sentCode, true);
                    return;
                } else if (!bk6Var.g0) {
                    zj6 zj6Var = bk6Var.w;
                    if ((zj6Var == null || zj6Var.getVisibility() == 8) && !bk6Var.l0) {
                        if (bk6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = bk6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = bk6Var.c;
                            tL_auth_reportMissingCode.mnc = "";
                            try {
                                String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                if (!TextUtils.isEmpty(networkOperator)) {
                                    networkOperator.substring(0, 3);
                                    tL_auth_reportMissingCode.mnc = networkOperator.substring(3);
                                }
                                i2 = 1;
                            } catch (Exception e) {
                                i2 = 1;
                                ae4.g(e, true);
                            }
                            bk6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = ve6.M0(2131745790, null);
                            Object[] objArr = new Object[i2];
                            objArr[0] = bk6Var.b;
                            alertDialog$Builder5.a.U = gl.T2(ve6.a0(null, null, 2131751402, objArr));
                            alertDialog$Builder5.h(ve6.M0(2131751403, null), new d54(bk6Var, context4, (byte) 26));
                            alertDialog$Builder5.j(ve6.M0(2131751998, null), null);
                            alertDialog$Builder5.g(ve6.M0(2131751405, null), new qj6(bk6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            return;
                        } else if (bk6Var.v0.W.getTag() == null) {
                            bk6Var.v();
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
                xk6 xk6Var = (xk6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = xk6Var.R;
                if (toast != null) {
                    toast.cancel();
                    xk6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i24 = xk6Var.P;
                if (i24 > 0 && currentTimeMillis - xk6Var.Q > 1500) {
                    i3 = 0;
                    xk6Var.P = 0;
                    i4 = 0;
                } else {
                    i3 = 0;
                    i4 = i24;
                }
                int i25 = i4 + 1;
                xk6Var.P = i25;
                xk6Var.Q = currentTimeMillis;
                if (i25 >= 5) {
                    xk6Var.P = i3;
                    xk6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(xk6Var.getContext());
                    alertDialog$Builder6.a.S = ve6.M0(2131745206, null);
                    if (r11.a) {
                        i5 = 2131751596;
                    } else {
                        i5 = 2131751588;
                    }
                    alertDialog$Builder6.e(new String[]{ve6.M0(i5, null), ve6.M0(2131751570, null)}, new b30(xk6Var, (byte) 2));
                    alertDialog$Builder6.o();
                    return;
                } else if (i25 > 1) {
                    Toast makeText = Toast.makeText(context5, ve6.G(5 - i25, "DebugMenuLoginToast", new Object[0]), 0);
                    xk6Var.R = makeText;
                    makeText.show();
                    return;
                } else {
                    return;
                }
            case 11:
                a87 a87Var = (a87) this.c;
                ja7 ja7Var = ((ha7) this.b).d;
                if (!ja7Var.c0(a87Var)) {
                    ja7Var.getOrCreateStoryViewer().J(ja7Var.getParentActivity(), a87Var.l, lbb.a(ja7Var.f));
                    return;
                }
                return;
            case 12:
                ((gq7) this.b).finishPreviewFragment();
                ((op7) this.c).run();
                return;
            case 13:
                uz0 uz0Var = (uz0) this.c;
                if (!((tw7) this.b).c2) {
                    uz0Var.run();
                    return;
                }
                return;
            case 14:
                wx7 wx7Var = (wx7) this.b;
                shc shcVar = (shc) this.c;
                o51 o51Var = wx7Var.m1;
                if (o51Var.e0 && !o51Var.R) {
                    gl.u1(wx7Var.j1);
                    shcVar.a(Long.valueOf(wx7Var.o1));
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
                    i6 = 144;
                } else {
                    i6 = 128;
                }
                editTextBoldCursor.setInputType(i6 | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                ImageView imageView2 = passcodeActivity.s;
                if (atomicBoolean.get()) {
                    i7 = ctb.l6;
                } else {
                    i7 = ctb.H6;
                }
                aub.s(imageView2, i7, null, PorterDuff.Mode.SRC_ATOP);
                return;
            case 16:
                ((p) this.b).n0(view, (String) this.c);
                return;
            case 17:
                xa8 xa8Var = (xa8) this.b;
                ((ehb) xa8Var.G1).h(new np8(xa8Var.z0.f, 14, false));
                ((yx0) this.c).dismiss();
                return;
            case 18:
                xa8 xa8Var2 = (xa8) this.b;
                ccb ccbVar = (ccb) this.c;
                nhb nhbVar = xa8Var2.z0;
                if (ccbVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    int i26 = (ccbVar.b.longValue() > 0L ? 1 : (ccbVar.b.longValue() == 0L ? 0 : -1));
                    Long l = ccbVar.b;
                    if (i26 >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (ccbVar.e && (num = ccbVar.d) != null) {
                        bundle4.putInt("message_id", num.intValue());
                        nhbVar.L(new ov1(bundle4));
                        return;
                    }
                    nhbVar.L(new ProfileActivity(bundle4, null));
                    return;
                }
                h31 Q = new p31(xa8Var2.S0, xa8Var2.r0).Q(2131624012, 36, ve6.M0(2131744310, null));
                Q.a = 3;
                Q.k(true);
                return;
            case 19:
                xa8 xa8Var3 = ((ra8) this.b).x;
                uz3 alert = ((ucb) this.c).getAlert();
                if (alert != null && (sa8Var = xa8Var3.G1) != null) {
                    ((ehb) sa8Var).h(alert);
                    xa8Var3.j1.a();
                    return;
                }
                return;
            case 20:
                ac8 ac8Var = (ac8) this.b;
                ysb ysbVar = (ysb) this.c;
                ArrayList arrayList = ac8Var.B1;
                ArrayList arrayList2 = ac8Var.C1;
                e eVar4 = ac8Var.o1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = ac8Var.D1;
                if (ac8Var.z1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(ac8Var.getContext());
                    alertDialog$Builder7.a.S = ve6.M0(2131754437, null);
                    alertDialog$Builder7.g(ve6.M0(2131752562, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{ve6.M0(2131751674, null), ve6.M0(2131754368, null)}, new wb8(ac8Var));
                    alertDialog$Builder7.o();
                    return;
                }
                if (!tL_userContact_old2.restriction_reason.isEmpty()) {
                    sb = new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text);
                } else {
                    sb = new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", pw2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                }
                int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf2 >= 0) {
                    tL_userContact_old2.phone = null;
                    int size = arrayList2.size() - 1;
                    while (size >= 0) {
                        fl flVar = (fl) arrayList2.get(size);
                        boolean z5 = flVar.d;
                        int i27 = i12;
                        ?? r4 = flVar.a;
                        if (z5) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = flVar.c(z3);
                            }
                            for (int i28 = z3; i28 < r4.size(); i28++) {
                                sb.insert(lastIndexOf2, ((String) r4.get(i28)) + "\n");
                            }
                        }
                        size--;
                        i12 = i27;
                        z3 = false;
                    }
                    i8 = i12;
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
                    i8 = 1;
                }
                boolean z7 = eVar4 instanceof ov1;
                if (z7) {
                    ov1 ov1Var = (ov1) eVar4;
                    if (ov1Var.V7()) {
                        ij.I(ac8Var.getContext(), ov1Var.a(), new qb8(ac8Var), ysbVar);
                        return;
                    }
                }
                if (z7) {
                    j = ((ov1) eVar4).a();
                } else {
                    j = 0;
                }
                ij.X(ac8Var.a, j, i8, new vl7(ac8Var, (byte) 14));
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                ix5 ix5Var = (ix5) this.c;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (photoViewer.S4 != null) {
                    ix5Var.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof ov1) {
                        ((ov1) eVar5).X9(photoViewer.S4, false, true);
                    }
                    y01.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, fg7.s1(photoViewer.U).l4.J2.f, false, false);
                    return;
                }
                return;
            case 22:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                Activity activity = (Activity) this.c;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (!photoViewer2.K0() && !photoViewer2.r) {
                    int i29 = photoViewer2.O4;
                    if (i29 >= 0 && i29 < photoViewer2.g7.size()) {
                        Object obj2 = photoViewer2.g7.get(photoViewer2.O4);
                        if (obj2 instanceof sr6) {
                            sr6 sr6Var = (sr6) obj2;
                            if (!sr6Var.b || sr6Var.d()) {
                                sr6Var.z = Boolean.valueOf(!sr6Var.c());
                                photoViewer2.k1.setPhotoState(sr6Var.c());
                                boolean c3 = sr6Var.c();
                                lj5 lj5Var = photoViewer2.l1;
                                if (lj5Var != null) {
                                    lj5Var.f(true);
                                    photoViewer2.l1 = null;
                                }
                                if (photoViewer2.F != null) {
                                    photoViewer2.l1 = new lj5(photoViewer2.F, 3);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                                    if (c3) {
                                        i9 = 2131746980;
                                    } else {
                                        i9 = 2131746979;
                                    }
                                    SpannableStringBuilder append = spannableStringBuilder2.append((CharSequence) ve6.M0(i9, null));
                                    if (c3) {
                                        i10 = 2131231874;
                                    } else {
                                        i10 = 2131231876;
                                    }
                                    append.setSpan(new zn2(i10, 0), 0, 1, 33);
                                    photoViewer2.l1.u(append);
                                    photoViewer2.f0.addView(photoViewer2.l1, uxe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                                    photoViewer2.l1.setTranslationY(photoViewer2.Q0.getTranslationY());
                                    photoViewer2.l1.p(0.0f, (photoViewer2.k1.getWidth() / 2.0f) + photoViewer2.k1.getX() + photoViewer2.I0.getX());
                                    lj5 lj5Var2 = photoViewer2.l1;
                                    lj5Var2.r0 = new tg(lj5Var2, (byte) 6);
                                    lj5Var2.d = 3500L;
                                    lj5Var2.w();
                                }
                                vja.d1 = sr6Var.c();
                                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", vja.d1).apply();
                                return;
                            }
                        }
                    }
                    if (photoViewer2.k1.getTag() == null) {
                        if (photoViewer2.q8) {
                            p2c p2cVar = photoViewer2.n1;
                            p2c p2cVar2 = p2cVar;
                            if (p2cVar == null) {
                                ?? r8 = photoViewer2.f0;
                                ?? textView2 = new TextView(activity);
                                textView2.d = new ixb(textView2, (byte) 1);
                                textView2.setBackgroundDrawable(ctb.b0(gl.M(3.0f), -871296751));
                                textView2.setTextColor(-1);
                                textView2.setTextSize(1, 14.0f);
                                textView2.setPadding(gl.M(8.0f), gl.M(7.0f), gl.M(8.0f), gl.M(7.0f));
                                textView2.setGravity(16);
                                r8.addView(textView2, uxe.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                                textView2.setVisibility(8);
                                photoViewer2.n1 = textView2;
                                p2cVar2 = textView2;
                            }
                            p2cVar2.setText(ve6.M0(2131743230, "VideoQualityIsTooLow"));
                            p2c p2cVar3 = photoViewer2.n1;
                            mjc mjcVar = photoViewer2.k1;
                            ixb ixbVar = p2cVar3.d;
                            if (mjcVar != null) {
                                p2cVar3.a = mjcVar;
                                p2cVar3.a();
                                p2cVar3.c = true;
                                gl.r(ixbVar);
                                gl.e3(ixbVar, 2000L);
                                ViewPropertyAnimator viewPropertyAnimator = p2cVar3.b;
                                if (viewPropertyAnimator != null) {
                                    viewPropertyAnimator.setListener(null);
                                    p2cVar3.b.cancel();
                                    p2cVar3.b = null;
                                }
                                if (p2cVar3.getVisibility() != 0) {
                                    p2cVar3.setAlpha(0.0f);
                                    p2cVar3.setVisibility(0);
                                    ViewPropertyAnimator listener = p2cVar3.animate().setDuration(300L).alpha(1.0f).setListener(null);
                                    p2cVar3.b = listener;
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
                b82.u0((ov1) this.c, 41026, new vl7((ml8) this.b, (byte) 15), null);
                return;
            case 24:
                ((ix5) this.b).N((ix5) this.c);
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
                t19 t19Var = (t19) this.b;
                d54 d54Var = (d54) this.c;
                if (t19Var.K.getTag() == null) {
                    int max = (int) Math.max(1.0f, t19Var.getValue());
                    bg6 bg6Var2 = (bg6) d54Var.b;
                    TLRPC.User user = (TLRPC.User) d54Var.c;
                    if (bg6Var2.getLocationController().h(bg6Var2.m0) == null) {
                        AlertDialog$Builder alertDialog$Builder8 = new AlertDialog$Builder(bg6Var2.getParentActivity());
                        alertDialog$Builder8.a.S = ve6.M0(2131745173, null);
                        alertDialog$Builder8.a.U = ve6.M0(2131745174, null);
                        alertDialog$Builder8.j(ve6.M0(2131745175, null), new af(bg6Var2, user, max, (byte) 8));
                        alertDialog$Builder8.g(ve6.M0(2131752562, null), null);
                        bg6Var2.showDialog(alertDialog$Builder8.a);
                    } else {
                        bg6Var2.O.M = true;
                        bg6Var2.c.setImageResource(2131232219);
                        bg6Var2.q0().k(0L, 24, Integer.valueOf(max), user, null, null);
                        bg6Var2.getLocationController().o(max, bg6Var2.m0, true);
                        z3 = true;
                    }
                    if (z3) {
                        t19Var.a();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
