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
public final class yp0 implements blc {
    public final byte a;
    public final Object b;
    public final Object c;

    public yp0(Object obj, Object obj2, byte b) {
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
        kjb kjbVar;
        long j3 = 0;
        String str2 = "NULL_ERROR";
        boolean z2 = true;
        String str3 = null;
        switch (this.a) {
            case 0:
                cq0 cq0Var = (cq0) this.b;
                zkc zkcVar = (zkc) this.c;
                Boolean bool = (Boolean) obj;
                pk0 pk0Var = (pk0) obj2;
                qk0 qk0Var = (qk0) obj3;
                cq0Var.getClass();
                if (pk0Var != null) {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            qk0Var = cq0Var.g(true);
                        }
                        String str4 = cq0Var.g;
                        if (qk0Var != null) {
                            str3 = !TextUtils.isEmpty(str4) ? new String(qk0Var.b.doFinal(Utilities.v(cq0Var.g)), StandardCharsets.UTF_8) : cq0Var.g;
                        } else if (!TextUtils.isEmpty(str4)) {
                            throw new RuntimeException("No cryptoObject found");
                        }
                    } catch (Exception e) {
                        mf4.g(e, true);
                        bool = Boolean.FALSE;
                    }
                }
                zkcVar.a(bool, str3);
                return;
            case 1:
                eb2 eb2Var = (eb2) this.b;
                View view = (View) this.c;
                eb2Var.getClass();
                eb2Var.F0 = ((Boolean) obj).booleanValue();
                eb2Var.H0 = ((Boolean) obj2).booleanValue();
                eb2Var.I0 = ((Boolean) obj3).booleanValue();
                uc0 uc0Var = eb2Var.e;
                if (eb2Var.F0) {
                    f = 16.0f;
                } else {
                    f = 32.0f;
                }
                int M = bm.M(f);
                if (uc0Var.getRoundRadius()[0] != M) {
                    ValueAnimator valueAnimator = uc0Var.y;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofInt = ValueAnimator.ofInt(uc0Var.getRoundRadius()[0], M);
                    uc0Var.y = ofInt;
                    ofInt.addUpdateListener(new kf0(uc0Var, (byte) 0));
                    uc0Var.y.setDuration(200L);
                    uc0Var.y.start();
                }
                ((gtb) view).setChecked(eb2Var.F0);
                eb2Var.u0(false, true);
                if (!eb2Var.O0) {
                    TLRPC.Chat chat = eb2Var.x0;
                    if (chat.forum != eb2Var.F0 || chat.forum_tabs != eb2Var.H0 || chat.forum_sidebar != eb2Var.I0) {
                        if (!we2.T(chat) && eb2Var.F0) {
                            Context parentActivity = eb2Var.getParentActivity();
                            if (parentActivity == null) {
                                parentActivity = LaunchActivity.H1;
                            }
                            if (parentActivity == null) {
                                parentActivity = a.b;
                            }
                            if (parentActivity != null) {
                                de deVar = new de(3, null, parentActivity);
                                eb2Var.O0 = true;
                                deVar.r(250L);
                                eb2Var.getMessagesController().R(eb2Var.getParentActivity(), eb2Var.w0, eb2Var, new n92(eb2Var, deVar, (byte) 1), null);
                                return;
                            }
                            return;
                        }
                        TLRPC.Chat chat2 = eb2Var.x0;
                        if (chat2.forum_tabs != eb2Var.H0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (chat2.forum_sidebar == eb2Var.I0) {
                            z2 = false;
                        }
                        eb2Var.getMessagesController().p5(eb2Var.w0, eb2Var.F0, eb2Var.H0, eb2Var.I0);
                        TLRPC.Chat chat3 = eb2Var.x0;
                        chat3.forum = eb2Var.F0;
                        chat3.forum_tabs = eb2Var.H0;
                        chat3.forum_sidebar = eb2Var.I0;
                        if (z || z2) {
                            eb2Var.v0(z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                final c cVar = (c) this.b;
                zkc zkcVar2 = (zkc) this.c;
                TL_wallet.secretPhraseParts secretphraseparts = (TL_wallet.secretPhraseParts) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP = (TLRPC.InputCheckPasswordSRP) obj3;
                if (secretphraseparts == null) {
                    c.m("getSecretPhrase: no secret parts: ".concat((tL_error == null || (r1 = tL_error.text) == null) ? "NULL_ERROR" : "NULL_ERROR"));
                    if (tL_error != null && (str = tL_error.text) != null) {
                        str2 = str;
                    }
                    zkcVar2.a(null, str2);
                    return;
                }
                final n75 n75Var = new n75(zkcVar2, (byte) 0);
                ArrayList<Integer> arrayList = secretphraseparts.dcs;
                if (arrayList.size() <= 0) {
                    c.m("getSecretPhrase: no secret parts, zero dcs");
                    n75Var.a(null, "WALLET_SECRET_PARTS_EMPTY");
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
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(fetchencryptedsecretphrasepart, new tc((byte) 0), new zkc() {
                        @Override
                        public final void a(Object obj4, Object obj5) {
                            c cVar2 = c.this;
                            boolean[] zArr2 = zArr;
                            int i2 = i;
                            TL_wallet.encryptedSecretPhrasePart[] encryptedsecretphrasepartArr2 = encryptedsecretphrasepartArr;
                            TLRPC.TL_error[] tL_errorArr2 = tL_errorArr;
                            int i3 = intValue;
                            long j4 = key_generate_temporary_private_key;
                            n75 n75Var2 = n75Var;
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
                            p pVar = new p(cVar2, deVar3, n75Var2, (byte) 19);
                            for (int i5 = 0; i5 < encryptedsecretphrasepartArr2.length; i5++) {
                                TL_wallet.encryptedSecretPhrasePart encryptedsecretphrasepart = encryptedsecretphrasepartArr2[i5];
                                if (encryptedsecretphrasepart == null) {
                                    TLRPC.TL_error tL_error2 = tL_errorArr2[i5];
                                    StringBuilder m = op9.m(i5, "getSecretPhrase: part ", ": ");
                                    String str5 = tL_error2.text;
                                    String str6 = "NULL_ERROR";
                                    if (str5 == null) {
                                        str5 = "NULL_ERROR";
                                    }
                                    m.append(str5);
                                    c.m(m.toString());
                                    String str7 = tL_error2.text;
                                    if (str7 != null) {
                                        str6 = str7;
                                    }
                                    pVar.a(null, str6);
                                    return;
                                } else if (encryptedsecretphrasepart.data.length < 33) {
                                    StringBuilder m2 = op9.m(i5, "getSecretPhrase: part ", " length < 33 (len=");
                                    m2.append(encryptedsecretphrasepartArr2[i5].data.length);
                                    m2.append(")");
                                    c.m(m2.toString());
                                    pVar.a(null, "WALLET_PART_" + i5 + "_INVALID");
                                    return;
                                }
                            }
                            Utilities.d.b(new eg7(cVar2, encryptedsecretphrasepartArr2, j4, pVar, (byte) 8));
                        }
                    }, intValue, 0);
                }
                return;
            case 3:
                c cVar2 = (c) this.b;
                z1d z1dVar = (z1d) this.c;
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
                    z1dVar.a(str2);
                    return;
                }
                cVar2.C0(walletState);
                z1dVar.a(null);
                return;
            case 4:
                c cVar3 = (c) this.b;
                jp9 jp9Var = (jp9) this.c;
                TL_wallet.WalletState walletState2 = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP3 = (TLRPC.InputCheckPasswordSRP) obj3;
                if (tL_error3 != null) {
                    String str7 = tL_error3.text;
                    if (str7 != null) {
                        str2 = str7;
                    }
                    jp9Var.a(str2);
                    return;
                }
                cVar3.C0(walletState2);
                cVar3.c0();
                jp9Var.a(null);
                return;
            case 5:
                wc8 wc8Var = (wc8) this.b;
                if6 if6Var = (if6) this.c;
                Boolean bool2 = (Boolean) obj;
                Boolean bool3 = (Boolean) obj3;
                int i2 = wc8Var.O;
                if (((Boolean) obj2).booleanValue()) {
                    TL_phone.deleteGroupCallParticipantMessages deletegroupcallparticipantmessages = new TL_phone.deleteGroupCallParticipantMessages();
                    deletegroupcallparticipantmessages.call = wc8Var.P;
                    deletegroupcallparticipantmessages.participant = xi7.s1(i2).j1(if6Var.c);
                    deletegroupcallparticipantmessages.report_spam = bool2.booleanValue();
                    ConnectionsManager.getInstance(i2).sendRequest(deletegroupcallparticipantmessages, null);
                    long j4 = if6Var.c;
                    ArrayList arrayList2 = wc8Var.r;
                    ArrayList arrayList3 = wc8Var.s;
                    int i3 = 0;
                    boolean z3 = false;
                    while (i3 < arrayList2.size()) {
                        if (((if6) arrayList2.get(i3)).c == j4) {
                            if6 if6Var2 = (if6) arrayList2.get(i3);
                            j2 = j3;
                            int i4 = 0;
                            while (true) {
                                if (i4 < arrayList3.size()) {
                                    if (((jf6) arrayList3.get(i4)).f.contains(if6Var2)) {
                                        ((jf6) arrayList3.get(i4)).f.remove(if6Var2);
                                        if (((jf6) arrayList3.get(i4)).f.isEmpty()) {
                                            arrayList3.remove(i4);
                                            z3 = true;
                                        } else {
                                            wc8Var.l();
                                        }
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            arrayList2.remove(i3);
                            wc8Var.e.O(true);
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
                        Collections.sort(arrayList3, new l23(wc8Var));
                        wc8Var.n.O(true);
                        wc8Var.s();
                    }
                } else {
                    j = 0;
                    TL_phone.deleteGroupCallMessages deletegroupcallmessages = new TL_phone.deleteGroupCallMessages();
                    deletegroupcallmessages.call = wc8Var.P;
                    deletegroupcallmessages.messages.add(Integer.valueOf(if6Var.a));
                    ConnectionsManager.getInstance(i2).sendRequest(deletegroupcallmessages, null);
                    wc8Var.b(if6Var.a);
                }
                if (bool3.booleanValue()) {
                    if (wc8Var.N >= j) {
                        xi7.s1(i2).u(wc8Var.N);
                        return;
                    } else {
                        xi7.s1(i2).c0(-wc8Var.N, xi7.s1(i2).j1(if6Var.c), true, null);
                        return;
                    }
                }
                return;
            default:
                wjb wjbVar = (wjb) this.b;
                hd1 hd1Var = (hd1) this.c;
                File file = (File) obj;
                String str8 = (String) obj2;
                Long l = (Long) obj3;
                gkb gkbVar = wjbVar.S1;
                vjb vjbVar = gkbVar.Y0;
                if (vjbVar != null) {
                    vjbVar.P = false;
                    vjbVar.b();
                    vjb vjbVar2 = gkbVar.Y0;
                    vjbVar2.m(0L);
                    y0c y0cVar = vjbVar2.G;
                    if (y0cVar != null) {
                        y0cVar.setProgress(0L);
                    }
                }
                pgb pgbVar = gkbVar.L1;
                if (pgbVar != null) {
                    pgbVar.o0 = file;
                    pgbVar.p0 = str8;
                    pgbVar.q0 = l.longValue();
                    pgb pgbVar2 = gkbVar.L1;
                    pgbVar2.s0 = 0.0f;
                    pgbVar2.t0 = 1.0f;
                    pgbVar2.r0 = 0L;
                    pgbVar2.u0 = 1.0f;
                    gkbVar.t();
                    if (gkbVar.Y0 != null && (kjbVar = gkbVar.w1) != null) {
                        nx9 d0 = kjbVar.d0(gkbVar.L1.p0, true);
                        wjbVar.setHasRoundVideo(true);
                        gkbVar.Y0.s(gkbVar.L1, d0, true);
                        bm.r(hd1Var.h);
                        hd1Var.a.destroy(true, null);
                        d0.setDraw(false);
                        hd1Var.post(new hj9(hd1Var, d0, (byte) 27));
                        return;
                    }
                    hd1Var.a(false);
                    return;
                }
                return;
        }
    }
}
