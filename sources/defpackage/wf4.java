package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.opengl.GLES20;
import android.text.TextUtils;
import android.util.Pair;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class wf4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public wf4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, kfc kfcVar) {
        this.a = (byte) 13;
        this.d = importedWalletProof;
        this.b = exc;
        this.c = kfcVar;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int[] iArr;
        File file;
        int i3;
        String str;
        boolean z;
        e1d e1dVar;
        byte b = this.a;
        Bitmap bitmap = null;
        byte[] bArr = null;
        r8 = null;
        r8 = null;
        r8 = null;
        int[] iArr2 = null;
        Bitmap decodeFile = null;
        Pair pair = null;
        bitmap = null;
        int i4 = 0;
        r9 = false;
        boolean z2 = false;
        r9 = false;
        r9 = false;
        boolean z3 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ?? r0 = (rg4) obj3;
                TLObject tLObject = (TLObject) obj;
                r0.getClass();
                rg4.x0((TLRPC.TL_error) obj2, r0, d41.b0(r0));
                if (tLObject instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    ye7.f1().edit().putBoolean("n_0", true).apply();
                    r0.getMessagesController().l3(true, null);
                    TL_chatlists.TL_chatlists_exportedChatlistInvite tL_chatlists_exportedChatlistInvite = (TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject;
                    nf4 nf4Var = new nf4(r0.r, tL_chatlists_exportedChatlistInvite.invite);
                    nf4Var.y = new rf4(r0, (byte) 3);
                    nf4Var.x = new rf4(r0, (byte) 4);
                    r0.presentFragment(nf4Var);
                    hm.d3(new vf4(r0, tL_chatlists_exportedChatlistInvite, (byte) 1), 200L);
                    return;
                }
                return;
            case 1:
                eg4 eg4Var = (eg4) obj3;
                TLObject tLObject2 = (TLObject) obj;
                e eVar = eg4Var.r1;
                rg4.x0((TLRPC.TL_error) obj2, eVar, new d41(eg4Var.V1, null));
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    ye7.f1().edit().putBoolean("n_0", true).apply();
                    eg4Var.dismiss();
                    eVar.getMessagesController().l3(true, null);
                    eVar.presentFragment(new nf4(eg4Var.T1, ((TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject2).invite));
                    return;
                }
                return;
            case 2:
                lg4 lg4Var = (lg4) obj3;
                jg4 jg4Var = (jg4) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    d41.b0(lg4Var.a).t(nd6.M0(2131743502, null), null).j();
                    hm.r(jg4Var);
                    return;
                }
                return;
            case 3:
                vg4 vg4Var = (vg4) obj3;
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                yg4 yg4Var = vg4Var.K;
                int[] iArr3 = yg4Var.U0;
                if (iArr3 != null) {
                    i = iArr3[(!yg4Var.g1 ? 1 : 0) == true ? 1 : 0];
                } else {
                    i = 0;
                }
                GLES20.glBindFramebuffer(36160, i);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, yg4Var.g(!vg4Var.U ? 1 : 0), 0);
                GLES20.glClear(0);
                int i5 = vg4Var.V;
                if (i5 != 0 && (i2 = vg4Var.W) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i5 * i2) << 2);
                    GLES20.glReadPixels(0, 0, vg4Var.V, vg4Var.W, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(vg4Var.V, vg4Var.W, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                return;
            case 4:
                ie ieVar = (ie) obj2;
                ee7 ee7Var = (ee7) obj;
                FiltersSetupActivity filtersSetupActivity = ((ni4) obj3).e;
                if (ieVar != null) {
                    try {
                        ieVar.dismiss();
                    } catch (Exception e) {
                        fd4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().t4(ee7Var);
                nh7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.c(new sa7(messagesStorage, ee7Var, (byte) 21));
                return;
            case 5:
                so4 so4Var = (so4) obj3;
                so4Var.u2 = -1;
                v31 I = d41.b0((e) obj2).I(2131624052, nd6.a0(null, null, 2131750591, so4Var.X1), nd6.G(((ArrayList) obj).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                so4Var.v2 = true;
                so4Var.dismiss();
                so4Var.r1.getMessagesController().j2(so4Var.T1);
                return;
            case 6:
                so4 so4Var2 = (so4) obj3;
                so4Var2.u2 = so4Var2.r1.getConnectionsManager().sendRequest((TLObject) obj, new sx3(so4Var2, (Pair) obj2, (byte) 6));
                return;
            case 7:
                yu4 yu4Var = (yu4) obj3;
                String str2 = (String) obj;
                float f = yu4Var.L;
                if (obj2 != null) {
                    int min = (int) Math.min(hm.q.x / 3.0f, hm.L(330.0f));
                    if (obj2 instanceof lq6) {
                        lq6 lq6Var = (lq6) obj2;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        yu4Var.c(lq6Var, options);
                        zab.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = yu4Var.c(lq6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (lq6Var.T == 0 && lq6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = lme.b(c, true);
                                lq6Var.T = iArr2[0];
                                lq6Var.U = iArr2[1];
                            } else {
                                int i6 = lq6Var.T;
                                if (i6 != 0 && (i3 = lq6Var.U) != 0) {
                                    iArr2 = new int[]{i6, i3};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if ((obj2 instanceof zab) && (file = ((zab) obj2).O0) != null) {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        zab.B(options2, min);
                        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options2.inDither = true;
                        options2.inJustDecodeBounds = false;
                        decodeFile = BitmapFactory.decodeFile(file.getPath(), options2);
                        iArr = null;
                    } else {
                        iArr = null;
                    }
                    pair = new Pair(decodeFile, iArr);
                }
                hm.c3(new wf4(yu4Var, str2, pair, (byte) 8));
                return;
            case 8:
                yu4 yu4Var2 = (yu4) obj3;
                String str3 = (String) obj2;
                Pair pair2 = (Pair) obj;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str3 != null) {
                        yu4.g0.put(str3, bitmap2);
                        HashMap hashMap = yu4.f0;
                        Integer num = (Integer) hashMap.get(str3);
                        if (num != null) {
                            hashMap.put(str3, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str3, 1);
                        }
                    }
                    if (!TextUtils.equals(str3, yu4Var2.S)) {
                        yu4.d(str3);
                        return;
                    }
                    yu4Var2.a = bitmap2;
                    ?? r1 = yu4Var2.d;
                    if (iArr4 == null) {
                        r1.setShader(null);
                        yu4Var2.e = null;
                    } else {
                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                        yu4Var2.e = linearGradient;
                        r1.setShader(linearGradient);
                    }
                    yu4Var2.h();
                    yu4Var2.invalidate();
                    return;
                }
                return;
            case 9:
                bv4 bv4Var = (bv4) obj3;
                TLObject tLObject3 = (TLObject) obj;
                ye7 ye7Var = (ye7) obj2;
                bv4Var.r = true;
                bv4Var.d = false;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    ye7Var.k4(tL_contacts_resolvedPeer.users, false);
                    ye7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    nh7.a0(bv4Var.x.a).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                    bv4Var.E();
                    return;
                }
                return;
            case 10:
                uy4 uy4Var = (uy4) obj3;
                TLObject tLObject4 = (TLObject) obj;
                if (TextUtils.equals(uy4Var.k2, (String) obj2)) {
                    uy4Var.l2 = -1;
                    uy4Var.f2.clear();
                    uy4Var.g2.clear();
                    if (tLObject4 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject4;
                        ye7 t1 = ye7.t1(uy4Var.a);
                        t1.k4(tL_contacts_found.users, false);
                        t1.d4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        uy4Var.Z0(tL_contacts_found.my_results, hashSet);
                        uy4Var.Z0(tL_contacts_found.results, hashSet);
                    }
                    uy4Var.i2.O(true);
                    return;
                }
                return;
            case 11:
                rz4 rz4Var = (rz4) obj3;
                kf9 kf9Var = (kf9) obj2;
                bw5 bw5Var = (bw5) obj;
                x05 x05Var = rz4Var.D2;
                if (x05Var == null) {
                    rz4Var.R();
                    x05Var = new x05(rz4Var.Z0, swd.l(rz4Var.J0), rz4Var.J0, hm.L(6.0f));
                    rz4Var.D2 = x05Var;
                }
                if (!x05Var.f(kf9Var, kf9Var.getContent(), false, rz4Var.R(), bw5Var)) {
                    bw5Var.a0();
                    return;
                }
                return;
            case 12:
                c cVar = (c) obj3;
                o45 o45Var = (o45) obj;
                if (cVar.Q.get((String) obj2) == o45Var) {
                    o45Var.e = true;
                    ArrayList arrayList = o45Var.f;
                    cVar.y0(o45Var);
                    int size = arrayList.size();
                    while (i4 < size) {
                        Object obj4 = arrayList.get(i4);
                        i4++;
                        ((rfc) obj4).a(o45Var);
                    }
                    arrayList.clear();
                    cVar.T();
                    return;
                }
                return;
            case 13:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj3;
                Exception exc = (Exception) obj2;
                kfc kfcVar = (kfc) obj;
                if (importedWalletProof == null) {
                    StringBuilder sb = new StringBuilder("failed to prove: ");
                    String str4 = "PROOF_ERROR";
                    if (exc == null || exc.getMessage() == null) {
                        str = "PROOF_ERROR";
                    } else {
                        str = exc.getMessage();
                    }
                    sb.append(str);
                    c.n(sb.toString(), exc);
                    if (exc != null && exc.getMessage() != null) {
                        str4 = exc.getMessage();
                    }
                    kfcVar.a(null, str4);
                    return;
                }
                c.P("proof done");
                kfcVar.a(importedWalletProof, null);
                return;
            case 14:
                ((n65) obj3).f = false;
                ((gl3) obj2).a((String) obj);
                return;
            case 15:
                s65 s65Var = (s65) obj3;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj2;
                s65Var.getClass();
                p72 p72Var = new p72((rfc) obj, (byte) 2);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (!s65Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        p72Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    gu guVar = new gu(s65Var, tonconnectsession, p72Var, (byte) 20);
                    if (tonconnectsession.closed) {
                        guVar.a(null);
                        return;
                    } else {
                        s65Var.b.A0(new wf4(s65Var, guVar, tonconnectsession, (byte) 18));
                        return;
                    }
                }
                p72Var.a("Missing TON Connect session data");
                return;
            case 16:
                ((wf2) obj3).a((TL_wallet.inputTonConnectOauthSession) obj2, (String) obj);
                return;
            case 17:
                o65 o65Var = (o65) obj2;
                c61 c61Var = (c61) obj;
                if (!((ak3) obj3).canScrollVertically(1)) {
                    o65Var.p = true;
                }
                if (o65Var.p && !o65Var.m && !o65Var.n) {
                    z3 = true;
                }
                c61Var.setEnabled(z3);
                return;
            case 18:
                s65 s65Var2 = (s65) obj3;
                gu guVar2 = (gu) obj2;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                c cVar2 = s65Var2.b;
                String x = cVar2.x();
                byte[] D = cVar2.D();
                if (D != null) {
                    bArr = (byte[]) D.clone();
                }
                byte[] bArr2 = bArr;
                if (x != null && bArr2 != null) {
                    cVar2.E(true, false, false, new pn1(s65Var2, guVar2, tonconnectsession2, x, bArr2, (byte) 5));
                    return;
                } else {
                    guVar2.a("Wallet is not ready");
                    return;
                }
            case 19:
                s65 s65Var3 = (s65) obj3;
                n65 n65Var = (n65) obj2;
                s65Var3.getClass();
                gl3 gl3Var = new gl3((g65) obj, (byte) 14);
                TL_wallet.tonConnectSession tonconnectsession3 = n65Var.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (n65Var.f) {
                        gl3Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    n65Var.f = true;
                    s65Var3.b.A0(new bp1(s65Var3, n65Var, gl3Var, tonconnectsession3, (byte) 28));
                    return;
                }
                gl3Var.a("The dApp manifest is unavailable or the session is closed");
                return;
            case 20:
                boolean[] zArr = (boolean[]) obj2;
                d75 d75Var = (d75) obj;
                g75.a.remove((ru) obj3);
                if (!zArr[0]) {
                    zArr[0] = true;
                    d41.c0(nd6.M0(2131742558, null));
                    d75Var.a();
                    return;
                }
                return;
            case 21:
                f75 f75Var = (f75) obj3;
                c61 c61Var2 = (c61) obj2;
                c61 c61Var3 = (c61) obj;
                boolean a = f75Var.a();
                if (!a && !f75Var.d) {
                    z = true;
                } else {
                    z = false;
                }
                c61Var2.setEnabled(z);
                if (!a && !f75Var.d) {
                    z2 = true;
                }
                c61Var3.setEnabled(z2);
                return;
            case 22:
                j75 j75Var = (j75) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject5 = (TLObject) obj;
                if (tL_error != null) {
                    j75Var.a.b(false);
                    d41.e0(tL_error);
                    return;
                } else if (tLObject5 instanceof TLRPC.TL_boolFalse) {
                    j75Var.a.b(false);
                    yqb.x(null, 2131743502, d41.b0(j75Var), null);
                    return;
                } else {
                    j75Var.finishFragment();
                    return;
                }
            case 23:
                gd5 gd5Var = (gd5) obj3;
                ec5 ec5Var = (ec5) obj2;
                ec5 ec5Var2 = (ec5) obj;
                ValueAnimator valueAnimator = gd5Var.O0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                ec5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new ed5(gd5Var, ec5Var, (byte) 3)).setDuration(100L).start();
                if (ec5Var2 != null) {
                    ec5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new cc5(ec5Var2, (byte) 3)).start();
                    return;
                }
                return;
            case 24:
                je5 je5Var = (je5) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                le5 le5Var = je5Var.J;
                ky9 ky9Var = je5Var.f;
                if (je5Var.n) {
                    je5Var.h = null;
                    je5Var.d = arrayList2;
                    je5Var.e = arrayList3;
                    ky9Var.f(arrayList2, null);
                    le5Var.u0(je5Var.I);
                    je5Var.f();
                    if (je5Var.n && !ky9Var.e() && je5Var.b() == 0) {
                        le5Var.s.e(false, true);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                cn0 cn0Var = (cn0) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                String str5 = (String) obj;
                ArrayList arrayList5 = new ArrayList();
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    n11 n11Var = (n11) arrayList4.get(i7);
                    if (cn0.n(n11Var.c, str5) || ((e1dVar = n11Var.d) != null && (cn0.n(e1dVar.c, str5) || cn0.n(n11Var.d.d, str5)))) {
                        arrayList5.add(n11Var);
                    }
                }
                hm.c3(new hi5(cn0Var, arrayList5, (byte) 0));
                return;
            case 26:
                String str6 = (String) obj2;
                kc4 kc4Var = (kc4) obj;
                dp5 dp5Var = ((mo5) obj3).b;
                HashMap hashMap2 = dp5Var.h;
                ?? r2 = dp5Var.i;
                ro5 ro5Var = (ro5) hashMap2.remove(str6);
                if (ro5Var != null) {
                    ArrayList arrayList6 = ro5Var.v;
                    dp5Var.g.remove(str6);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                        String str7 = (String) ro5Var.x.get(i8);
                        String str8 = (String) ro5Var.y.get(i8);
                        int intValue = ((Integer) ro5Var.z.get(i8)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i8);
                        int intValue2 = ((Integer) ro5Var.w.get(i8)).intValue();
                        ro5 ro5Var2 = (ro5) r2.get(str7);
                        if (ro5Var2 == null) {
                            ro5Var2 = new ro5(dp5Var);
                            ro5Var2.a = ro5Var.a;
                            ro5Var2.h = ro5Var.h;
                            ro5Var2.o = ro5Var.o;
                            ro5Var2.p = kc4Var.e();
                            ro5Var2.j = ro5Var.j;
                            ro5Var2.c = ro5Var.c;
                            ro5Var2.d = str7;
                            ro5Var2.i = ro5Var.i;
                            ro5Var2.m = intValue;
                            ro5Var2.g = ro5Var.g;
                            ro5Var2.r = ro5Var.r;
                            ro5Var2.u = new so5(dp5Var, ro5Var2);
                            ro5Var2.f = str8;
                            ro5Var2.l = ro5Var.l;
                            ro5Var2.n = ro5Var.n;
                            r2.put(str7, ro5Var2);
                            dp5Var.j.add(dp5.j(str7));
                            arrayList7.add(ro5Var2.u);
                        }
                        ro5Var2.a(imageReceiver, str7, str8, intValue, intValue2);
                    }
                    for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                        so5 so5Var = (so5) arrayList7.get(i9);
                        ro5 ro5Var3 = so5Var.c;
                        if (ro5Var3.m == 1) {
                            dp5Var.q.c(so5Var);
                        } else {
                            yx2 yx2Var = dp5Var.p;
                            boolean z4 = ro5Var3.a;
                            if (!z4) {
                                yx2Var.getClass();
                                so5Var = new eq3(z4 ? 1 : 0, so5Var);
                            }
                            ((dq3) yx2Var.b).execute(so5Var);
                        }
                    }
                    return;
                }
                return;
            case 27:
                ((so5) obj3).c.c((Drawable) obj2, (String) obj);
                return;
            case 28:
                tt5 tt5Var = (tt5) obj3;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) obj2;
                String str9 = (String) obj;
                if (!tt5Var.N) {
                    tt5Var.f.setText(tL_langPackString.value);
                    ye7.f1().edit().putString("language_showed2", str9.toLowerCase()).apply();
                    return;
                }
                return;
            default:
                zt5 zt5Var = (zt5) obj3;
                ArrayList arrayList8 = (ArrayList) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                if (zt5Var.h) {
                    zt5Var.d = arrayList8;
                    zt5Var.e = arrayList9;
                    zt5Var.f();
                    zt5Var.n.r.e(false, true);
                    return;
                }
                return;
        }
    }

    public wf4(Object obj, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.c = tLObject;
        this.b = obj2;
    }

    public wf4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }
}
