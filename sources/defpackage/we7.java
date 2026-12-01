package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
public final class we7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public we7(w98 w98Var, View view, k99 k99Var, boolean z, boolean z2) {
        this.a = (byte) 10;
        this.c = w98Var;
        this.d = view;
        this.e = k99Var;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        char c;
        int size;
        boolean z;
        boolean z2;
        fl6 fl6Var;
        boolean z3;
        Integer num;
        int i2;
        int i3;
        int i4;
        ArrayList arrayList;
        Integer num2;
        Integer num3;
        Integer num4;
        int i5;
        int i6;
        byte[] bArr;
        byte[] bArr2;
        ?? r13;
        long h;
        boolean z4;
        int i7;
        int i8;
        boolean z5;
        Bitmap.CompressFormat compressFormat;
        boolean z6;
        String[] split;
        Object obj = null;
        Boolean bool = null;
        r9 = null;
        byte[] bArr3 = null;
        switch (this.a) {
            case 0:
                fg7 fg7Var = (fg7) this.c;
                boolean z7 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                if (z7) {
                    i = 0;
                    fg7Var.getNotificationCenter().k(2, 64);
                } else {
                    i = 0;
                }
                fg7Var.z5(i, -updates.chat_id, arrayList2);
                fg7Var.getNotificationCenter().k(3, new Object[i]);
                return;
            case 1:
                jf7 jf7Var = (jf7) this.c;
                TLObject tLObject = (TLObject) this.e;
                boolean z8 = this.b;
                int i9 = jf7Var.a;
                ArrayList arrayList3 = jf7Var.e;
                if (((int[]) this.d)[0] == jf7Var.f) {
                    jf7Var.c = false;
                    jf7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        fg7.s1(i9).c4(messages_chats.chats, false);
                        if (z8) {
                            arrayList3.clear();
                        }
                        arrayList3.addAll(messages_chats.chats);
                        if (messages_chats instanceof TLRPC.TL_messages_chatsSlice) {
                            size = messages_chats.count;
                        } else {
                            size = messages_chats.chats.size();
                        }
                        jf7Var.g = size;
                        if (arrayList3.size() >= jf7Var.g) {
                            z = true;
                        } else {
                            z = false;
                        }
                        jf7Var.d = z;
                        c = 1;
                    } else {
                        c = 1;
                        jf7Var.d = true;
                    }
                    kr7 f = kr7.f(i9);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(jf7Var.b);
                    objArr[c] = jf7Var;
                    f.k(242, objArr);
                    return;
                }
                return;
            case 2:
                ((ui7) this.c).o1((List) this.d, (List) this.e, this.b);
                return;
            case 3:
                mq7 mq7Var = (mq7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                dn1 dn1Var = (dn1) this.e;
                boolean z9 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    mq7Var.a().j4(tL_contacts_resolvedPeer.users, false);
                    mq7Var.a().c4(tL_contacts_resolvedPeer.chats, false);
                    long n = bh3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        obj = mq7Var.a().X1(Long.valueOf(n));
                    } else {
                        obj = mq7Var.a().M0(Long.valueOf(-n));
                    }
                } else {
                    mq7Var.getClass();
                }
                dn1Var.a(obj, Boolean.valueOf(z9));
                return;
            case 4:
                lt7 lt7Var = (lt7) this.c;
                fl6 fl6Var2 = (fl6) this.d;
                boolean z10 = this.b;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = lt7Var.b;
                fl6 fl6Var3 = lt7Var.c;
                fl6 fl6Var4 = lt7Var.f;
                int i10 = lt7Var.J;
                lt7Var.getAccountInstance().d();
                Integer num5 = 0;
                int i11 = 0;
                while (i11 < fl6Var2.m()) {
                    long j = fl6Var2.j(i11);
                    SparseArray sparseArray = (SparseArray) fl6Var3.f(j);
                    if (sparseArray == null) {
                        fl6Var = fl6Var2;
                        z3 = z10;
                        num = num5;
                        i2 = i11;
                    } else {
                        ArrayList arrayList6 = (ArrayList) fl6Var2.f(j);
                        int size2 = arrayList6.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            fl6 fl6Var5 = fl6Var2;
                            int intValue = ((Integer) arrayList6.get(i12)).intValue();
                            boolean z11 = z10;
                            z77 z77Var = (z77) sparseArray.get(intValue);
                            Integer num6 = num5;
                            if (z77Var == null || z77Var.J || (z11 && !z77Var.I)) {
                                i3 = i11;
                                i4 = size2;
                                arrayList = arrayList6;
                            } else {
                                i3 = i11;
                                long B0 = z77.B0(z77Var.k);
                                Integer num7 = (Integer) fl6Var4.f(B0);
                                if (num7 == null) {
                                    num2 = num6;
                                } else {
                                    num2 = num7;
                                }
                                int intValue2 = num2.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    i4 = size2;
                                    lt7Var.e.l(B0);
                                    Integer num8 = num2;
                                    arrayList = arrayList6;
                                    num3 = num8;
                                    num4 = num6;
                                } else {
                                    i4 = size2;
                                    Integer num9 = num2;
                                    arrayList = arrayList6;
                                    num3 = num9;
                                    num4 = valueOf;
                                }
                                if (!num4.equals(num3)) {
                                    Integer num10 = num3;
                                    if (!lt7Var.getMessagesController().n2(B0)) {
                                        boolean v2 = lt7Var.getMessagesController().v2(B0);
                                        int i13 = lt7Var.J;
                                        if (v2) {
                                            if (num10.intValue() > 0) {
                                                i5 = 1;
                                            } else {
                                                i5 = 0;
                                            }
                                            int i14 = i13 - i5;
                                            lt7Var.J = i14;
                                            if (num4.intValue() > 0) {
                                                i6 = 1;
                                            } else {
                                                i6 = 0;
                                            }
                                            lt7Var.J = i14 + i6;
                                        } else {
                                            int intValue3 = i13 - num10.intValue();
                                            lt7Var.J = intValue3;
                                            lt7Var.J = num4.intValue() + intValue3;
                                        }
                                    }
                                    fl6Var4.k(B0, num4);
                                }
                                if (num4.intValue() == 0) {
                                    fl6Var4.l(B0);
                                    lt7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList5.remove(z77Var);
                                lt7Var.a.remove(z77Var);
                                if (lt7.y(z77Var)) {
                                    lt7Var.K--;
                                }
                                arrayList4.add(z77Var);
                            }
                            i12++;
                            num5 = num6;
                            i11 = i3;
                            fl6Var2 = fl6Var5;
                            z10 = z11;
                            size2 = i4;
                            arrayList6 = arrayList;
                        }
                        fl6Var = fl6Var2;
                        z3 = z10;
                        num = num5;
                        i2 = i11;
                        if (sparseArray.size() == 0) {
                            fl6Var3.l(j);
                        }
                    }
                    i11 = i2 + 1;
                    num5 = num;
                    fl6Var2 = fl6Var;
                    z10 = z3;
                }
                if (!arrayList4.isEmpty()) {
                    gl.d3(new at7(lt7Var, arrayList4, (byte) 1));
                }
                if (i10 != lt7Var.J) {
                    if (!lt7Var.L) {
                        arrayList5.clear();
                        lt7Var.Z(lt7Var.L);
                    } else {
                        if (lt7Var.M > lt7Var.getConnectionsManager().getCurrentTime()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        lt7Var.Q(z2);
                    }
                    gl.d3(new et7(lt7Var, fl6Var4.m(), (byte) 1));
                }
                lt7Var.L = false;
                if (lt7Var.S) {
                    lt7Var.S(lt7Var.t());
                    return;
                }
                return;
            case 5:
                s18 s18Var = (s18) this.c;
                boolean z12 = this.b;
                s18Var.f.f(new q18(s18Var, (px) this.d, (byte) 0));
                s18Var.f.f(new q18(s18Var, (px) this.e, (byte) 0));
                s18Var.E = z12;
                return;
            case 6:
                w48 w48Var = (w48) this.c;
                boolean z13 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                h58 h58Var = w48Var.e;
                h58Var.e1 = ((TL_account.passwordSettings) this.d).email;
                if (z13) {
                    h58Var.f1 = h58Var.Q0;
                }
                byte[] bArr5 = h58Var.d1;
                byte[] bArr6 = h58Var.f1;
                if (bArr5 != null && bArr5.length == 32) {
                    byte[] bArr7 = new byte[32];
                    System.arraycopy(bArr6, 0, bArr7, 0, 32);
                    byte[] bArr8 = new byte[16];
                    System.arraycopy(bArr6, 32, bArr8, 0, 16);
                    byte[] bArr9 = new byte[32];
                    System.arraycopy(bArr5, 0, bArr9, 0, 32);
                    Utilities.b(bArr9, bArr7, bArr8, 0, 32, 0, 0);
                    bArr3 = bArr9;
                }
                if (h58.R0(bArr3, Long.valueOf(h58Var.c1)) && bArr4.length != 0 && h58Var.c1 != 0) {
                    if (h58Var.c == 0) {
                        ConnectionsManager.getInstance(h58.x0(h58Var)).sendRequest(new TL_account.getAllSecureValues(), new t48(w48Var, (byte) 1));
                        return;
                    } else {
                        w48Var.a();
                        return;
                    }
                } else if (z13) {
                    yfc.h(h58.w0(h58Var)).t();
                    h58Var.O0 = (byte) 0;
                    h58Var.U1();
                    return;
                } else {
                    TL_account.authorizationForm authorizationform = h58Var.E;
                    if (authorizationform != null) {
                        authorizationform.values.clear();
                        h58Var.E.errors.clear();
                    }
                    byte[] bArr10 = h58Var.d1;
                    if (bArr10 != null && bArr10.length != 0) {
                        w48Var.b();
                        return;
                    } else {
                        Utilities.e.c(new yg7(w48Var, w48Var.b, w48Var.d, (byte) 23));
                        return;
                    }
                }
            case 7:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z14 = this.b;
                h58 h58Var2 = ((w48) this.c).e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    h58Var2.K = password;
                    TwoStepVerificationActivity.e0(password);
                    h58Var2.D1(z14);
                    return;
                }
                return;
            case 8:
                w48 w48Var2 = (w48) this.c;
                String str = (String) this.e;
                boolean z15 = this.b;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) ((TLObject) this.d);
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings.secure_settings;
                h58 h58Var3 = w48Var2.e;
                if (tL_secureSecretSettings != null) {
                    h58Var3.d1 = tL_secureSecretSettings.secure_secret;
                    h58Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        h58Var3.f1 = Utilities.s(bArr, gl.h1(str), bArr);
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                        byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                        h58Var3.f1 = Utilities.m(gl.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                        bArr2 = bArr11;
                        gl.d3(new we7(w48Var2, passwordsettings, z15, bArr2, (byte) 6));
                        return;
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                        gl.d3(new ja7(w48Var2, (byte) 28));
                        return;
                    } else {
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = h58Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        h58Var3.f1 = Utilities.m(gl.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    h58Var3.d1 = null;
                    h58Var3.c1 = 0L;
                }
                bArr2 = bArr;
                gl.d3(new we7(w48Var2, passwordsettings, z15, bArr2, (byte) 6));
                return;
            case 9:
                p pVar = (p) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                boolean z16 = this.b;
                pVar.getClass();
                if (tL_error2 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject4;
                    pVar.b0 = password2;
                    TwoStepVerificationActivity.e0(password2);
                    pVar.F0(z16);
                    return;
                }
                return;
            case 10:
                w98 w98Var = (w98) this.c;
                k99 k99Var = (k99) this.e;
                boolean z17 = this.b;
                ua8 ua8Var = w98Var.a;
                ij.X(ua8Var.s2, ua8Var.r1, 1, new lw1(w98Var, z17, k99Var, (View) this.d));
                return;
            case 11:
                e eVar = (e) this.d;
                boolean z18 = this.b;
                bn9 bn9Var = (bn9) this.e;
                String trim = ((EditTextBoldCursor) this.c).getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    rn9.k(eVar, z18, new sc8(bn9Var, trim, (byte) 23));
                    return;
                }
                return;
            case 12:
                zt9 zt9Var = (zt9) this.c;
                ts9 ts9Var = (ts9) this.d;
                boolean z19 = this.b;
                vt9 vt9Var = (vt9) this.e;
                long j2 = zt9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    ts9Var.g();
                    h = ts9Var.h();
                    js9 js9Var = zt9Var.m;
                    ?? sb = new StringBuilder("active output finalized: size=");
                    r13 = ts9Var.a.length();
                    sb.append(r13);
                    sb.append(", durationMs=");
                    sb.append(h);
                    sb.append(", elapsedMs=");
                    sb.append(zt9.f(nanoTime));
                    js9Var.b(sb.toString());
                    zt9Var.g();
                    if (h > j2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                } catch (Exception e) {
                    e = e;
                    r13 = zt9Var;
                }
                try {
                    if (z19 && !z4) {
                        File file = ts9Var.a;
                        ?? r0 = zt9Var.k;
                        ?? ot9Var = new ot9(zt9Var, vt9Var, file, h, true);
                        r0.execute(ot9Var);
                        zt9Var = ot9Var;
                    } else {
                        File file2 = ts9Var.a;
                        try {
                            synchronized (ts9Var) {
                                try {
                                    i7 = ts9Var.t;
                                } finally {
                                    th = th;
                                    File file3 = file2;
                                    while (true) {
                                        try {
                                            try {
                                            } catch (Throwable th) {
                                                th = th;
                                                q3f.c(file3);
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    }
                                }
                            }
                            long min = Math.min(j2, h);
                            if (z4) {
                                i8 = 1;
                            } else {
                                i8 = 2;
                            }
                            zt9Var.u(file2, i7, 0L, min, z19, i8);
                            q3f.c(file2);
                            zt9Var = zt9Var;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                    return;
                } catch (Exception e2) {
                    e = e2;
                    r13.i.post(new mt9(r13, e, (byte) 2));
                    return;
                }
            case 13:
                hca hcaVar = (hca) this.c;
                jca jcaVar = (jca) this.e;
                boolean z20 = this.b;
                hcaVar.a = kca.B(((k5) this.d).a).z(jcaVar.c, jcaVar.a, jcaVar.x);
                if (z20 && jcaVar.r) {
                    new File(jcaVar.c).delete();
                }
                hcaVar.c.countDown();
                return;
            case 14:
                zea zeaVar = (zea) this.c;
                b13 b13Var = (b13) this.d;
                m64 m64Var = (m64) this.e;
                boolean z21 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                zeaVar.b.e(b13Var, m64Var.a, z21);
                return;
            case 15:
                w1b w1bVar = (w1b) this.c;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z22 = this.b;
                ArrayList arrayList7 = w1bVar.l;
                int i15 = w1bVar.a;
                if (((int[]) this.d)[0] == w1bVar.m) {
                    w1bVar.i = false;
                    w1bVar.m = -1;
                    if (tLObject5 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject5;
                        fg7.s1(i15).j4(tL_payments_savedStarGifts.users, false);
                        fg7.s1(i15).c4(tL_payments_savedStarGifts.chats, false);
                        if (z22) {
                            arrayList7.clear();
                        }
                        arrayList7.addAll(tL_payments_savedStarGifts.gifts);
                        w1bVar.k = tL_payments_savedStarGifts.next_offset;
                        w1bVar.n = tL_payments_savedStarGifts.count;
                        if ((tL_payments_savedStarGifts.flags & 2) != 0) {
                            bool = Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled);
                        }
                        w1bVar.h = bool;
                        if (arrayList7.size() <= w1bVar.n && w1bVar.k != null) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        w1bVar.j = z5;
                    } else {
                        w1bVar.j = true;
                    }
                    kr7.f(i15).k(232, Long.valueOf(w1bVar.b), w1bVar);
                    return;
                }
                return;
            case 16:
                TLObject tLObject6 = (TLObject) this.d;
                boolean z23 = this.b;
                hd hdVar = (hd) this.e;
                q9b q9bVar = ((f9b) this.c).a;
                if (tLObject6 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    nv6.d0(yfc.t0).M1(tL_messages_stickerSet, true);
                    if (z23) {
                        nv6.d0(yfc.t0).i2(null, tLObject6, 0, null, false, false);
                    } else {
                        q9bVar.I1 = tL_messages_stickerSet;
                        q9bVar.G0();
                        q9bVar.O0();
                    }
                }
                hdVar.dismiss();
                return;
            case 17:
                zcb zcbVar = (zcb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z24 = this.b;
                Runnable runnable = (Runnable) this.e;
                zcbVar.getClass();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(zcbVar.Z0);
                    if (z24) {
                        compressFormat = Bitmap.CompressFormat.WEBP;
                    } else {
                        compressFormat = Bitmap.CompressFormat.JPEG;
                    }
                    bitmap.compress(compressFormat, 90, fileOutputStream);
                } catch (Exception e3) {
                    zd4.g(e3, false);
                    if (z24) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(zcbVar.Z0));
                        } catch (Exception e4) {
                            zd4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                gl.d3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                ysb ysbVar = (ysb) this.d;
                boolean z25 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    zsb.f0 = zsb.km.get(zsb.g5, -1);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        String str2 = strArr[0];
                        zsb.g0 = str2;
                        String absolutePath = t0d.d(str2).getAbsolutePath();
                        try {
                            String str3 = ysbVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(ysbVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        ysbVar.c = absolutePath;
                        Uri parse = Uri.parse(zsb.g0);
                        ysbVar.e = parse.getQueryParameter("slug");
                        String queryParameter = parse.getQueryParameter("mode");
                        if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                            for (int i16 = 0; i16 < split.length; i16++) {
                                if ("blur".equals(split[i16])) {
                                    ysbVar.h = true;
                                } else if ("motion".equals(split[i16])) {
                                    ysbVar.n = true;
                                }
                            }
                        }
                        Utilities.z(parse.getQueryParameter("intensity"));
                        ysbVar.y = 45;
                        try {
                            String queryParameter2 = parse.getQueryParameter("bg_color");
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                ysbVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                if (queryParameter2.length() >= 13 && gl.R1(queryParameter2.charAt(6))) {
                                    ysbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && gl.R1(queryParameter2.charAt(13))) {
                                    ysbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && gl.R1(queryParameter2.charAt(20))) {
                                    ysbVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            String queryParameter3 = parse.getQueryParameter("rotation");
                            if (!TextUtils.isEmpty(queryParameter3)) {
                                ysbVar.y = Utilities.z(queryParameter3).intValue();
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        try {
                            if (ysbVar.c != null) {
                                new File(ysbVar.c).delete();
                            }
                        } catch (Exception unused4) {
                        }
                        ysbVar.c = null;
                        zsb.g0 = null;
                    }
                    if (!z25 && zsb.M == null) {
                        zsb.K = ysbVar;
                        if (zsb.I == zsb.J) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            zsb.T = 2000;
                            zsb.U = SystemClock.elapsedRealtime();
                            gl.e3(new wj6((byte) 4), 2100L);
                        }
                    }
                    zsb.I = ysbVar;
                    zsb.r1(false, false);
                } catch (Exception e5) {
                    zd4.g(e5, true);
                }
                if (zsb.M == null && !zsb.Q) {
                    fg7.s1(ysbVar.F).I4(ysbVar, ysbVar.i(false), z25, false);
                }
                c1Var.run();
                return;
            case 19:
                ((pcc) this.c).w0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.d, (TLRPC.TL_error) this.e, this.b);
                return;
        }
    }

    public we7(fg7 fg7Var, boolean z, TLRPC.Updates updates, ArrayList arrayList) {
        this.a = (byte) 0;
        this.c = fg7Var;
        this.b = z;
        this.d = updates;
        this.e = arrayList;
    }

    public we7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public we7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
