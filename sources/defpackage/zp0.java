package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class zp0 implements umc {
    public final byte a;
    public final Object b;
    public final Object c;

    public zp0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        float f;
        boolean z;
        String str;
        long j;
        long j2;
        blb blbVar;
        long j3 = 0;
        String str2 = "NULL_ERROR";
        boolean z2 = true;
        String str3 = null;
        switch (this.a) {
            case 0:
                dq0 dq0Var = (dq0) this.b;
                smc smcVar = (smc) this.c;
                Boolean bool = (Boolean) obj;
                qk0 qk0Var = (qk0) obj2;
                rk0 rk0Var = (rk0) obj3;
                dq0Var.getClass();
                if (qk0Var != null) {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            rk0Var = dq0Var.g(true);
                        }
                        String str4 = dq0Var.g;
                        if (rk0Var != null) {
                            str3 = !TextUtils.isEmpty(str4) ? new String(rk0Var.b.doFinal(Utilities.v(dq0Var.g)), StandardCharsets.UTF_8) : dq0Var.g;
                        } else if (!TextUtils.isEmpty(str4)) {
                            throw new RuntimeException("No cryptoObject found");
                        }
                    } catch (Exception e) {
                        cg4.g(e, true);
                        bool = Boolean.FALSE;
                    }
                }
                smcVar.a(bool, str3);
                return;
            case 1:
                fb2 fb2Var = (fb2) this.b;
                View view = (View) this.c;
                fb2Var.getClass();
                fb2Var.F0 = ((Boolean) obj).booleanValue();
                fb2Var.H0 = ((Boolean) obj2).booleanValue();
                fb2Var.I0 = ((Boolean) obj3).booleanValue();
                vc0 vc0Var = fb2Var.e;
                if (fb2Var.F0) {
                    f = 16.0f;
                } else {
                    f = 32.0f;
                }
                int M = bm.M(f);
                if (vc0Var.getRoundRadius()[0] != M) {
                    ValueAnimator valueAnimator = vc0Var.y;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofInt = ValueAnimator.ofInt(vc0Var.getRoundRadius()[0], M);
                    vc0Var.y = ofInt;
                    ofInt.addUpdateListener(new lf0(vc0Var, (byte) 0));
                    vc0Var.y.setDuration(200L);
                    vc0Var.y.start();
                }
                ((yub) view).setChecked(fb2Var.F0);
                fb2Var.v0(false, true);
                if (!fb2Var.O0) {
                    TLRPC.Chat chat = fb2Var.x0;
                    if (chat.forum != fb2Var.F0 || chat.forum_tabs != fb2Var.H0 || chat.forum_sidebar != fb2Var.I0) {
                        if (!bf2.T(chat) && fb2Var.F0) {
                            Context parentActivity = fb2Var.getParentActivity();
                            if (parentActivity == null) {
                                parentActivity = LaunchActivity.I1;
                            }
                            if (parentActivity == null) {
                                parentActivity = a.b;
                            }
                            if (parentActivity != null) {
                                de deVar = new de(3, null, parentActivity);
                                fb2Var.O0 = true;
                                deVar.r(250L);
                                fb2Var.getMessagesController().R(fb2Var.getParentActivity(), fb2Var.w0, fb2Var, new l92(fb2Var, deVar, (byte) 1), null);
                                return;
                            }
                            return;
                        }
                        TLRPC.Chat chat2 = fb2Var.x0;
                        if (chat2.forum_tabs != fb2Var.H0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (chat2.forum_sidebar == fb2Var.I0) {
                            z2 = false;
                        }
                        fb2Var.getMessagesController().p5(fb2Var.w0, fb2Var.F0, fb2Var.H0, fb2Var.I0);
                        TLRPC.Chat chat3 = fb2Var.x0;
                        chat3.forum = fb2Var.F0;
                        chat3.forum_tabs = fb2Var.H0;
                        chat3.forum_sidebar = fb2Var.I0;
                        if (z || z2) {
                            fb2Var.w0(z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                final c cVar = (c) this.b;
                smc smcVar2 = (smc) this.c;
                TL_wallet.secretPhraseParts secretphraseparts = (TL_wallet.secretPhraseParts) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP = (TLRPC.InputCheckPasswordSRP) obj3;
                if (secretphraseparts == null) {
                    c.m("getSecretPhrase: no secret parts: ".concat((tL_error == null || (r1 = tL_error.text) == null) ? "NULL_ERROR" : "NULL_ERROR"));
                    if (tL_error != null && (str = tL_error.text) != null) {
                        str2 = str;
                    }
                    smcVar2.a(null, str2);
                    return;
                }
                final f85 f85Var = new f85(smcVar2, (byte) 0);
                ArrayList<Integer> arrayList = secretphraseparts.dcs;
                if (arrayList.size() <= 0) {
                    c.m("getSecretPhrase: no secret parts, zero dcs");
                    f85Var.a(null, "WALLET_SECRET_PARTS_EMPTY");
                    return;
                }
                final de deVar2 = new de(3, null, c.C());
                deVar2.r(500L);
                final long key_generate_temporary_private_key = ConferenceCall.key_generate_temporary_private_key();
                byte[] key_to_public_key = ConferenceCall.key_to_public_key(key_generate_temporary_private_key);
                final boolean[] zArr = new boolean[arrayList.size()];
                final TL_wallet.encryptedSecretPhrasePart[] encryptedsecretphrasepartArr = new TL_wallet.encryptedSecretPhrasePart[arrayList.size()];
                final TLRPC.TL_error[] tL_errorArr = new TLRPC.TL_error[arrayList.size()];
                for (final int i = 0; i < arrayList.size(); i++) {
                    final int intValue = arrayList.get(i).intValue();
                    c.S("getSecretPhrase: requesting " + i + " part from dc" + intValue);
                    TL_wallet.fetchEncryptedSecretPhrasePart fetchencryptedsecretphrasepart = new TL_wallet.fetchEncryptedSecretPhrasePart();
                    fetchencryptedsecretphrasepart.token = secretphraseparts.token;
                    fetchencryptedsecretphrasepart.public_key = key_to_public_key;
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(fetchencryptedsecretphrasepart, new tc((byte) 0), new smc() {
                        @Override
                        public final void a(Object obj4, Object obj5) {
                            c cVar2 = c.this;
                            boolean[] zArr2 = zArr;
                            int i2 = i;
                            TL_wallet.encryptedSecretPhrasePart[] encryptedsecretphrasepartArr2 = encryptedsecretphrasepartArr;
                            TLRPC.TL_error[] tL_errorArr2 = tL_errorArr;
                            int i3 = intValue;
                            long j4 = key_generate_temporary_private_key;
                            f85 f85Var2 = f85Var;
                            de deVar3 = deVar2;
                            boolean z3 = true;
                            zArr2[i2] = true;
                            encryptedsecretphrasepartArr2[i2] = (TL_wallet.encryptedSecretPhrasePart) obj4;
                            tL_errorArr2[i2] = (TLRPC.TL_error) obj5;
                            c.S("getSecretPhrase: received " + i2 + " part from dc" + i3);
                            for (int i4 = 0; i4 < zArr2.length; i4++) {
                                if (!zArr2[i4]) {
                                    z3 = false;
                                }
                            }
                            if (!z3) {
                                return;
                            }
                            c.S("getSecretPhrase: received all parts");
                            p pVar = new p(cVar2, deVar3, f85Var2, (byte) 19);
                            for (int i5 = 0; i5 < encryptedsecretphrasepartArr2.length; i5++) {
                                TL_wallet.encryptedSecretPhrasePart encryptedsecretphrasepart = encryptedsecretphrasepartArr2[i5];
                                if (encryptedsecretphrasepart == null) {
                                    TLRPC.TL_error tL_error2 = tL_errorArr2[i5];
                                    StringBuilder l = qs9.l(i5, "getSecretPhrase: part ", ": ");
                                    String str5 = tL_error2.text;
                                    String str6 = "NULL_ERROR";
                                    if (str5 == null) {
                                        str5 = "NULL_ERROR";
                                    }
                                    l.append(str5);
                                    c.m(l.toString());
                                    String str7 = tL_error2.text;
                                    if (str7 != null) {
                                        str6 = str7;
                                    }
                                    pVar.a(null, str6);
                                    return;
                                } else if (encryptedsecretphrasepart.data.length < 33) {
                                    StringBuilder l2 = qs9.l(i5, "getSecretPhrase: part ", " length < 33 (len=");
                                    l2.append(encryptedsecretphrasepartArr2[i5].data.length);
                                    l2.append(")");
                                    c.m(l2.toString());
                                    pVar.a(null, "WALLET_PART_" + i5 + "_INVALID");
                                    return;
                                }
                            }
                            Utilities.d.b(new sg7(cVar2, encryptedsecretphrasepartArr2, j4, pVar, (byte) 8));
                        }
                    }, intValue, 0);
                }
                return;
            case 3:
                c cVar2 = (c) this.b;
                w3d w3dVar = (w3d) this.c;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP2 = (TLRPC.InputCheckPasswordSRP) obj3;
                if (tL_error2 != null) {
                    String str5 = tL_error2.text;
                    if (str5 == null) {
                        str5 = "NULL_ERROR";
                    }
                    c.m("failed to disable backup: ".concat(str5));
                    String str6 = tL_error2.text;
                    if (str6 != null) {
                        str2 = str6;
                    }
                    w3dVar.a(str2);
                    return;
                }
                cVar2.D0(walletState);
                w3dVar.a(null);
                return;
            case 4:
                c cVar3 = (c) this.b;
                uo9 uo9Var = (uo9) this.c;
                TL_wallet.WalletState walletState2 = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP3 = (TLRPC.InputCheckPasswordSRP) obj3;
                if (tL_error3 != null) {
                    String str7 = tL_error3.text;
                    if (str7 != null) {
                        str2 = str7;
                    }
                    uo9Var.a(str2);
                    return;
                }
                cVar3.D0(walletState2);
                cVar3.c0();
                uo9Var.a(null);
                return;
            case 5:
                td8 td8Var = (td8) this.b;
                gg6 gg6Var = (gg6) this.c;
                Boolean bool2 = (Boolean) obj;
                Boolean bool3 = (Boolean) obj3;
                int i2 = td8Var.O;
                if (((Boolean) obj2).booleanValue()) {
                    TL_phone.deleteGroupCallParticipantMessages deletegroupcallparticipantmessages = new TL_phone.deleteGroupCallParticipantMessages();
                    deletegroupcallparticipantmessages.call = td8Var.P;
                    deletegroupcallparticipantmessages.participant = mj7.s1(i2).j1(gg6Var.c);
                    deletegroupcallparticipantmessages.report_spam = bool2.booleanValue();
                    ConnectionsManager.getInstance(i2).sendRequest(deletegroupcallparticipantmessages, null);
                    long j4 = gg6Var.c;
                    ArrayList arrayList2 = td8Var.r;
                    ArrayList arrayList3 = td8Var.s;
                    int i3 = 0;
                    boolean z3 = false;
                    while (i3 < arrayList2.size()) {
                        if (((gg6) arrayList2.get(i3)).c == j4) {
                            gg6 gg6Var2 = (gg6) arrayList2.get(i3);
                            j2 = j3;
                            int i4 = 0;
                            while (true) {
                                if (i4 < arrayList3.size()) {
                                    if (((hg6) arrayList3.get(i4)).f.contains(gg6Var2)) {
                                        ((hg6) arrayList3.get(i4)).f.remove(gg6Var2);
                                        if (((hg6) arrayList3.get(i4)).f.isEmpty()) {
                                            arrayList3.remove(i4);
                                            z3 = true;
                                        } else {
                                            td8Var.l();
                                        }
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            arrayList2.remove(i3);
                            td8Var.e.O(true);
                            i3--;
                        } else {
                            j2 = j3;
                        }
                        i3++;
                        j3 = j2;
                    }
                    j = j3;
                    if (z3) {
                        ConnectionsManager.getInstance(i2).getCurrentTime();
                        Collections.sort(arrayList3, new v23(td8Var));
                        td8Var.n.O(true);
                        td8Var.s();
                    }
                } else {
                    j = 0;
                    TL_phone.deleteGroupCallMessages deletegroupcallmessages = new TL_phone.deleteGroupCallMessages();
                    deletegroupcallmessages.call = td8Var.P;
                    deletegroupcallmessages.messages.add(Integer.valueOf(gg6Var.a));
                    ConnectionsManager.getInstance(i2).sendRequest(deletegroupcallmessages, null);
                    td8Var.b(gg6Var.a);
                }
                if (bool3.booleanValue()) {
                    if (td8Var.N >= j) {
                        mj7.s1(i2).u(td8Var.N);
                        return;
                    } else {
                        mj7.s1(i2).c0(-td8Var.N, mj7.s1(i2).j1(gg6Var.c), true, null);
                        return;
                    }
                }
                return;
            default:
                nlb nlbVar = (nlb) this.b;
                kd1 kd1Var = (kd1) this.c;
                File file = (File) obj;
                String str8 = (String) obj2;
                Long l = (Long) obj3;
                xlb xlbVar = nlbVar.S1;
                mlb mlbVar = xlbVar.Y0;
                if (mlbVar != null) {
                    mlbVar.P = false;
                    mlbVar.b();
                    mlb mlbVar2 = xlbVar.Y0;
                    mlbVar2.m(0L);
                    u2c u2cVar = mlbVar2.G;
                    if (u2cVar != null) {
                        u2cVar.setProgress(0L);
                    }
                }
                gib gibVar = xlbVar.L1;
                if (gibVar != null) {
                    gibVar.o0 = file;
                    gibVar.p0 = str8;
                    gibVar.q0 = l.longValue();
                    gib gibVar2 = xlbVar.L1;
                    gibVar2.s0 = 0.0f;
                    gibVar2.t0 = 1.0f;
                    gibVar2.r0 = 0L;
                    gibVar2.u0 = 1.0f;
                    xlbVar.t();
                    if (xlbVar.Y0 != null && (blbVar = xlbVar.w1) != null) {
                        oy9 d0 = blbVar.d0(xlbVar.L1.p0, true);
                        nlbVar.setHasRoundVideo(true);
                        xlbVar.Y0.s(xlbVar.L1, d0, true);
                        bm.r(kd1Var.h);
                        kd1Var.a.destroy(true, null);
                        d0.setDraw(false);
                        kd1Var.post(new ek9(kd1Var, d0, (byte) 28));
                        return;
                    }
                    kd1Var.a(false);
                    return;
                }
                return;
        }
    }
}
