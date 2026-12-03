package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.ImportingService;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
import org.telegram.ui.v;
public final class zt7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public zt7(qx8 qx8Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = qx8Var;
        this.e = str;
        this.c = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zt7.a():void");
    }

    @Override
    public final void run() {
        int i;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        long j;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        gib gibVar;
        int i4;
        hi8 hi8Var;
        String str;
        stb stbVar;
        String x;
        float f;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = null;
        p pVar = null;
        p pVar2 = null;
        p pVar3 = null;
        switch (this.a) {
            case 0:
                ((fu7) this.b).C((ArrayList) this.c, (bm6) this.e, (ArrayList) this.d, (Collection) this.f);
                return;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                pf7 pf7Var = (pf7) this.d;
                up4 up4Var = (up4) this.e;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.f;
                b68 b68Var = ((l58) this.b).a;
                if (tL_error != null) {
                    i = ((e) b68Var).currentAccount;
                    rj.c0(i, tL_error, b68Var, verifyemail, new Object[0]);
                    up4Var.b0(null, null);
                    return;
                }
                b68Var.C1.c(b68Var.F, (String) b68Var.t1.get("email"), null, null, null, null, null, null, null, null, pf7Var, up4Var);
                return;
            case 2:
                x58 x58Var = (x58) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                Bundle bundle = (Bundle) this.d;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.f;
                x58Var.K = false;
                b68 b68Var2 = x58Var.R;
                if (tL_error2 != null) {
                    i2 = ((e) b68Var2).currentAccount;
                    qd c0 = rj.c0(i2, tL_error2, b68Var2, tL_auth_resendCode, new Object[0]);
                    if (c0 != null && tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                        c0.n0 = new s58(x58Var, (byte) 1);
                    }
                } else {
                    b68Var2.e1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                }
                b68Var2.A1();
                return;
            case 3:
                ((p) this.b).n0((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e, (TL_account.getPassword) this.f);
                return;
            case 4:
                ob8 ob8Var = (ob8) this.b;
                ieb iebVar = (ieb) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                qfb qfbVar = (qfb) this.f;
                ta8 ta8Var = ob8Var.W0;
                x73 x73Var = ob8Var.v0;
                if (iebVar != null) {
                    iebVar.run();
                }
                if (tL_error3 != null && !"STORY_NOT_MODIFIED".equals(tL_error3.text)) {
                    zt2.v(null, 2131743518, new c41(ta8Var, x73Var), 2131624012, 36);
                    z4 = false;
                } else {
                    storyItem.parsedPrivacy = qfbVar;
                    ArrayList arrayList = qfbVar.b;
                    int i5 = qfbVar.a;
                    ArrayList arrayList2 = qfbVar.c;
                    ArrayList<TLRPC.PrivacyRule> arrayList3 = new ArrayList<>();
                    int i6 = 0;
                    while (i6 < arrayList.size()) {
                        TLRPC.InputPrivacyRule inputPrivacyRule = (TLRPC.InputPrivacyRule) arrayList.get(i6);
                        if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowAll) {
                            arrayList3.add(new TLRPC.TL_privacyValueAllowAll());
                        } else if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowCloseFriends) {
                            arrayList3.add(new TLRPC.TL_privacyValueAllowCloseFriends());
                        } else if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowContacts) {
                            arrayList3.add(new TLRPC.TL_privacyValueAllowContacts());
                        } else {
                            if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueDisallowUsers) {
                                TLRPC.TL_inputPrivacyValueDisallowUsers tL_inputPrivacyValueDisallowUsers = (TLRPC.TL_inputPrivacyValueDisallowUsers) inputPrivacyRule;
                                TLRPC.TL_privacyValueDisallowUsers tL_privacyValueDisallowUsers = new TLRPC.TL_privacyValueDisallowUsers();
                                int i7 = 0;
                                while (i7 < tL_inputPrivacyValueDisallowUsers.users.size()) {
                                    i7 = t5f.c(i7, 1, tL_inputPrivacyValueDisallowUsers.users.get(i7).user_id, tL_privacyValueDisallowUsers.users);
                                    i6 = i6;
                                }
                                i3 = i6;
                                arrayList3.add(tL_privacyValueDisallowUsers);
                            } else {
                                i3 = i6;
                                if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowUsers) {
                                    TLRPC.TL_privacyValueAllowUsers tL_privacyValueAllowUsers = new TLRPC.TL_privacyValueAllowUsers();
                                    int i8 = 0;
                                    for (TLRPC.TL_inputPrivacyValueAllowUsers tL_inputPrivacyValueAllowUsers = (TLRPC.TL_inputPrivacyValueAllowUsers) inputPrivacyRule; i8 < tL_inputPrivacyValueAllowUsers.users.size(); tL_inputPrivacyValueAllowUsers = tL_inputPrivacyValueAllowUsers) {
                                        i8 = t5f.c(i8, 1, tL_inputPrivacyValueAllowUsers.users.get(i8).user_id, tL_privacyValueAllowUsers.users);
                                    }
                                    arrayList3.add(tL_privacyValueAllowUsers);
                                }
                            }
                            i6 = i3 + 1;
                        }
                        i3 = i6;
                        i6 = i3 + 1;
                    }
                    storyItem.privacy = arrayList3;
                    if (i5 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    storyItem.close_friends = z;
                    if (i5 == 2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    storyItem.contacts = z2;
                    if (i5 == 3) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    storyItem.selected_contacts = z3;
                    ah7.s1(ob8Var.w2).O1().s0(storyItem.dialogId, storyItem, true);
                    ob8Var.V3 = true;
                    if (i5 == 4) {
                        new c41(ta8Var, x73Var).Q(2131623990, 36, qf6.N0("StorySharedToEveryone")).j();
                    } else if (i5 == 1) {
                        new c41(ta8Var, x73Var).Q(2131623990, 36, qf6.N0("StorySharedToCloseFriends")).j();
                    } else if (i5 == 2) {
                        if (arrayList2.isEmpty()) {
                            new c41(ta8Var, x73Var).Q(2131623990, 36, qf6.N0("StorySharedToAllContacts")).j();
                        } else {
                            new c41(ta8Var, x73Var).Q(2131623990, 36, qf6.G(arrayList2.size(), "StorySharedToAllContactsExcluded", new Object[0])).j();
                        }
                    } else if (i5 == 3) {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(arrayList2);
                        for (ArrayList arrayList4 : qfbVar.d.values()) {
                            hashSet.addAll(arrayList4);
                        }
                        z4 = false;
                        new c41(ta8Var, x73Var).Q(2131623990, 36, qf6.G(hashSet.size(), "StorySharedToContacts", new Object[0])).j();
                    }
                    z4 = false;
                }
                ob8Var.e1(z4);
                return;
            case 5:
                ni3 ni3Var = (ni3) this.b;
                oi3 oi3Var = (oi3) this.c;
                Long l = (Long) this.d;
                ohb ohbVar = (ohb) this.e;
                Runnable runnable = (Runnable) this.f;
                if (ni3Var == null) {
                    ni3Var = oi3Var.e(l.longValue());
                }
                ohbVar.Y(jhb.c(ni3Var));
                runnable.run();
                return;
            case 6:
                long j2 = 0;
                ib8 ib8Var = (ib8) this.b;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                hib hibVar = (hib) this.e;
                mb8 mb8Var = (mb8) this.f;
                ohb D = ohb.D((Activity) this.c, ib8Var.x.w2);
                a40 a40Var = ib8Var.x.G2;
                if (a40Var != null && (gibVar = (gib) a40Var.c) != null) {
                    j = gibVar.currentPosition;
                } else {
                    j = 0;
                }
                wdb n = wdb.n(ib8Var.x.I1.f(), ib8Var.x.I1.a);
                ob8 ob8Var2 = ib8Var.x;
                n.e = ob8Var2.v1;
                TL_stories.StoryItem storyItem3 = ob8Var2.I1.a;
                if (storyItem3 != null && (messageMedia = storyItem3.media) != null && (document = messageMedia.document) != null) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < document.attributes.size()) {
                            if (document.attributes.get(i9) instanceof TLRPC.TL_documentAttributeVideo) {
                                tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) document.attributes.get(i9);
                            } else {
                                i9++;
                            }
                        }
                    }
                    if (tL_documentAttributeVideo != null) {
                        j2 = (long) (tL_documentAttributeVideo.video_start_ts * 1000.0d);
                    }
                }
                n.e0 = j2;
                wdb g = n.g();
                g.b0 = true;
                ob8 ob8Var3 = ib8Var.x;
                TL_stories.StoryItem storyItem4 = ob8Var3.I1.a;
                g.c0 = storyItem4.media.document;
                g.d0 = new cr7(ib8Var, storyItem4, storyItem2, (byte) 3);
                if (ob8Var3.C0()) {
                    ob8 ob8Var4 = ib8Var.x;
                    g.J0 = ob8Var4.v1;
                    g.L0 = ah7.o5(ob8Var4.I1.a.media);
                    qbb qbbVar = hibVar.O0;
                    if (qbbVar instanceof kbb) {
                        g.K0 = ((kbb) qbbVar).E;
                    }
                }
                D.S(jhb.d(hibVar), g, j);
                D.R = new ya8(ib8Var, (byte) 1);
                D.S = new za8(ib8Var, mb8Var, (byte) 0);
                return;
            case 7:
                ClippingImageView[] clippingImageViewArr = (ClippingImageView[]) this.c;
                List list = (List) this.d;
                Integer num = (Integer) this.e;
                hi8 hi8Var2 = (hi8) this.f;
                PhotoViewer photoViewer = ((v) this.b).r;
                photoViewer.o4 = null;
                di8 di8Var = photoViewer.f0;
                if (di8Var != null && photoViewer.h0 != null) {
                    di8Var.setLayerType(0, null);
                    photoViewer.m4 = (byte) 0;
                    photoViewer.H0();
                    photoViewer.n4 = 0L;
                    photoViewer.H1 = null;
                    photoViewer.F1.a = false;
                    photoViewer.I1 = null;
                    photoViewer.G1.a = false;
                    photoViewer.M1();
                    photoViewer.I1();
                    photoViewer.f0.invalidate();
                    for (ClippingImageView clippingImageView : clippingImageViewArr) {
                        clippingImageView.setVisibility(8);
                    }
                    ii8 ii8Var = photoViewer.p4;
                    if (ii8Var != null) {
                        ii8Var.a.v0(true, true);
                    }
                    ii8 ii8Var2 = photoViewer.q4;
                    if (ii8Var2 != null && !ii8Var2.s) {
                        ii8Var2.a.v0(false, true);
                    }
                    if (list != null && (i4 = photoViewer.d2) != 3 && i4 != 1 && ((hi8Var = photoViewer.d) == null || !hi8Var.P())) {
                        photoViewer.W0();
                    }
                    mlc mlcVar = photoViewer.G2;
                    if (mlcVar != null && mlcVar.c0() && photoViewer.s1 && !photoViewer.g7.isEmpty()) {
                        photoViewer.B1(photoViewer.G2.S());
                        photoViewer.q1(true);
                    }
                    if (photoViewer.s4) {
                        photoViewer.G0(num.intValue());
                    }
                    if (hi8Var2 != null) {
                        hi8Var2.e();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                boolean[] zArr = (boolean[]) this.d;
                TLRPC.GlobalPrivacySettings globalPrivacySettings = (TLRPC.GlobalPrivacySettings) this.e;
                TL_account.setGlobalPrivacySettings setglobalprivacysettings = (TL_account.setGlobalPrivacySettings) this.f;
                if (tL_error4 != null) {
                    privacyControlActivity.L0();
                    return;
                }
                zArr[1] = true;
                if (globalPrivacySettings != null) {
                    TLRPC.GlobalPrivacySettings globalPrivacySettings2 = setglobalprivacysettings.settings;
                    globalPrivacySettings.new_noncontact_peers_require_premium = globalPrivacySettings2.new_noncontact_peers_require_premium;
                    int i10 = globalPrivacySettings2.flags;
                    globalPrivacySettings.flags = i10;
                    globalPrivacySettings.disallowed_stargifts = globalPrivacySettings2.disallowed_stargifts;
                    long j3 = globalPrivacySettings2.noncontact_peers_paid_stars;
                    if (j3 > 0) {
                        globalPrivacySettings.flags = i10 | 32;
                        globalPrivacySettings.noncontact_peers_paid_stars = j3;
                    } else {
                        globalPrivacySettings.flags = i10 & (-33);
                        globalPrivacySettings.noncontact_peers_paid_stars = 0L;
                    }
                }
                if (zArr[0]) {
                    privacyControlActivity.B0();
                }
                privacyControlActivity.getNotificationCenter().k(48, new Object[0]);
                return;
            case 9:
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.f;
                PrivacyControlActivity privacyControlActivity2 = ((us8) this.b).d;
                if (((TLObject) this.c) instanceof TLRPC.TL_boolTrue) {
                    u31 Q = c41.b0(privacyControlActivity2).Q(2131623990, 36, qf6.M0(2131746572, null));
                    Q.j = 5000;
                    Q.j();
                    return;
                }
                if (userFull != null) {
                    int i11 = userFull.flags2;
                    if (tL_birthday == null) {
                        userFull.flags2 = i11 & (-33);
                    } else {
                        userFull.flags2 = i11 | 32;
                    }
                    userFull.birthday = tL_birthday;
                    privacyControlActivity2.getMessagesStorage().m2(userFull, false);
                }
                if (tL_error5 != null && (str = tL_error5.text) != null && str.startsWith("FLOOD_WAIT_")) {
                    if (privacyControlActivity2.getParentActivity() != null) {
                        Activity parentActivity = privacyControlActivity2.getParentActivity();
                        stbVar = ((e) privacyControlActivity2).resourceProvider;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, parentActivity);
                        alertDialog$Builder.a.S = qf6.M0(2131746568, null);
                        alertDialog$Builder.a.U = qf6.M0(2131746569, null);
                        alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                        privacyControlActivity2.showDialog(alertDialog$Builder.a);
                        return;
                    }
                    return;
                }
                zt2.v(null, 2131743518, c41.b0(privacyControlActivity2), 2131624012, 36);
                return;
            case 10:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                mu8 mu8Var = (mu8) this.f;
                RectF rectF = ProfileActivity.a7;
                if (!(((TLRPC.ChannelParticipant) this.c) instanceof TLRPC.TL_channelParticipantAdmin) && !(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                    mu8Var.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder2.a.S = qf6.M0(2131689472, null);
                alertDialog$Builder2.a.U = qf6.a0(null, null, 2131754343, jx2.m(0, user.first_name, user.last_name));
                alertDialog$Builder2.j(qf6.M0(2131747545, null), new i48(mu8Var, (byte) 18));
                alertDialog$Builder2.g(qf6.M0(2131752562, null), null);
                profileActivity.showDialog(alertDialog$Builder2.a);
                return;
            case 11:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                dw8 dw8Var = (dw8) this.e;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.f;
                RectF rectF2 = ProfileActivity.a7;
                if (tLObject2 instanceof TL_fragment.TL_collectibleInfo) {
                    TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) tLObject2;
                    if (profileActivity2.e1 != 0) {
                        profileActivity2.getMessagesController().X1(Long.valueOf(profileActivity2.e1));
                    } else {
                        profileActivity2.getMessagesController().M0(Long.valueOf(profileActivity2.f1));
                    }
                    String str2 = "@" + tL_username.username;
                    String format = qf6.D0().n0().format(new Date(tL_collectibleInfo.purchase_date * 1000));
                    String e = bj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
                    String e2 = bj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
                    c41 c41Var = new c41(dw8Var.s1, profileActivity2.A0);
                    if (TextUtils.isEmpty(e2)) {
                        x = "";
                    } else {
                        x = en4.x("(", e2, ")");
                    }
                    u31 w = c41Var.w(2131231187, pl.Z3(pl.U2(qf6.a0(null, null, 2131750472, str2, format, e, x)), new ns8(profileActivity2, tL_collectibleInfo, (byte) 9)));
                    sz5 sz5Var = new sz5(profileActivity2, tL_collectibleInfo, (byte) 27);
                    y21 y21Var = w.e;
                    if (y21Var != null) {
                        y21Var.setOnClickListener(sz5Var);
                    }
                    w.k(false);
                    return;
                }
                c41.e0(tL_error6);
                return;
            case 12:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str3 = (String) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.f;
                RectF rectF3 = ProfileActivity.a7;
                if (tLObject3 instanceof TL_fragment.TL_collectibleInfo) {
                    ut4.a(profileActivity3.getParentActivity(), 1, str3, user2, (TL_fragment.TL_collectibleInfo) tLObject3, profileActivity3.A0);
                    return;
                } else {
                    c41.e0(tL_error7);
                    return;
                }
            case 13:
                RectF rectF4 = ProfileActivity.a7;
                ((ProfileActivity) this.b).D2((TLObject) this.c, (TLRPC.UserFull) this.d, (TL_account.TL_birthday) this.e, (TLRPC.TL_error) this.f);
                return;
            case 14:
                qx8 qx8Var = (qx8) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = (ArrayList) this.f;
                e eVar = qx8Var.e;
                if (((String) this.e).equals(qx8Var.E)) {
                    if (!qx8Var.x && (eVar instanceof ProfileActivity)) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            ((ProfileActivity) eVar).P.d.setText(qf6.M0(2131745189, null));
                        } catch (Exception e3) {
                            ve4.g(e3, true);
                        }
                    }
                    qx8Var.x = true;
                    qx8Var.r = arrayList5;
                    qx8Var.s = arrayList6;
                    qx8Var.n = arrayList7;
                    qx8Var.f();
                    if (eVar instanceof ProfileActivity) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            return;
                        } catch (Exception e4) {
                            ve4.g(e4, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 15:
                l69 l69Var = (l69) this.b;
                k69 k69Var = (k69) this.e;
                u87 u87Var = (u87) this.f;
                int i12 = l69Var.a;
                ah7.s1(i12).k4((ArrayList) this.c, true);
                ah7.s1(i12).d4((ArrayList) this.d, true);
                k69Var.e = u87Var;
                if (u87Var != null) {
                    u87Var.l(k69Var.a, k69Var.b);
                }
                l69Var.l();
                es7.f(i12).k(122, new Object[0]);
                return;
            case 16:
                l69 l69Var2 = (l69) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                ArrayList<Integer> arrayList8 = (ArrayList) this.c;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                if (tLObject4 instanceof TLRPC.TL_messages_messages) {
                    ArrayList<TLRPC.Message> arrayList9 = ((TLRPC.TL_messages_messages) tLObject4).messages;
                    arrayList8.clear();
                    int size = arrayList9.size();
                    int i13 = 0;
                    while (i13 < size) {
                        TLRPC.Message message = arrayList9.get(i13);
                        i13++;
                        arrayList8.add(Integer.valueOf(message.id));
                    }
                    tL_messages_sendQuickReplyMessages.id = arrayList8;
                    for (int i14 = 0; i14 < arrayList8.size(); i14++) {
                        tL_messages_sendQuickReplyMessages.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(l69Var2.a).sendRequest(tL_messages_sendQuickReplyMessages, null);
                    return;
                }
                ve4.d("received " + tLObject4 + " " + tL_error8 + " on getQuickReplyMessages when trying to send quick reply");
                return;
            case 17:
                l69 l69Var3 = (l69) this.b;
                Runnable runnable2 = (Runnable) this.f;
                l69Var3.e = false;
                int i15 = l69Var3.a;
                ah7.s1(i15).k4((ArrayList) this.c, true);
                ah7.s1(i15).d4((ArrayList) this.d, true);
                ArrayList arrayList10 = l69Var3.b;
                arrayList10.clear();
                arrayList10.addAll((ArrayList) this.e);
                if (runnable2 != null) {
                    runnable2.run();
                } else {
                    l69Var3.i(null, false);
                }
                es7.f(i15).k(122, new Object[0]);
                return;
            case 18:
                ((y6a) this.b).o((View) this.c, Long.valueOf(((pm) this.d).documentId), (TLRPC.Document) this.e, ((h6a) this.f).w, null);
                return;
            case 19:
                n7a n7aVar = (n7a) this.b;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.e;
                TLRPC.User user3 = (TLRPC.User) this.f;
                if (tL_error9 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject5;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    n7aVar.T0(user3, twoStepVerificationActivity.e0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 20:
                n89 n89Var = (n89) this.e;
                ArrayList arrayList11 = new ArrayList();
                arrayList11.add((TLRPC.User) this.c);
                k9a k9aVar = ((w8a) this.b).b;
                jx2.r(k9aVar.w).i(arrayList11, false);
                new c41(k9aVar, k9aVar.s).Q(2131624050, 36, qf6.a0(null, null, 2131751423, (String) this.d)).j();
                if (k9aVar.b((TL_stories.StoryView) this.f)) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                n89Var.a(true, f);
                return;
            case 21:
                laa laaVar = (laa) this.b;
                TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = (TLRPC.TL_inputStorePaymentGiftPremium) this.d;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.e;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                int i16 = laaVar.P1;
                e eVar2 = laaVar.n1;
                if (((TLObject) this.c) instanceof TLRPC.TL_boolTrue) {
                    bj0 h = bj0.h();
                    Activity parentActivity2 = eVar2.getParentActivity();
                    k5 a = k5.a(i16);
                    o17 o17Var = new o17((byte) 7, false);
                    o17Var.V(laaVar.V1.h);
                    h.k(parentActivity2, a, tL_inputStorePaymentGiftPremium, Collections.singletonList(o17Var.t()));
                    return;
                } else if (tL_error10 != null) {
                    rj.c0(i16, tL_error10, eVar2, tL_payments_canPurchaseStore, new Object[0]);
                    return;
                } else {
                    return;
                }
            case 22:
                dda ddaVar = (dda) this.b;
                yca ycaVar = (yca) this.c;
                HashMap hashMap = (HashMap) this.d;
                String str4 = (String) this.e;
                y9b y9bVar = (y9b) this.f;
                if (((wca) ycaVar.d.get(0)).f != null) {
                    ycaVar.b();
                } else {
                    ddaVar.F.putAll(hashMap);
                    ddaVar.G.put(str4, ycaVar);
                    dda ddaVar2 = ycaVar.o;
                    ddaVar2.getNotificationCenter().k(112, ycaVar.e);
                    ycaVar.l = SystemClock.elapsedRealtime();
                    ArrayList arrayList12 = ycaVar.d;
                    int size2 = arrayList12.size();
                    for (int i17 = 0; i17 < size2; i17++) {
                        ddaVar2.getFileLoader().j0(false, 67108864, ((wca) arrayList12.get(i17)).a, true);
                    }
                    ddaVar.getNotificationCenter().k(111, str4);
                    y9bVar.a(str4);
                }
                try {
                    a.b.startService(new Intent(a.b, ImportingService.class));
                    return;
                } catch (Throwable th) {
                    ve4.g(th, true);
                    return;
                }
            case 23:
                dda ddaVar3 = (dda) this.b;
                pca pcaVar = (pca) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.e;
                u87 u87Var2 = (u87) this.f;
                pcaVar.l = null;
                pcaVar.m.k.attachPath = ((File) this.d).toString();
                if (!document2.thumbs.isEmpty()) {
                    TLRPC.PhotoSize photoSize = document2.thumbs.get(0);
                    if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                        pcaVar.g = photoSize;
                        pcaVar.h = document2;
                    }
                }
                ArrayList arrayList13 = new ArrayList();
                arrayList13.add(u87Var2.k);
                ddaVar3.getMessagesStorage().l1(arrayList13, false, true, false, 0, false, u87Var2.r1 ? 1 : 0, 0L);
                pcaVar.p = true;
                ddaVar3.L(pcaVar, -1);
                ddaVar3.getNotificationCenter().k(49, pcaVar.m.k);
                return;
            case 24:
                dda ddaVar4 = (dda) this.b;
                File file = (File) this.c;
                pl.e3(new d7a(ddaVar4, ddaVar4.z(file.toString(), null, false), (u87) this.d, file, (pca) this.e, (String) this.f, (byte) 2));
                return;
            case 25:
                c3b c3bVar = (c3b) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                hg2 hg2Var = (hg2) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error11 != null) {
                    hg2Var.a(Boolean.FALSE, tL_error11.text);
                    return;
                }
                if (tLObject6 instanceof TLRPC.PaymentForm) {
                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                    paymentForm.invoice.recurring = true;
                    ah7.s1(c3bVar.a).k4(paymentForm.users, false);
                    pVar3 = new p(paymentForm, tL_inputInvoiceStars, null);
                } else if (tLObject6 instanceof TLRPC.PaymentReceipt) {
                    pVar3 = new p((TLRPC.PaymentReceipt) tLObject6);
                }
                if (pVar3 != null) {
                    pVar3.a1 = new xoa(hg2Var, (byte) 9);
                    e Q2 = LaunchActivity.Q();
                    if (Q2 != 0) {
                        if (pl.u1(Q2)) {
                            ?? obj = new Object();
                            obj.a = true;
                            Q2.showAsSheet(pVar3, obj);
                            return;
                        }
                        Q2.presentFragment(pVar3);
                        return;
                    }
                    return;
                }
                hg2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                return;
            case 26:
                c3b c3bVar2 = (c3b) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.c;
                sy4 sy4Var = (sy4) this.d;
                TLObject tLObject7 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars2 = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error12 != null) {
                    sy4Var.a(Boolean.FALSE, tL_error12.text);
                    return;
                }
                if (tLObject7 instanceof TLRPC.PaymentForm) {
                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject7;
                    paymentForm2.invoice.recurring = true;
                    ah7.s1(c3bVar2.a).k4(paymentForm2.users, false);
                    pVar2 = new p(paymentForm2, tL_inputInvoiceStars2, null);
                } else if (tLObject7 instanceof TLRPC.PaymentReceipt) {
                    pVar2 = new p((TLRPC.PaymentReceipt) tLObject7);
                }
                if (pVar2 != null) {
                    pVar2.a1 = new xoa(sy4Var, (byte) 8);
                    e Q3 = LaunchActivity.Q();
                    if (Q3 != 0) {
                        if (pl.u1(Q3)) {
                            ?? obj2 = new Object();
                            obj2.a = true;
                            Q3.showAsSheet(pVar2, obj2);
                            return;
                        }
                        Q3.presentFragment(pVar2);
                        return;
                    }
                    return;
                }
                sy4Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                return;
            case 27:
                ((boolean[]) this.c)[0] = true;
                ((c3b) this.b).Z((String) this.d, (TLRPC.ChatInvite) this.e, new u55((jic) this.f, (byte) 1));
                return;
            case 28:
                a();
                return;
            default:
                c3b c3bVar3 = (c3b) this.b;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.c;
                jic jicVar = (jic) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars3 = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error13 != null) {
                    jicVar.a(Boolean.FALSE, tL_error13.text);
                    return;
                }
                if (tLObject8 instanceof TLRPC.PaymentForm) {
                    TLRPC.PaymentForm paymentForm3 = (TLRPC.PaymentForm) tLObject8;
                    paymentForm3.invoice.recurring = true;
                    ah7.s1(c3bVar3.a).k4(paymentForm3.users, false);
                    pVar = new p(paymentForm3, tL_inputInvoiceStars3, null);
                } else if (tLObject8 instanceof TLRPC.PaymentReceipt) {
                    pVar = new p((TLRPC.PaymentReceipt) tLObject8);
                }
                if (pVar != null) {
                    pVar.a1 = new xoa(jicVar, (byte) 7);
                    e Q4 = LaunchActivity.Q();
                    if (Q4 != 0) {
                        if (pl.u1(Q4)) {
                            ?? obj3 = new Object();
                            obj3.a = true;
                            Q4.showAsSheet(pVar, obj3);
                            return;
                        }
                        Q4.presentFragment(pVar);
                        return;
                    }
                    return;
                }
                jicVar.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                return;
        }
    }

    public zt7(fu7 fu7Var, ArrayList arrayList, bm6 bm6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 0;
        this.b = fu7Var;
        this.c = arrayList;
        this.e = bm6Var;
        this.d = arrayList2;
        this.f = collection;
    }

    public zt7(l69 l69Var, TLObject tLObject, ArrayList arrayList, TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages, TLRPC.TL_error tL_error) {
        this.a = (byte) 16;
        this.b = l69Var;
        this.d = tLObject;
        this.c = arrayList;
        this.e = tL_messages_sendQuickReplyMessages;
        this.f = tL_error;
    }

    public zt7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
