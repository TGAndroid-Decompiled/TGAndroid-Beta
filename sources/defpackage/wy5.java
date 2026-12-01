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
public final class wy5 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public wy5(Object obj, Object obj2, byte b) {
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
        privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new es8(privacySettingsActivity, hdVar, setaccountttl, (byte) 1));
    }

    private final void b(View view) {
        ss8 ss8Var = (ss8) this.b;
        t69 t69Var = (t69) this.c;
        boolean z = ss8Var.w;
        ss8Var.w = !z;
        if (!z) {
            t69Var.H(36);
            t69Var.K(69);
        } else {
            t69Var.H(69);
            t69Var.K(99);
        }
        t69Var.start();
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
        te2Var.Y0 = new zu8(profileActivity, chat, te2Var);
        profileActivity.presentFragment(te2Var);
    }

    @Override
    public final void onClick(View view) {
        boolean z;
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
        ta8 ta8Var;
        StringBuilder sb;
        int i8;
        long j;
        int i9;
        int i10;
        int i11 = 8;
        boolean z2 = false;
        int i12 = 1;
        switch (this.a) {
            case 0:
                dz5 dz5Var = (dz5) this.b;
                bz5 bz5Var = (bz5) this.c;
                TLRPC.InputPeer j1 = fg7.s1(dz5Var.a).j1(z77.B1(dz5Var.s1));
                if (dz5Var.r1 == 2) {
                    if (dz5Var.s1 != dz5Var.t1) {
                        boolean z3 = true;
                        if (dz5Var.o1.size() <= 1) {
                            z3 = false;
                        }
                        bz5Var.a(j1, z3, false, false);
                    }
                } else {
                    dz5Var.u1 = j1;
                }
                dz5Var.dismiss();
                return;
            case 1:
                p06 p06Var = (p06) this.b;
                e eVar = (e) this.c;
                p06Var.R.dismiss();
                if (p06Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i13 = p06Var.d0;
                    if (i13 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i13 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    yk3 yk3Var = new yk3(bundle);
                    yk3Var.E2 = new c54(p06Var, yk3Var, (byte) 9);
                    eVar.presentFragment(yk3Var);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putInt("type", p06Var.d0);
                p61 p61Var = new p61(bundle2);
                p61Var.d = p06Var.g0;
                p61Var.Z();
                eVar.presentFragment(p61Var);
                return;
            case 2:
                e26[] e26VarArr = (e26[]) this.c;
                String str = LaunchActivity.C1;
                Integer num2 = (Integer) view.getTag();
                ((re6[]) this.b)[0] = ((e26) view).getCurrentLocale();
                for (int i14 = 0; i14 < 2; i14++) {
                    e26 e26Var = e26VarArr[i14];
                    if (i14 == num2.intValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    e26Var.a.a(z, true);
                }
                return;
            case 3:
                o76 o76Var = (o76) this.b;
                Context context = (Context) this.c;
                e eVar2 = o76Var.B2;
                int i15 = o76Var.Y1;
                if (i15 != 11 && i15 != 34) {
                    if (i15 != 19 && i15 != 32 && !o76Var.e1()) {
                        if (i15 != 18 && i15 != 20 && i15 != 24 && i15 != 25 && i15 != 26 && i15 != 29 && i15 != 22 && i15 != 23 && i15 != 21 && i15 != 27 && i15 != 28 && i15 != 30 && i15 != 35) {
                            if (!dgc.h(o76Var.a).p() && !fg7.s1(o76Var.a).M3() && !o76Var.E2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, o76.g1(i15)));
                                    o76Var.dismiss();
                                    return;
                                }
                                return;
                            }
                            o76Var.dismiss();
                            return;
                        }
                        gl.g(o76Var.W0());
                        o76Var.dismiss();
                        return;
                    }
                    kh1 kh1Var = o76Var.T1;
                    if (kh1Var.b) {
                        if (dgc.h(o76Var.a).p() && zn0.k()) {
                            jn0.i(o76Var.R1, o76Var);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, o76Var.H0, context);
                        alertDialog$Builder.a.S = ue6.M0(2131746751, null);
                        if (o76Var.d1()) {
                            i = 2131746749;
                        } else {
                            i = 2131746750;
                        }
                        alertDialog$Builder.a.U = gl.T2(ue6.M0(i, null));
                        alertDialog$Builder.j(ue6.M0(2131752109, null), new z66(o76Var, (byte) 0));
                        alertDialog$Builder.g(ue6.M0(2131752562, null), new a95((byte) 20));
                        alertDialog$Builder.o();
                        return;
                    } else if (kh1Var.a) {
                        if (kh1Var.c == 0) {
                            if (kh1Var.e && zn0.k()) {
                                o76Var.W1 = true;
                                o76Var.o2.e0 = false;
                                e eVar3 = o76Var.n1;
                                kh1 kh1Var2 = o76Var.T1;
                                ba9 ba9Var = new ba9(eVar3, kh1Var2.h, kh1Var2.k);
                                ba9Var.show();
                                ba9Var.G0 = new o1(o76Var, (byte) 25);
                                return;
                            }
                            o76Var.U0();
                            return;
                        }
                        ?? frameLayout = new FrameLayout(o76Var.getContext());
                        ne0 ne0Var = new ne0(o76Var.getContext());
                        ne0Var.setRoundRadius(gl.M(30.0f));
                        frameLayout.addView(ne0Var, vxe.c(60.0f, 60));
                        frameLayout.setClipChildren(false);
                        Paint paint = new Paint(1);
                        paint.setColor(etb.w0(null, etb.h5, false));
                        frameLayout.addView(new d76(o76Var.getContext(), paint, o76Var.getContext().getDrawable(2131231132)), vxe.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                        ImageView imageView = new ImageView(o76Var.getContext());
                        imageView.setImageResource(2131232064);
                        cub.s(imageView, etb.m6, null, PorterDuff.Mode.SRC_ATOP);
                        frameLayout.addView(imageView, vxe.e(24, 24, 17));
                        ne0 ne0Var2 = new ne0(o76Var.getContext());
                        ne0Var2.setRoundRadius(gl.M(30.0f));
                        frameLayout.addView(ne0Var2, vxe.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                        ?? frameLayout2 = new FrameLayout(o76Var.getContext());
                        frameLayout2.addView(frameLayout, vxe.e(-2, 60, 1));
                        frameLayout2.setClipChildren(false);
                        TextView textView = new TextView(context);
                        textView.setLetterSpacing(0.025f);
                        cub.X(textView, etb.j5, null);
                        textView.setTextSize(1, 16.0f);
                        frameLayout2.addView(textView, vxe.t(-1, -2, 0, 24, 80, 24, 0));
                        bc0 bc0Var = new bc0((atb) null);
                        TLRPC.Chat M0 = fg7.s1(o76Var.a).M0(Long.valueOf(-o76Var.T1.c));
                        bc0Var.p(M0);
                        ne0Var.g(M0, bc0Var);
                        bc0 bc0Var2 = new bc0((atb) null);
                        TLRPC.Chat M02 = fg7.s1(o76Var.a).M0(Long.valueOf(-o76Var.R1));
                        bc0Var2.p(M02);
                        ne0Var2.g(M02, bc0Var2);
                        ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                        alertDialog$Builder2.n(frameLayout2);
                        nm9.q("ReplaceBoostChannelDescription", null, 2131745987, new Object[]{M0.title, M02.title}, textView);
                        alertDialog$Builder2.j(ue6.M0(2131745989, null), new z66(o76Var, (byte) 1));
                        alertDialog$Builder2.g(ue6.M0(2131752562, null), new a95((byte) 21));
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
                ij.x((Context) this.c, ue6.M0(2131750834, null), ue6.M0(2131745228, null), -1L, new o86((y86) this.b, (byte) 0));
                return;
            case 5:
                y86 y86Var = (y86) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (y86Var.e == null) {
                    v86 v86Var = y86Var.f;
                    if (v86Var.e.h) {
                        int i17 = -y86Var.N;
                        y86Var.N = i17;
                        gl.B3(i17, v86Var, null);
                        return;
                    }
                    bqb bqbVar = (bqb) view;
                    Switch r3 = bqbVar.e;
                    bqbVar.setChecked(!r3.h);
                    w86 w86Var = y86Var.r;
                    if (r3.h) {
                        i11 = 0;
                    }
                    w86Var.setVisibility(i11);
                    gl.r(runnableArr[0]);
                    boolean z4 = r3.h;
                    v86 v86Var2 = y86Var.f;
                    if (z4) {
                        v86Var2.setChecked(false);
                        y86Var.f.setCheckBoxIcon(2131232533);
                        y86Var.h.setText(ue6.M0(2131754186, null));
                        r86 r86Var = new r86(y86Var, (byte) 1);
                        runnableArr[0] = r86Var;
                        gl.e3(r86Var, 60L);
                        return;
                    }
                    v86Var2.setCheckBoxIcon(0);
                    y86Var.h.setText(ue6.M0(2131754187, null));
                    r86 r86Var2 = new r86(y86Var, (byte) 2);
                    runnableArr[0] = r86Var2;
                    gl.d3(r86Var2);
                    return;
                }
                return;
            case 6:
                ag6 ag6Var = (ag6) this.b;
                ag6Var.B0((vf6) this.c);
                uf6 uf6Var = ag6Var.P0;
                if (uf6Var != null) {
                    uf6Var.dismiss();
                    return;
                }
                return;
            case 7:
                ki6 ki6Var = (ki6) this.b;
                Context context2 = (Context) this.c;
                String string = ki6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj = new Object();
                    obj.a |= 256;
                    obj.b = indexOf;
                    int i18 = lastIndexOf + 1;
                    obj.c = i18;
                    spannableStringBuilder.setSpan(new xrb(obj, 0), indexOf, i18, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = ue6.M0(2131748474, null);
                SpannableStringBuilder T2 = gl.T2(ue6.M0(2131748478, null));
                int i19 = ki6Var.H;
                int i20 = i19 / 86400;
                int i21 = i19 % 86400;
                int i22 = i21 / 3600;
                int i23 = (i21 % 3600) / 60;
                if (i20 == 0 && i22 == 0) {
                    i23 = Math.max(1, i23);
                }
                if (i20 != 0 && i22 != 0) {
                    c = 0;
                    a0 = ue6.a0(null, null, 2131748481, ue6.G(i20, "Days", new Object[0]), ue6.G(i22, "Hours", new Object[0]));
                    c2 = 1;
                } else {
                    c = 0;
                    if (i22 != 0 && i23 != 0) {
                        c2 = 1;
                        a0 = ue6.a0(null, null, 2131748481, ue6.G(i22, "Hours", new Object[0]), ue6.G(i23, "Minutes", new Object[0]));
                    } else {
                        c2 = 1;
                        if (i20 != 0) {
                            a0 = ue6.a0(null, null, 2131748480, ue6.G(i20, "Days", new Object[0]));
                        } else if (i22 != 0) {
                            a0 = ue6.a0(null, null, 2131748480, ue6.G(i20, "Hours", new Object[0]));
                        } else {
                            a0 = ue6.a0(null, null, 2131748480, ue6.G(i23, "Minutes", new Object[0]));
                        }
                    }
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[c2] = a0;
                alertDialog$Builder3.a.U = gl.n0(T2, charSequenceArr);
                alertDialog$Builder3.j(ue6.M0(2131748482, null), new t25(ki6Var, (byte) 26));
                alertDialog$Builder3.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder3.o();
                return;
            case 8:
                si6 si6Var = (si6) this.b;
                Context context3 = (Context) this.c;
                xk6 xk6Var = si6Var.E;
                if (xk6Var.W.getTag() == null) {
                    if (si6Var.n.has_recovery) {
                        xk6Var.B1(0, true);
                        ConnectionsManager.getInstance(xk6.y0(xk6Var)).sendRequest(new TLRPC.TL_auth_requestPasswordRecovery(), new qi6(si6Var, (byte) 1), 10);
                        return;
                    }
                    gl.u1(si6Var.a);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                    alertDialog$Builder4.a.S = ue6.M0(2131745788, null);
                    alertDialog$Builder4.a.U = ue6.M0(2131745790, null);
                    alertDialog$Builder4.j(ue6.M0(2131751998, null), null);
                    alertDialog$Builder4.g(ue6.M0(2131745834, null), new t25(si6Var, (byte) 27));
                    alertDialog$Builder4.o();
                    return;
                }
                return;
            case 9:
                ak6 ak6Var = (ak6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = ak6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = ak6Var.s0) != null) {
                    ak6Var.v0.q1(bundle3, tL_auth_sentCode, true);
                    return;
                } else if (!ak6Var.g0) {
                    yj6 yj6Var = ak6Var.w;
                    if ((yj6Var == null || yj6Var.getVisibility() == 8) && !ak6Var.l0) {
                        if (ak6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = ak6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = ak6Var.c;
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
                                zd4.g(e, true);
                            }
                            ak6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = ue6.M0(2131745788, null);
                            Object[] objArr = new Object[i2];
                            objArr[0] = ak6Var.b;
                            alertDialog$Builder5.a.U = gl.T2(ue6.a0(null, null, 2131751402, objArr));
                            alertDialog$Builder5.h(ue6.M0(2131751403, null), new c54(ak6Var, context4, (byte) 26));
                            alertDialog$Builder5.j(ue6.M0(2131751998, null), null);
                            alertDialog$Builder5.g(ue6.M0(2131751405, null), new pj6(ak6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            return;
                        } else if (ak6Var.v0.W.getTag() == null) {
                            ak6Var.v();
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
                wk6 wk6Var = (wk6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = wk6Var.R;
                if (toast != null) {
                    toast.cancel();
                    wk6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i24 = wk6Var.P;
                if (i24 > 0 && currentTimeMillis - wk6Var.Q > 1500) {
                    i3 = 0;
                    wk6Var.P = 0;
                    i4 = 0;
                } else {
                    i3 = 0;
                    i4 = i24;
                }
                int i25 = i4 + 1;
                wk6Var.P = i25;
                wk6Var.Q = currentTimeMillis;
                if (i25 >= 5) {
                    wk6Var.P = i3;
                    wk6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(wk6Var.getContext());
                    alertDialog$Builder6.a.S = ue6.M0(2131745204, null);
                    if (r11.a) {
                        i5 = 2131751596;
                    } else {
                        i5 = 2131751588;
                    }
                    alertDialog$Builder6.e(new String[]{ue6.M0(i5, null), ue6.M0(2131751570, null)}, new b30(wk6Var, (byte) 2));
                    alertDialog$Builder6.o();
                    return;
                } else if (i25 > 1) {
                    Toast makeText = Toast.makeText(context5, ue6.G(5 - i25, "DebugMenuLoginToast", new Object[0]), 0);
                    wk6Var.R = makeText;
                    makeText.show();
                    return;
                } else {
                    return;
                }
            case 11:
                z77 z77Var = (z77) this.c;
                ia7 ia7Var = ((ga7) this.b).d;
                if (!ia7Var.d0(z77Var)) {
                    ia7Var.getOrCreateStoryViewer().J(ia7Var.getParentActivity(), z77Var.l, mbb.a(ia7Var.f));
                    return;
                }
                return;
            case 12:
                ((hq7) this.b).finishPreviewFragment();
                ((qp7) this.c).run();
                return;
            case 13:
                uz0 uz0Var = (uz0) this.c;
                if (!((uw7) this.b).c2) {
                    uz0Var.run();
                    return;
                }
                return;
            case 14:
                xx7 xx7Var = (xx7) this.b;
                vhc vhcVar = (vhc) this.c;
                o51 o51Var = xx7Var.m1;
                if (o51Var.e0 && !o51Var.R) {
                    gl.u1(xx7Var.j1);
                    vhcVar.a(Long.valueOf(xx7Var.o1));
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
                    i7 = etb.l6;
                } else {
                    i7 = etb.H6;
                }
                cub.s(imageView2, i7, null, PorterDuff.Mode.SRC_ATOP);
                return;
            case 16:
                ((p) this.b).o0(view, (String) this.c);
                return;
            case 17:
                ya8 ya8Var = (ya8) this.b;
                ((fhb) ya8Var.G1).h(new op8(ya8Var.z0.f, 14, false));
                ((yx0) this.c).dismiss();
                return;
            case 18:
                ya8 ya8Var2 = (ya8) this.b;
                dcb dcbVar = (dcb) this.c;
                ohb ohbVar = ya8Var2.z0;
                if (dcbVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    int i26 = (dcbVar.b.longValue() > 0L ? 1 : (dcbVar.b.longValue() == 0L ? 0 : -1));
                    Long l = dcbVar.b;
                    if (i26 >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (dcbVar.e && (num = dcbVar.d) != null) {
                        bundle4.putInt("message_id", num.intValue());
                        ohbVar.L(new ov1(bundle4));
                        return;
                    }
                    ohbVar.L(new ProfileActivity(bundle4, null));
                    return;
                }
                h31 Q = new p31(ya8Var2.S0, ya8Var2.r0).Q(2131624012, 36, ue6.M0(2131744308, null));
                Q.a = 3;
                Q.k(true);
                return;
            case 19:
                ya8 ya8Var3 = ((sa8) this.b).x;
                tz3 alert = ((vcb) this.c).getAlert();
                if (alert != null && (ta8Var = ya8Var3.G1) != null) {
                    ((fhb) ta8Var).h(alert);
                    ya8Var3.j1.a();
                    return;
                }
                return;
            case 20:
                bc8 bc8Var = (bc8) this.b;
                atb atbVar = (atb) this.c;
                ArrayList arrayList = bc8Var.B1;
                ArrayList arrayList2 = bc8Var.C1;
                e eVar4 = bc8Var.o1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = bc8Var.D1;
                if (bc8Var.z1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(bc8Var.getContext());
                    alertDialog$Builder7.a.S = ue6.M0(2131754437, null);
                    alertDialog$Builder7.g(ue6.M0(2131752562, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{ue6.M0(2131751674, null), ue6.M0(2131754368, null)}, new xb8(bc8Var));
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
                        ?? r15 = flVar.a;
                        if (z5) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = flVar.c(z2);
                            }
                            for (int i28 = z2; i28 < r15.size(); i28++) {
                                sb.insert(lastIndexOf2, ((String) r15.get(i28)) + "\n");
                            }
                        }
                        size--;
                        i12 = i27;
                        z2 = false;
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
                    if (ov1Var.W7()) {
                        ij.I(bc8Var.getContext(), ov1Var.a(), new rb8(bc8Var), atbVar);
                        return;
                    }
                }
                if (z7) {
                    j = ((ov1) eVar4).a();
                } else {
                    j = 0;
                }
                ij.X(bc8Var.a, j, i8, new vl7(bc8Var, (byte) 14));
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                hx5 hx5Var = (hx5) this.c;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (photoViewer.S4 != null) {
                    hx5Var.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof ov1) {
                        ((ov1) eVar5).Y9(photoViewer.S4, false, true);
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
                        if (obj2 instanceof rr6) {
                            rr6 rr6Var = (rr6) obj2;
                            if (!rr6Var.b || rr6Var.d()) {
                                rr6Var.z = Boolean.valueOf(!rr6Var.c());
                                photoViewer2.k1.setPhotoState(rr6Var.c());
                                boolean c3 = rr6Var.c();
                                kj5 kj5Var = photoViewer2.l1;
                                if (kj5Var != null) {
                                    kj5Var.f(true);
                                    photoViewer2.l1 = null;
                                }
                                if (photoViewer2.F != null) {
                                    photoViewer2.l1 = new kj5(photoViewer2.F, 3);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                                    if (c3) {
                                        i9 = 2131746978;
                                    } else {
                                        i9 = 2131746977;
                                    }
                                    SpannableStringBuilder append = spannableStringBuilder2.append((CharSequence) ue6.M0(i9, null));
                                    if (c3) {
                                        i10 = 2131231874;
                                    } else {
                                        i10 = 2131231876;
                                    }
                                    append.setSpan(new zn2(i10, 0), 0, 1, 33);
                                    photoViewer2.l1.u(append);
                                    photoViewer2.f0.addView(photoViewer2.l1, vxe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                                    photoViewer2.l1.setTranslationY(photoViewer2.Q0.getTranslationY());
                                    photoViewer2.l1.p(0.0f, (photoViewer2.k1.getWidth() / 2.0f) + photoViewer2.k1.getX() + photoViewer2.I0.getX());
                                    kj5 kj5Var2 = photoViewer2.l1;
                                    kj5Var2.r0 = new tg(kj5Var2, (byte) 6);
                                    kj5Var2.d = 3500L;
                                    kj5Var2.w();
                                }
                                wja.d1 = rr6Var.c();
                                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", wja.d1).apply();
                                return;
                            }
                        }
                    }
                    if (photoViewer2.k1.getTag() == null) {
                        if (photoViewer2.q8) {
                            r2c r2cVar = photoViewer2.n1;
                            r2c r2cVar2 = r2cVar;
                            if (r2cVar == null) {
                                ?? r7 = photoViewer2.f0;
                                ?? textView2 = new TextView(activity);
                                textView2.d = new hxb(textView2, (byte) 3);
                                textView2.setBackgroundDrawable(etb.b0(gl.M(3.0f), -871296751));
                                textView2.setTextColor(-1);
                                textView2.setTextSize(1, 14.0f);
                                textView2.setPadding(gl.M(8.0f), gl.M(7.0f), gl.M(8.0f), gl.M(7.0f));
                                textView2.setGravity(16);
                                r7.addView(textView2, vxe.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                                textView2.setVisibility(8);
                                photoViewer2.n1 = textView2;
                                r2cVar2 = textView2;
                            }
                            r2cVar2.setText(ue6.M0(2131743228, "VideoQualityIsTooLow"));
                            r2c r2cVar3 = photoViewer2.n1;
                            pjc pjcVar = photoViewer2.k1;
                            hxb hxbVar = r2cVar3.d;
                            if (pjcVar != null) {
                                r2cVar3.a = pjcVar;
                                r2cVar3.a();
                                r2cVar3.c = true;
                                gl.r(hxbVar);
                                gl.e3(hxbVar, 2000L);
                                ViewPropertyAnimator viewPropertyAnimator = r2cVar3.b;
                                if (viewPropertyAnimator != null) {
                                    viewPropertyAnimator.setListener(null);
                                    r2cVar3.b.cancel();
                                    r2cVar3.b = null;
                                }
                                if (r2cVar3.getVisibility() != 0) {
                                    r2cVar3.setAlpha(0.0f);
                                    r2cVar3.setVisibility(0);
                                    ViewPropertyAnimator listener = r2cVar3.animate().setDuration(300L).alpha(1.0f).setListener(null);
                                    r2cVar3.b = listener;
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
                b82.u0((ov1) this.c, 41026, new vl7((nl8) this.b, (byte) 15), null);
                return;
            case 24:
                ((hx5) this.b).N((hx5) this.c);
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
                u19 u19Var = (u19) this.b;
                c54 c54Var = (c54) this.c;
                if (u19Var.K.getTag() == null) {
                    int max = (int) Math.max(1.0f, u19Var.getValue());
                    ag6 ag6Var2 = (ag6) c54Var.b;
                    TLRPC.User user = (TLRPC.User) c54Var.c;
                    if (ag6Var2.getLocationController().h(ag6Var2.m0) == null) {
                        AlertDialog$Builder alertDialog$Builder8 = new AlertDialog$Builder(ag6Var2.getParentActivity());
                        alertDialog$Builder8.a.S = ue6.M0(2131745171, null);
                        alertDialog$Builder8.a.U = ue6.M0(2131745172, null);
                        alertDialog$Builder8.j(ue6.M0(2131745173, null), new af(ag6Var2, user, max, (byte) 8));
                        alertDialog$Builder8.g(ue6.M0(2131752562, null), null);
                        ag6Var2.showDialog(alertDialog$Builder8.a);
                    } else {
                        ag6Var2.O.M = true;
                        ag6Var2.c.setImageResource(2131232219);
                        ag6Var2.r0().k(0L, 24, Integer.valueOf(max), user, null, null);
                        ag6Var2.getLocationController().o(max, ag6Var2.m0, true);
                        z2 = true;
                    }
                    if (z2) {
                        u19Var.a();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
