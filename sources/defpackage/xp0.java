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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_phone_deleteGroupCallMessages;
import org.telegram.tlgen.TLMethod_phone_deleteGroupCallParticipantMessages;
import org.telegram.tlgen.TLMethod_wallet_fetchEncryptedSecretPhrasePart;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class xp0 implements xpc {
    public final byte a;
    public final Object b;
    public final Object c;

    public xp0(Object obj, Object obj2, byte b) {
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
        bnb bnbVar;
        long j3 = 0;
        String str2 = "NULL_ERROR";
        boolean z2 = true;
        String str3 = null;
        switch (this.a) {
            case 0:
                bq0 bq0Var = (bq0) this.b;
                vpc vpcVar = (vpc) this.c;
                Boolean bool = (Boolean) obj;
                pk0 pk0Var = (pk0) obj2;
                qk0 qk0Var = (qk0) obj3;
                bq0Var.getClass();
                if (pk0Var != null) {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            qk0Var = bq0Var.g(true);
                        }
                        String str4 = bq0Var.g;
                        if (qk0Var != null) {
                            str3 = !TextUtils.isEmpty(str4) ? new String(qk0Var.b.doFinal(Utilities.v(bq0Var.g)), StandardCharsets.UTF_8) : bq0Var.g;
                        } else if (!TextUtils.isEmpty(str4)) {
                            throw new RuntimeException("No cryptoObject found");
                        }
                    } catch (Exception e) {
                        zf4.g(e, true);
                        bool = Boolean.FALSE;
                    }
                }
                vpcVar.a(bool, str3);
                return;
            case 1:
                eb2 eb2Var = (eb2) this.b;
                View view = (View) this.c;
                eb2Var.getClass();
                eb2Var.G0 = ((Boolean) obj).booleanValue();
                eb2Var.I0 = ((Boolean) obj2).booleanValue();
                eb2Var.J0 = ((Boolean) obj3).booleanValue();
                vc0 vc0Var = eb2Var.e;
                if (eb2Var.G0) {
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
                ((gxb) view).setChecked(eb2Var.G0);
                eb2Var.v0(false, true);
                if (!eb2Var.P0) {
                    TLRPC.Chat chat = eb2Var.y0;
                    if (chat.forum != eb2Var.G0 || chat.forum_tabs != eb2Var.I0 || chat.forum_sidebar != eb2Var.J0) {
                        if (!bf2.T(chat) && eb2Var.G0) {
                            Context parentActivity = eb2Var.getParentActivity();
                            if (parentActivity == null) {
                                parentActivity = LaunchActivity.L1;
                            }
                            if (parentActivity == null) {
                                parentActivity = a.b;
                            }
                            if (parentActivity != null) {
                                de deVar = new de(3, null, parentActivity);
                                eb2Var.P0 = true;
                                deVar.r(250L);
                                eb2Var.getMessagesController().R(eb2Var.getParentActivity(), eb2Var.x0, eb2Var, new g92(eb2Var, deVar, (byte) 1), null);
                                return;
                            }
                            return;
                        }
                        TLRPC.Chat chat2 = eb2Var.y0;
                        if (chat2.forum_tabs != eb2Var.I0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (chat2.forum_sidebar == eb2Var.J0) {
                            z2 = false;
                        }
                        eb2Var.getMessagesController().r5(eb2Var.x0, eb2Var.G0, eb2Var.I0, eb2Var.J0);
                        TLRPC.Chat chat3 = eb2Var.y0;
                        chat3.forum = eb2Var.G0;
                        chat3.forum_tabs = eb2Var.I0;
                        chat3.forum_sidebar = eb2Var.J0;
                        if (z || z2) {
                            eb2Var.w0(z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                final c cVar = (c) this.b;
                vpc vpcVar2 = (vpc) this.c;
                TL_wallet.secretPhraseParts secretphraseparts = (TL_wallet.secretPhraseParts) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP = (TLRPC.InputCheckPasswordSRP) obj3;
                if (secretphraseparts == null) {
                    c.o("getSecretPhrase: no secret parts: ".concat((tL_error == null || (r1 = tL_error.text) == null) ? "NULL_ERROR" : "NULL_ERROR"));
                    if (tL_error != null && (str = tL_error.text) != null) {
                        str2 = str;
                    }
                    vpcVar2.a(null, str2);
                    return;
                }
                final p85 p85Var = new p85(vpcVar2, (byte) 0);
                ArrayList<Integer> arrayList = secretphraseparts.dcs;
                if (arrayList.size() <= 0) {
                    c.o("getSecretPhrase: no secret parts, zero dcs");
                    p85Var.a(null, "WALLET_SECRET_PARTS_EMPTY");
                    return;
                }
                final de deVar2 = new de(3, null, c.E());
                deVar2.r(500L);
                final long key_generate_temporary_private_key = ConferenceCall.key_generate_temporary_private_key();
                byte[] key_to_public_key = ConferenceCall.key_to_public_key(key_generate_temporary_private_key);
                final boolean[] zArr = new boolean[arrayList.size()];
                final TL_wallet.encryptedSecretPhrasePart[] encryptedsecretphrasepartArr = new TL_wallet.encryptedSecretPhrasePart[arrayList.size()];
                final TLRPC.TL_error[] tL_errorArr = new TLRPC.TL_error[arrayList.size()];
                for (final int i = 0; i < arrayList.size(); i++) {
                    final int intValue = arrayList.get(i).intValue();
                    c.V("getSecretPhrase: requesting " + i + " part from dc" + intValue);
                    TLMethod_wallet_fetchEncryptedSecretPhrasePart tLMethod_wallet_fetchEncryptedSecretPhrasePart = new TLMethod_wallet_fetchEncryptedSecretPhrasePart();
                    tLMethod_wallet_fetchEncryptedSecretPhrasePart.token = secretphraseparts.token;
                    tLMethod_wallet_fetchEncryptedSecretPhrasePart.public_key = key_to_public_key;
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(tLMethod_wallet_fetchEncryptedSecretPhrasePart, new tc((byte) 0), new vpc() {
                        @Override
                        public final void a(Object obj4, Object obj5) {
                            c cVar2 = c.this;
                            boolean[] zArr2 = zArr;
                            int i2 = i;
                            TL_wallet.encryptedSecretPhrasePart[] encryptedsecretphrasepartArr2 = encryptedsecretphrasepartArr;
                            TLRPC.TL_error[] tL_errorArr2 = tL_errorArr;
                            int i3 = intValue;
                            long j4 = key_generate_temporary_private_key;
                            p85 p85Var2 = p85Var;
                            de deVar3 = deVar2;
                            boolean z3 = true;
                            zArr2[i2] = true;
                            encryptedsecretphrasepartArr2[i2] = (TL_wallet.encryptedSecretPhrasePart) obj4;
                            tL_errorArr2[i2] = (TLRPC.TL_error) obj5;
                            c.V("getSecretPhrase: received " + i2 + " part from dc" + i3);
                            for (int i4 = 0; i4 < zArr2.length; i4++) {
                                if (!zArr2[i4]) {
                                    z3 = false;
                                }
                            }
                            if (!z3) {
                                return;
                            }
                            c.V("getSecretPhrase: received all parts");
                            p pVar = new p(cVar2, deVar3, p85Var2, (byte) 19);
                            for (int i5 = 0; i5 < encryptedsecretphrasepartArr2.length; i5++) {
                                TL_wallet.encryptedSecretPhrasePart encryptedsecretphrasepart = encryptedsecretphrasepartArr2[i5];
                                if (encryptedsecretphrasepart == null) {
                                    TLRPC.TL_error tL_error2 = tL_errorArr2[i5];
                                    StringBuilder m = nu9.m(i5, "getSecretPhrase: part ", ": ");
                                    String str5 = tL_error2.text;
                                    String str6 = "NULL_ERROR";
                                    if (str5 == null) {
                                        str5 = "NULL_ERROR";
                                    }
                                    m.append(str5);
                                    c.o(m.toString());
                                    String str7 = tL_error2.text;
                                    if (str7 != null) {
                                        str6 = str7;
                                    }
                                    pVar.a(null, str6);
                                    return;
                                } else if (encryptedsecretphrasepart.data.length < 33) {
                                    StringBuilder m2 = nu9.m(i5, "getSecretPhrase: part ", " length < 33 (len=");
                                    m2.append(encryptedsecretphrasepartArr2[i5].data.length);
                                    m2.append(")");
                                    c.o(m2.toString());
                                    pVar.a(null, "WALLET_PART_" + i5 + "_INVALID");
                                    return;
                                }
                            }
                            Utilities.d.b(new ph7(cVar2, encryptedsecretphrasepartArr2, j4, pVar, (byte) 8));
                        }
                    }, intValue, 0);
                }
                return;
            case 3:
                c cVar2 = (c) this.b;
                e7d e7dVar = (e7d) this.c;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP2 = (TLRPC.InputCheckPasswordSRP) obj3;
                if (tL_error2 != null) {
                    String str5 = tL_error2.text;
                    if (str5 == null) {
                        str5 = "NULL_ERROR";
                    }
                    c.o("failed to disable backup: ".concat(str5));
                    String str6 = tL_error2.text;
                    if (str6 != null) {
                        str2 = str6;
                    }
                    e7dVar.a(str2);
                    return;
                }
                cVar2.G0(walletState);
                e7dVar.a(null);
                return;
            case 4:
                c cVar3 = (c) this.b;
                a7d a7dVar = (a7d) this.c;
                TL_wallet.WalletState walletState2 = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP3 = (TLRPC.InputCheckPasswordSRP) obj3;
                if (tL_error3 != null) {
                    String str7 = tL_error3.text;
                    if (str7 != null) {
                        str2 = str7;
                    }
                    a7dVar.a(str2);
                    return;
                }
                cVar3.G0(walletState2);
                cVar3.f0();
                a7dVar.a(null);
                return;
            case 5:
                kf8 kf8Var = (kf8) this.b;
                ug6 ug6Var = (ug6) this.c;
                Boolean bool2 = (Boolean) obj;
                Boolean bool3 = (Boolean) obj3;
                int i2 = kf8Var.O;
                if (((Boolean) obj2).booleanValue()) {
                    TLMethod_phone_deleteGroupCallParticipantMessages tLMethod_phone_deleteGroupCallParticipantMessages = new TLMethod_phone_deleteGroupCallParticipantMessages();
                    tLMethod_phone_deleteGroupCallParticipantMessages.call = kf8Var.P;
                    tLMethod_phone_deleteGroupCallParticipantMessages.participant = pk7.u1(i2).l1(ug6Var.c);
                    tLMethod_phone_deleteGroupCallParticipantMessages.report_spam = bool2.booleanValue();
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_phone_deleteGroupCallParticipantMessages, null);
                    long j4 = ug6Var.c;
                    ArrayList arrayList2 = kf8Var.r;
                    ArrayList arrayList3 = kf8Var.s;
                    int i3 = 0;
                    boolean z3 = false;
                    while (i3 < arrayList2.size()) {
                        if (((ug6) arrayList2.get(i3)).c == j4) {
                            ug6 ug6Var2 = (ug6) arrayList2.get(i3);
                            j2 = j3;
                            int i4 = 0;
                            while (true) {
                                if (i4 < arrayList3.size()) {
                                    if (((vg6) arrayList3.get(i4)).f.contains(ug6Var2)) {
                                        ((vg6) arrayList3.get(i4)).f.remove(ug6Var2);
                                        if (((vg6) arrayList3.get(i4)).f.isEmpty()) {
                                            arrayList3.remove(i4);
                                            z3 = true;
                                        } else {
                                            kf8Var.l();
                                        }
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            arrayList2.remove(i3);
                            kf8Var.e.O(true);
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
                        Collections.sort(arrayList3, new t23(kf8Var));
                        kf8Var.n.O(true);
                        kf8Var.s();
                    }
                } else {
                    j = 0;
                    TLMethod_phone_deleteGroupCallMessages tLMethod_phone_deleteGroupCallMessages = new TLMethod_phone_deleteGroupCallMessages();
                    tLMethod_phone_deleteGroupCallMessages.call = kf8Var.P;
                    tLMethod_phone_deleteGroupCallMessages.messages.add(Integer.valueOf(ug6Var.a));
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_phone_deleteGroupCallMessages, null);
                    kf8Var.b(ug6Var.a);
                }
                if (bool3.booleanValue()) {
                    if (kf8Var.N >= j) {
                        pk7.u1(i2).u(kf8Var.N);
                        return;
                    } else {
                        pk7.u1(i2).c0(-kf8Var.N, pk7.u1(i2).l1(ug6Var.c), true, null);
                        return;
                    }
                }
                return;
            default:
                onb onbVar = (onb) this.b;
                hd1 hd1Var = (hd1) this.c;
                File file = (File) obj;
                String str8 = (String) obj2;
                Long l = (Long) obj3;
                xnb xnbVar = onbVar.S1;
                nnb nnbVar = xnbVar.Y0;
                if (nnbVar != null) {
                    nnbVar.P = false;
                    nnbVar.b();
                    nnb nnbVar2 = xnbVar.Y0;
                    nnbVar2.m(0L);
                    m5c m5cVar = nnbVar2.G;
                    if (m5cVar != null) {
                        m5cVar.setProgress(0L);
                    }
                }
                hkb hkbVar = xnbVar.L1;
                if (hkbVar != null) {
                    hkbVar.o0 = file;
                    hkbVar.p0 = str8;
                    hkbVar.q0 = l.longValue();
                    hkb hkbVar2 = xnbVar.L1;
                    hkbVar2.s0 = 0.0f;
                    hkbVar2.t0 = 1.0f;
                    hkbVar2.r0 = 0L;
                    hkbVar2.u0 = 1.0f;
                    xnbVar.t();
                    if (xnbVar.Y0 != null && (bnbVar = xnbVar.w1) != null) {
                        k0a d0 = bnbVar.d0(xnbVar.L1.p0, true);
                        onbVar.setHasRoundVideo(true);
                        xnbVar.Y0.s(xnbVar.L1, d0, true);
                        bm.r(hd1Var.h);
                        hd1Var.a.destroy(true, null);
                        d0.setDraw(false);
                        hd1Var.post(new ay9(hd1Var, d0, (byte) 3));
                        return;
                    }
                    hd1Var.a(false);
                    return;
                }
                return;
        }
    }
}
