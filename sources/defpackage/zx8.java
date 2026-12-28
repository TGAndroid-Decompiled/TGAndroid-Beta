package defpackage;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
public final class zx8 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public zx8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        Object[] objArr;
        String str;
        l8a l8aVar;
        lj ljVar;
        i75 i75Var;
        dmc dmcVar;
        int i;
        jbb j;
        i75 i75Var2 = null;
        CharSequence charSequence = null;
        r13 = null;
        cza czaVar = null;
        boolean z = false;
        switch (this.a) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                n41.e();
                e21.u(((ProfileActivity) this.b).getParentActivity(), ((j8d) this.c).url);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                tub tubVar = (tub) this.c;
                RectF rectF2 = ProfileActivity.o7;
                long j2 = profileActivity.h1;
                long j3 = profileActivity.H1;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = tubVar.default_banned_rights;
                TLRPC.ChannelParticipant channelParticipant = profileActivity.K2;
                if (channelParticipant != null) {
                    tL_chatBannedRights = channelParticipant.banned_rights;
                } else {
                    tL_chatBannedRights = null;
                }
                lf2 lf2Var = new lf2(j2, j3, null, tL_chatBannedRights2, tL_chatBannedRights, "", 1, true, false, null);
                lf2Var.b1 = new xy8(profileActivity, tubVar, lf2Var);
                profileActivity.presentFragment(lf2Var);
                return;
            case 2:
                q59 q59Var = (q59) this.b;
                ix3 ix3Var = (ix3) this.c;
                if (q59Var.N.getTag() == null) {
                    int max = (int) Math.max(1.0f, q59Var.getValue());
                    qj6 qj6Var = (qj6) ix3Var.b;
                    qzc qzcVar = (qzc) ix3Var.c;
                    if (qj6Var.getLocationController().h(qj6Var.p0) == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qj6Var.getParentActivity());
                        alertDialog$Builder.a.V = ki6.M0(2131745009, null);
                        alertDialog$Builder.a.X = ki6.M0(2131745010, null);
                        alertDialog$Builder.j(ki6.M0(2131745011, null), new tg(qj6Var, qzcVar, max, (byte) 8));
                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                        qj6Var.showDialog(alertDialog$Builder.a);
                        objArr = null;
                    } else {
                        qj6Var.R.P = true;
                        qj6Var.c.setImageResource(2131232226);
                        qj6Var.z0().k(0L, 24, Integer.valueOf(max), qzcVar, null, null);
                        qj6Var.getLocationController().o(max, qj6Var.p0, true);
                        objArr = 1;
                    }
                    if (objArr != null) {
                        q59Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                d69 d69Var = (d69) this.b;
                Context context = (Context) this.c;
                StringBuilder sb = new StringBuilder();
                String obj = d69Var.a[0].getText().toString();
                String obj2 = d69Var.a[3].getText().toString();
                String obj3 = d69Var.a[2].getText().toString();
                String obj4 = d69Var.a[1].getText().toString();
                String obj5 = d69Var.a[4].getText().toString();
                try {
                    if (d69Var.w == 3) {
                        hd6 a = y59.a();
                        a.o(d69Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        a.f = obj5;
                        d69Var.j0(context, a.c().e());
                        return;
                    }
                    if (!TextUtils.isEmpty(obj)) {
                        sb.append("server=");
                        sb.append(URLEncoder.encode(obj, "UTF-8"));
                    }
                    if (!TextUtils.isEmpty(obj4)) {
                        if (sb.length() != 0) {
                            sb.append("&");
                        }
                        sb.append("port=");
                        sb.append(URLEncoder.encode(obj4, "UTF-8"));
                    }
                    if (d69Var.w == 2) {
                        str = "https://t.me/proxy?";
                        if (sb.length() != 0) {
                            sb.append("&");
                        }
                        sb.append("secret=");
                        sb.append(URLEncoder.encode(obj5, "UTF-8"));
                    } else {
                        str = "https://t.me/socks?";
                        if (!TextUtils.isEmpty(obj3)) {
                            if (sb.length() != 0) {
                                sb.append("&");
                            }
                            sb.append("user=");
                            sb.append(URLEncoder.encode(obj3, "UTF-8"));
                        }
                        if (!TextUtils.isEmpty(obj2)) {
                            if (sb.length() != 0) {
                                sb.append("&");
                            }
                            sb.append("pass=");
                            sb.append(URLEncoder.encode(obj2, "UTF-8"));
                        }
                    }
                    if (sb.length() != 0) {
                        d69Var.j0(context, str.concat(sb.toString()));
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 4:
                z69 z69Var = (z69) this.b;
                Context context2 = (Context) this.c;
                Uri D0 = nm.D0(z69Var.k1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (D0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", D0);
                    try {
                        nm.X(context2).startActivityForResult(Intent.createChooser(intent, z69Var.n0.getText()), 500);
                        return;
                    } catch (ActivityNotFoundException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                return;
            case 5:
                Intent intent2 = new Intent("android.intent.action.SEND");
                intent2.setType("text/plain");
                intent2.putExtra("android.intent.extra.TEXT", (String) this.b);
                Intent createChooser = Intent.createChooser(intent2, ki6.M0(2131745014, null));
                createChooser.setFlags(268435456);
                ((Context) this.c).startActivity(createChooser);
                return;
            case 6:
                sd9 sd9Var = (sd9) this.b;
                tub tubVar2 = (tub) this.c;
                ArrayList arrayList = sd9Var.R1;
                if (!arrayList.isEmpty()) {
                    u85 u85Var = sd9Var.U1;
                    if (!u85Var.U) {
                        u85Var.setLoading(true);
                        ArrayList arrayList2 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj6 = arrayList.get(i2);
                            i2++;
                            ngc ngcVar = (ngc) obj6;
                            arrayList2.add(Integer.valueOf(ngcVar.slot));
                            hashSet.add(Long.valueOf(fj3.n(ngcVar.peer)));
                        }
                        mp0.a(tubVar2.id, arrayList2, new bw0(sd9Var, tubVar2, arrayList2, hashSet, (byte) 18), new gb7(sd9Var, (byte) 28));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                nl9 nl9Var = (nl9) this.b;
                ml9 ml9Var = (ml9) this.c;
                g16 I = g16.I(nl9Var.c, nl9Var.K0, nl9Var.U1);
                I.b(2131231903, ki6.M0(2131745700, null), new hl9(ml9Var, (byte) 3), false);
                I.b(2131231901, ki6.M0(2131745704, null), new hl9(ml9Var, (byte) 4), false);
                I.b(2131231902, ki6.M0(2131745702, null), new hl9(ml9Var, (byte) 5), false);
                I.t = false;
                I.q0 = true;
                I.d0(0.0f, nm.M(-8.0f));
                I.c0();
                return;
            case 8:
                ((xo9) this.b).s0((Context) this.c, view);
                return;
            case 9:
                l8a l8aVar2 = (l8a) this.b;
                Context context3 = (Context) this.c;
                if (l8aVar2.x == null) {
                    boolean[] zArr = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    dx9 dx9Var = new dx9(l8aVar2, zArr, (byte) 6);
                    Pattern pattern = qk.a;
                    if (context3 == null) {
                        l8aVar = l8aVar2;
                    } else {
                        int v0 = aje.v0(null, aje.d5, false);
                        int v02 = aje.v0(null, aje.b5, false);
                        aje.v0(null, aje.sj, false);
                        aje.v0(null, aje.wj, false);
                        aje.v0(null, aje.y8, false);
                        aje.v0(null, aje.A8, false);
                        aje.v0(null, aje.c6, false);
                        int v03 = aje.v0(null, aje.Bi, false);
                        int v04 = aje.v0(null, aje.xi, false);
                        int v05 = aje.v0(null, aje.zi, false);
                        i75 i75Var3 = new i75(context3, (wie) null);
                        ((dz0) i75Var3.b).x0 = false;
                        wy7 wy7Var = new wy7(context3, null);
                        wy7Var.setTextColor(v0);
                        wy7Var.setTextOffset(nm.M(10.0f));
                        wy7Var.setItemCount(5);
                        wy7 wy7Var2 = new wy7(context3, null);
                        wy7Var2.setItemCount(5);
                        wy7Var2.setTextColor(v0);
                        wy7Var2.setTextOffset(-nm.M(10.0f));
                        wy7 wy7Var3 = new wy7(context3, null);
                        wy7Var3.setItemCount(5);
                        wy7Var3.setTextColor(v0);
                        wy7Var3.setTextOffset(-nm.M(34.0f));
                        lj ljVar2 = new lj(context3, wy7Var, wy7Var2, wy7Var3, (byte) 4);
                        ljVar2.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context3);
                        ljVar2.addView(frameLayout, nqh.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context3);
                        textView.setText(ki6.M0(2131745082, null));
                        textView.setTextColor(v0);
                        du2.t(textView, 1, 20.0f);
                        frameLayout.addView(textView, nqh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new q8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context3);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        ljVar2.addView(linearLayout, nqh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        yb ybVar = new yb(context3, (byte) 8);
                        linearLayout.addView(wy7Var, nqh.l(0.5f, 0, 270));
                        wy7Var.setMinValue(0);
                        wy7Var.setMaxValue(365);
                        wy7Var.setWrapSelectorWheel(false);
                        wy7Var.setFormatter(new sh((byte) 5));
                        ag agVar = new ag(wy7Var, wy7Var2, wy7Var3, (byte) 2);
                        wy7Var.setOnValueChangedListener(agVar);
                        wy7Var2.setMinValue(0);
                        wy7Var2.setMaxValue(23);
                        linearLayout.addView(wy7Var2, nqh.l(0.2f, 0, 270));
                        wy7Var2.setFormatter(new sh((byte) 6));
                        wy7Var2.setOnValueChangedListener(agVar);
                        wy7Var3.setMinValue(0);
                        wy7Var3.setMaxValue(59);
                        wy7Var3.setValue(0);
                        wy7Var3.setFormatter(new sh((byte) 7));
                        linearLayout.addView(wy7Var3, nqh.l(0.3f, 0, 270));
                        wy7Var3.setOnValueChangedListener(agVar);
                        if (currentTimeMillis > 0 && currentTimeMillis != 2147483646) {
                            i75Var = i75Var3;
                            long j4 = currentTimeMillis * 1000;
                            l8aVar = l8aVar2;
                            calendar.setTimeInMillis(System.currentTimeMillis());
                            calendar.set(12, 0);
                            calendar.set(13, 0);
                            calendar.set(14, 0);
                            calendar.set(11, 0);
                            ljVar = ljVar2;
                            int timeInMillis = (int) ((j4 - calendar.getTimeInMillis()) / 86400000);
                            calendar.setTimeInMillis(j4);
                            if (timeInMillis >= 0) {
                                wy7Var3.setValue(calendar.get(12));
                                wy7Var2.setValue(calendar.get(11));
                                wy7Var.setValue(timeInMillis);
                            }
                        } else {
                            l8aVar = l8aVar2;
                            ljVar = ljVar2;
                            i75Var = i75Var3;
                        }
                        qk.g(null, null, 0L, 0L, 0, wy7Var, wy7Var2, wy7Var3);
                        ybVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                        ybVar.setGravity(17);
                        ybVar.setTextColor(v03);
                        ybVar.setTextSize(1, 14.0f);
                        ybVar.setTypeface(nm.o());
                        int M = nm.M(8.0f);
                        ybVar.setBackgroundDrawable(aje.h0(M, M, M, M, v04, v05, v05));
                        ybVar.setText(ki6.M0(2131745084, null));
                        ljVar.addView(ybVar, nqh.t(-1, 48, 83, 16, 15, 16, 16));
                        i75 i75Var4 = i75Var;
                        i75Var2 = i75Var4;
                        ybVar.setOnClickListener(new oh(wy7Var, wy7Var2, wy7Var3, calendar, dx9Var, i75Var4, (byte) 1));
                        dz0 dz0Var = (dz0) i75Var2.b;
                        dz0Var.Q = ljVar;
                        dz0Var.show();
                        dz0Var.p0(v02);
                        dz0Var.E(v02);
                    }
                    yg ygVar = new yg(l8aVar, zArr, (byte) 14);
                    dz0 dz0Var2 = (dz0) i75Var2.b;
                    dz0Var2.J0 = ygVar;
                    dz0Var2.show();
                    l8aVar.x = dz0Var2;
                    l8aVar.a(false);
                    return;
                }
                return;
            case 10:
                iaa iaaVar = (iaa) this.b;
                a81 a81Var = (a81) this.c;
                HashSet hashSet2 = iaaVar.T1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = iaaVar.S1.l;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 < size2) {
                                Object obj7 = arrayList4.get(i3);
                                i3++;
                                dmcVar = (dmc) obj7;
                                int i4 = dmcVar.msg_id;
                                if (i4 != 0) {
                                    if (i4 == longValue) {
                                    }
                                }
                                if (dmcVar.saved_id == longValue) {
                                }
                            } else {
                                dmcVar = null;
                            }
                        }
                        if (dmcVar != null) {
                            arrayList3.add(dmcVar);
                        }
                    }
                    a81Var.a(arrayList3);
                    iaaVar.dismiss();
                    return;
                }
                return;
            case 11:
                f5b f5bVar = ((haa) this.b).c.S1;
                f5bVar.e = !f5bVar.e;
                ((gaa) this.c).run();
                f5bVar.k(true);
                return;
            case 12:
                laa laaVar = (laa) this.b;
                wt7 wt7Var = (wt7) this.c;
                if (laaVar.T1.g() != 0) {
                    wt7Var.a(new ArrayList(laaVar.U1.values()));
                    laaVar.dismiss();
                    return;
                }
                return;
            case 13:
                kca kcaVar = (kca) this.b;
                jl9 jl9Var = (jl9) this.c;
                v61 v61Var = kcaVar.o1;
                if (v61Var.h0 && !v61Var.U) {
                    nm.x1(kcaVar.l1);
                    v61Var.setLoading(true);
                    jl9Var.a(kcaVar.x1);
                    return;
                }
                return;
            case 14:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                sessionsActivity.getClass();
                ((AlertDialog$Builder) this.c).a.M0.run();
                Integer num = (Integer) view.getTag();
                if (num.intValue() == 0) {
                    i = 7;
                } else if (num.intValue() == 1) {
                    i = 90;
                } else if (num.intValue() == 2) {
                    i = 183;
                } else if (num.intValue() == 3) {
                    i = 365;
                } else {
                    i = 0;
                }
                ?? tLMethod = new TLMethod();
                tLMethod.authorization_ttl_days = i;
                sessionsActivity.s = i;
                m82 m82Var = sessionsActivity.a;
                if (m82Var != null) {
                    m82Var.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(tLMethod, new ag1((byte) 2));
                return;
            case 15:
                mta mtaVar = (mta) this.b;
                q7 q7Var = (q7) this.c;
                if (q7Var.getFilter().h) {
                    if (!q7Var.a.f) {
                        q7Var.setSelectedForDelete(true);
                        return;
                    } else {
                        mtaVar.X(q7Var.getFilter());
                        return;
                    }
                }
                return;
            case 16:
                xwa xwaVar = (xwa) this.b;
                wwa wwaVar = (wwa) this.c;
                String str2 = wwaVar.a;
                if (!wwaVar.p0) {
                    if (!wwaVar.r0) {
                        if (wwaVar.q0) {
                            DictationAsr.f0(str2);
                            if (DictationAsr.M()) {
                                DictationAsr.C0(str2);
                            } else {
                                DictationAsr.E0(str2, true);
                            }
                        } else {
                            DictationAsr.E(wwaVar.L, str2);
                        }
                    }
                } else if (DictationAsr.M()) {
                    DictationAsr.C0(str2);
                } else {
                    DictationAsr.E0(str2, !DictationAsr.Q(str2));
                }
                wwaVar.f();
                xwaVar.r0();
                return;
            case 17:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                editTextBoldCursor.setText(s7b.S0(((Long) this.c).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                return;
            case 18:
                gza gzaVar = (gza) this.b;
                ArrayList<fpc> arrayList5 = (ArrayList) this.c;
                bza bzaVar = gzaVar.i2;
                int i5 = gzaVar.t2;
                if (i5 == 2) {
                    bzaVar.setPreviewingAttributes(arrayList5);
                    gzaVar.X0(1);
                    return;
                } else if (i5 == 1) {
                    cza czaVar2 = new cza(bzaVar.getUpgradeBackdropAttribute(), bzaVar.getUpgradePatternAttribute(), bzaVar.getUpgradeImageViewAttribute());
                    gzaVar.n2 = czaVar2;
                    bzaVar.setPreviewAttributes(czaVar2);
                    gzaVar.X0(2);
                    return;
                } else {
                    return;
                }
            case 19:
                cza czaVar3 = (cza) this.c;
                gza gzaVar2 = (gza) ((xb) this.b).U;
                int i6 = gzaVar2.t2;
                bza bzaVar2 = gzaVar2.i2;
                if (i6 == 1) {
                    gzaVar2.n2 = new cza(bzaVar2.getUpgradeBackdropAttribute(), bzaVar2.getUpgradePatternAttribute(), bzaVar2.getUpgradeImageViewAttribute());
                    gzaVar2.X0(2);
                }
                int i7 = gzaVar2.d2.s;
                cza czaVar4 = gzaVar2.n2;
                if (czaVar4 != null) {
                    rpc rpcVar = czaVar4.a;
                    tpc tpcVar = czaVar4.c;
                    xpc xpcVar = czaVar4.b;
                    if (i7 == 1) {
                        czaVar = new cza(czaVar3.a, xpcVar, tpcVar);
                    } else if (i7 == 2) {
                        czaVar = new cza(rpcVar, czaVar3.b, tpcVar);
                    } else if (i7 == 0) {
                        czaVar = new cza(rpcVar, xpcVar, czaVar3.c);
                    }
                }
                gzaVar2.n2 = czaVar;
                bzaVar2.setPreviewAttributes(czaVar);
                gzaVar2.Z0();
                return;
            case 20:
                ((c3b) this.b).v2((CharSequence) this.c);
                return;
            case 21:
                c3b c3bVar = (c3b) this.b;
                boolean z2 = !c3bVar.B3;
                c3bVar.B3 = z2;
                ((ni2) this.c).c(z2, true);
                return;
            case 22:
                e21.w(((c3b) this.b).getContext(), ((kgd) this.c).fragment_listed_url, false);
                return;
            case 23:
                e21.u((Context) this.b, ((TL_stars.StarsTransaction) this.c).transaction_url);
                return;
            case 24:
                z9b z9bVar = ((f9b) this.b).h0;
                z9bVar.getOrCreateStoryViewer().G(z9bVar.getParentActivity(), ((x9b) this.c).b(), z9bVar.G0, leb.a(z9bVar.W));
                return;
            case 25:
                j9b j9bVar = (j9b) this.b;
                jb6 jb6Var = (jb6) this.c;
                int i8 = j9bVar.c;
                k9b k9bVar = j9bVar.d;
                jp4 jp4Var = j9bVar.a;
                if (jp4Var.c) {
                    ArrayList arrayList6 = k9bVar.n;
                    nh0 nh0Var = k9bVar.c;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 < size3) {
                            if (i9 == i8 || !((j9b) arrayList6.get(i9)).a.c || !((j9b) arrayList6.get(i9)).a.b) {
                                i9++;
                            }
                        } else {
                            z = true;
                        }
                    }
                    k9bVar.f();
                    if (z) {
                        nm.E3(jp4Var);
                        return;
                    }
                    jp4Var.setChecked(!jp4Var.b);
                    jb6Var.n = jp4Var.b;
                    k9bVar.b.z();
                    if (k9bVar.r.c > 0 && i8 < nh0Var.d.size()) {
                        ((jb6) nh0Var.d.get(i8)).n = jp4Var.b;
                        nh0Var.z();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                mbb mbbVar = (mbb) this.b;
                m62 m62Var = (m62) this.c;
                jbb[] jbbVarArr = mbbVar.L;
                if (jbbVarArr != null && jbbVarArr.length != 0 && mbbVar.M != null && (j = mbbVar.j(mbbVar.r0, mbbVar.s0)) != null) {
                    m62Var.a(j);
                    return;
                }
                return;
            case 27:
                my2.e().l(((pcb) this.b).r.f2);
                my2.e().n((xab) this.c);
                return;
            case 28:
                zgb zgbVar = (zgb) this.b;
                oeb oebVar = (oeb) this.c;
                px3 px3Var = zgbVar.S1;
                try {
                    charSequence = ((ClipboardManager) zgbVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(zgbVar.getContext());
                } catch (Exception e2) {
                    tg4.g(e2, true);
                }
                if (charSequence != null) {
                    px3Var.d.setText(charSequence.toString());
                    ox3 ox3Var = px3Var.d;
                    ox3Var.setSelection(0, ox3Var.getText().length());
                }
                oebVar.run();
                return;
            default:
                xjb xjbVar = (xjb) this.b;
                new jhb((Activity) this.c, xjbVar.c, true, xjbVar.B0, new iib(xjbVar, (byte) 21), xjbVar.a).show();
                return;
        }
    }
}
