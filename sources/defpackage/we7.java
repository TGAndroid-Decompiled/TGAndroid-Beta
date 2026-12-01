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

    public we7(z98 z98Var, View view, m99 m99Var, boolean z, boolean z2) {
        this.a = (byte) 10;
        this.c = z98Var;
        this.d = view;
        this.e = m99Var;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        char c;
        int size;
        boolean z;
        boolean z2;
        gl6 gl6Var;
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
                    nr7 f = nr7.f(i9);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(jf7Var.b);
                    objArr[c] = jf7Var;
                    f.k(242, objArr);
                    return;
                }
                return;
            case 2:
                ((vi7) this.c).o1((List) this.d, (List) this.e, this.b);
                return;
            case 3:
                pq7 pq7Var = (pq7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                dn1 dn1Var = (dn1) this.e;
                boolean z9 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    pq7Var.a().j4(tL_contacts_resolvedPeer.users, false);
                    pq7Var.a().c4(tL_contacts_resolvedPeer.chats, false);
                    long n = bh3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        obj = pq7Var.a().X1(Long.valueOf(n));
                    } else {
                        obj = pq7Var.a().M0(Long.valueOf(-n));
                    }
                } else {
                    pq7Var.getClass();
                }
                dn1Var.a(obj, Boolean.valueOf(z9));
                return;
            case 4:
                ot7 ot7Var = (ot7) this.c;
                gl6 gl6Var2 = (gl6) this.d;
                boolean z10 = this.b;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = ot7Var.b;
                gl6 gl6Var3 = ot7Var.c;
                gl6 gl6Var4 = ot7Var.f;
                int i10 = ot7Var.J;
                ot7Var.getAccountInstance().d();
                Integer num5 = 0;
                int i11 = 0;
                while (i11 < gl6Var2.m()) {
                    long j = gl6Var2.j(i11);
                    SparseArray sparseArray = (SparseArray) gl6Var3.f(j);
                    if (sparseArray == null) {
                        gl6Var = gl6Var2;
                        z3 = z10;
                        num = num5;
                        i2 = i11;
                    } else {
                        ArrayList arrayList6 = (ArrayList) gl6Var2.f(j);
                        int size2 = arrayList6.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            gl6 gl6Var5 = gl6Var2;
                            int intValue = ((Integer) arrayList6.get(i12)).intValue();
                            boolean z11 = z10;
                            a87 a87Var = (a87) sparseArray.get(intValue);
                            Integer num6 = num5;
                            if (a87Var == null || a87Var.J || (z11 && !a87Var.I)) {
                                i3 = i11;
                                i4 = size2;
                                arrayList = arrayList6;
                            } else {
                                i3 = i11;
                                long B0 = a87.B0(a87Var.k);
                                Integer num7 = (Integer) gl6Var4.f(B0);
                                if (num7 == null) {
                                    num2 = num6;
                                } else {
                                    num2 = num7;
                                }
                                int intValue2 = num2.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    i4 = size2;
                                    ot7Var.e.l(B0);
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
                                    if (!ot7Var.getMessagesController().n2(B0)) {
                                        boolean v2 = ot7Var.getMessagesController().v2(B0);
                                        int i13 = ot7Var.J;
                                        if (v2) {
                                            if (num10.intValue() > 0) {
                                                i5 = 1;
                                            } else {
                                                i5 = 0;
                                            }
                                            int i14 = i13 - i5;
                                            ot7Var.J = i14;
                                            if (num4.intValue() > 0) {
                                                i6 = 1;
                                            } else {
                                                i6 = 0;
                                            }
                                            ot7Var.J = i14 + i6;
                                        } else {
                                            int intValue3 = i13 - num10.intValue();
                                            ot7Var.J = intValue3;
                                            ot7Var.J = num4.intValue() + intValue3;
                                        }
                                    }
                                    gl6Var4.k(B0, num4);
                                }
                                if (num4.intValue() == 0) {
                                    gl6Var4.l(B0);
                                    ot7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList5.remove(a87Var);
                                ot7Var.a.remove(a87Var);
                                if (ot7.y(a87Var)) {
                                    ot7Var.K--;
                                }
                                arrayList4.add(a87Var);
                            }
                            i12++;
                            num5 = num6;
                            i11 = i3;
                            gl6Var2 = gl6Var5;
                            z10 = z11;
                            size2 = i4;
                            arrayList6 = arrayList;
                        }
                        gl6Var = gl6Var2;
                        z3 = z10;
                        num = num5;
                        i2 = i11;
                        if (sparseArray.size() == 0) {
                            gl6Var3.l(j);
                        }
                    }
                    i11 = i2 + 1;
                    num5 = num;
                    gl6Var2 = gl6Var;
                    z10 = z3;
                }
                if (!arrayList4.isEmpty()) {
                    gl.d3(new dt7(ot7Var, arrayList4, (byte) 1));
                }
                if (i10 != ot7Var.J) {
                    if (!ot7Var.L) {
                        arrayList5.clear();
                        ot7Var.Z(ot7Var.L);
                    } else {
                        if (ot7Var.M > ot7Var.getConnectionsManager().getCurrentTime()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ot7Var.Q(z2);
                    }
                    gl.d3(new ht7(ot7Var, gl6Var4.m(), (byte) 1));
                }
                ot7Var.L = false;
                if (ot7Var.S) {
                    ot7Var.S(ot7Var.t());
                    return;
                }
                return;
            case 5:
                v18 v18Var = (v18) this.c;
                boolean z12 = this.b;
                v18Var.f.f(new t18(v18Var, (px) this.d, (byte) 0));
                v18Var.f.f(new t18(v18Var, (px) this.e, (byte) 0));
                v18Var.E = z12;
                return;
            case 6:
                z48 z48Var = (z48) this.c;
                boolean z13 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                j58 j58Var = z48Var.e;
                j58Var.e1 = ((TL_account.passwordSettings) this.d).email;
                if (z13) {
                    j58Var.f1 = j58Var.Q0;
                }
                byte[] bArr5 = j58Var.d1;
                byte[] bArr6 = j58Var.f1;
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
                if (j58.R0(bArr3, Long.valueOf(j58Var.c1)) && bArr4.length != 0 && j58Var.c1 != 0) {
                    if (j58Var.c == 0) {
                        ConnectionsManager.getInstance(j58.x0(j58Var)).sendRequest(new TL_account.getAllSecureValues(), new w48(z48Var, (byte) 1));
                        return;
                    } else {
                        z48Var.a();
                        return;
                    }
                } else if (z13) {
                    bgc.h(j58.w0(j58Var)).t();
                    j58Var.O0 = (byte) 0;
                    j58Var.U1();
                    return;
                } else {
                    TL_account.authorizationForm authorizationform = j58Var.E;
                    if (authorizationform != null) {
                        authorizationform.values.clear();
                        j58Var.E.errors.clear();
                    }
                    byte[] bArr10 = j58Var.d1;
                    if (bArr10 != null && bArr10.length != 0) {
                        z48Var.b();
                        return;
                    } else {
                        Utilities.e.c(new zg7(z48Var, z48Var.b, z48Var.d, (byte) 23));
                        return;
                    }
                }
            case 7:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z14 = this.b;
                j58 j58Var2 = ((z48) this.c).e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    j58Var2.K = password;
                    TwoStepVerificationActivity.e0(password);
                    j58Var2.D1(z14);
                    return;
                }
                return;
            case 8:
                z48 z48Var2 = (z48) this.c;
                String str = (String) this.e;
                boolean z15 = this.b;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) ((TLObject) this.d);
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings.secure_settings;
                j58 j58Var3 = z48Var2.e;
                if (tL_secureSecretSettings != null) {
                    j58Var3.d1 = tL_secureSecretSettings.secure_secret;
                    j58Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        j58Var3.f1 = Utilities.s(bArr, gl.h1(str), bArr);
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                        byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                        j58Var3.f1 = Utilities.m(gl.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                        bArr2 = bArr11;
                        gl.d3(new we7(z48Var2, passwordsettings, z15, bArr2, (byte) 6));
                        return;
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                        gl.d3(new gg7(z48Var2, (byte) 26));
                        return;
                    } else {
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = j58Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        j58Var3.f1 = Utilities.m(gl.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    j58Var3.d1 = null;
                    j58Var3.c1 = 0L;
                }
                bArr2 = bArr;
                gl.d3(new we7(z48Var2, passwordsettings, z15, bArr2, (byte) 6));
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
                z98 z98Var = (z98) this.c;
                m99 m99Var = (m99) this.e;
                boolean z17 = this.b;
                xa8 xa8Var = z98Var.a;
                ij.X(xa8Var.s2, xa8Var.r1, 1, new lw1(z98Var, z17, m99Var, (View) this.d));
                return;
            case 11:
                e eVar = (e) this.d;
                boolean z18 = this.b;
                en9 en9Var = (en9) this.e;
                String trim = ((EditTextBoldCursor) this.c).getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    un9.k(eVar, z18, new vc8(en9Var, trim, (byte) 23));
                    return;
                }
                return;
            case 12:
                cu9 cu9Var = (cu9) this.c;
                ws9 ws9Var = (ws9) this.d;
                boolean z19 = this.b;
                yt9 yt9Var = (yt9) this.e;
                long j2 = cu9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    ws9Var.g();
                    h = ws9Var.h();
                    ms9 ms9Var = cu9Var.m;
                    ?? sb = new StringBuilder("active output finalized: size=");
                    r13 = ws9Var.a.length();
                    sb.append(r13);
                    sb.append(", durationMs=");
                    sb.append(h);
                    sb.append(", elapsedMs=");
                    sb.append(cu9.f(nanoTime));
                    ms9Var.b(sb.toString());
                    cu9Var.g();
                    if (h > j2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                } catch (Exception e) {
                    e = e;
                    r13 = cu9Var;
                }
                try {
                    if (z19 && !z4) {
                        File file = ws9Var.a;
                        ?? r0 = cu9Var.k;
                        ?? rt9Var = new rt9(cu9Var, yt9Var, file, h, true);
                        r0.execute(rt9Var);
                        cu9Var = rt9Var;
                    } else {
                        File file2 = ws9Var.a;
                        try {
                            synchronized (ws9Var) {
                                try {
                                    i7 = ws9Var.t;
                                } finally {
                                    th = th;
                                    File file3 = file2;
                                    while (true) {
                                        try {
                                            try {
                                            } catch (Throwable th) {
                                                th = th;
                                                t3f.c(file3);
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
                            cu9Var.u(file2, i7, 0L, min, z19, i8);
                            t3f.c(file2);
                            cu9Var = cu9Var;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                    return;
                } catch (Exception e2) {
                    e = e2;
                    r13.i.post(new pt9(r13, e, (byte) 2));
                    return;
                }
            case 13:
                kca kcaVar = (kca) this.c;
                mca mcaVar = (mca) this.e;
                boolean z20 = this.b;
                kcaVar.a = nca.B(((k5) this.d).a).z(mcaVar.c, mcaVar.a, mcaVar.x);
                if (z20 && mcaVar.r) {
                    new File(mcaVar.c).delete();
                }
                kcaVar.c.countDown();
                return;
            case 14:
                cfa cfaVar = (cfa) this.c;
                b13 b13Var = (b13) this.d;
                n64 n64Var = (n64) this.e;
                boolean z21 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                cfaVar.b.e(b13Var, n64Var.a, z21);
                return;
            case 15:
                z1b z1bVar = (z1b) this.c;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z22 = this.b;
                ArrayList arrayList7 = z1bVar.l;
                int i15 = z1bVar.a;
                if (((int[]) this.d)[0] == z1bVar.m) {
                    z1bVar.i = false;
                    z1bVar.m = -1;
                    if (tLObject5 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject5;
                        fg7.s1(i15).j4(tL_payments_savedStarGifts.users, false);
                        fg7.s1(i15).c4(tL_payments_savedStarGifts.chats, false);
                        if (z22) {
                            arrayList7.clear();
                        }
                        arrayList7.addAll(tL_payments_savedStarGifts.gifts);
                        z1bVar.k = tL_payments_savedStarGifts.next_offset;
                        z1bVar.n = tL_payments_savedStarGifts.count;
                        if ((tL_payments_savedStarGifts.flags & 2) != 0) {
                            bool = Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled);
                        }
                        z1bVar.h = bool;
                        if (arrayList7.size() <= z1bVar.n && z1bVar.k != null) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        z1bVar.j = z5;
                    } else {
                        z1bVar.j = true;
                    }
                    nr7.f(i15).k(232, Long.valueOf(z1bVar.b), z1bVar);
                    return;
                }
                return;
            case 16:
                TLObject tLObject6 = (TLObject) this.d;
                boolean z23 = this.b;
                hd hdVar = (hd) this.e;
                t9b t9bVar = ((i9b) this.c).a;
                if (tLObject6 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    ov6.d0(bgc.t0).M1(tL_messages_stickerSet, true);
                    if (z23) {
                        ov6.d0(bgc.t0).i2(null, tLObject6, 0, null, false, false);
                    } else {
                        t9bVar.I1 = tL_messages_stickerSet;
                        t9bVar.G0();
                        t9bVar.O0();
                    }
                }
                hdVar.dismiss();
                return;
            case 17:
                cdb cdbVar = (cdb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z24 = this.b;
                Runnable runnable = (Runnable) this.e;
                cdbVar.getClass();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(cdbVar.Z0);
                    if (z24) {
                        compressFormat = Bitmap.CompressFormat.WEBP;
                    } else {
                        compressFormat = Bitmap.CompressFormat.JPEG;
                    }
                    bitmap.compress(compressFormat, 90, fileOutputStream);
                } catch (Exception e3) {
                    ae4.g(e3, false);
                    if (z24) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(cdbVar.Z0));
                        } catch (Exception e4) {
                            ae4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                gl.d3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                btb btbVar = (btb) this.d;
                boolean z25 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    ctb.f0 = ctb.km.get(ctb.g5, -1);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        String str2 = strArr[0];
                        ctb.g0 = str2;
                        String absolutePath = w0d.d(str2).getAbsolutePath();
                        try {
                            String str3 = btbVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(btbVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        btbVar.c = absolutePath;
                        Uri parse = Uri.parse(ctb.g0);
                        btbVar.e = parse.getQueryParameter("slug");
                        String queryParameter = parse.getQueryParameter("mode");
                        if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                            for (int i16 = 0; i16 < split.length; i16++) {
                                if ("blur".equals(split[i16])) {
                                    btbVar.h = true;
                                } else if ("motion".equals(split[i16])) {
                                    btbVar.n = true;
                                }
                            }
                        }
                        Utilities.z(parse.getQueryParameter("intensity"));
                        btbVar.y = 45;
                        try {
                            String queryParameter2 = parse.getQueryParameter("bg_color");
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                btbVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                if (queryParameter2.length() >= 13 && gl.R1(queryParameter2.charAt(6))) {
                                    btbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && gl.R1(queryParameter2.charAt(13))) {
                                    btbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && gl.R1(queryParameter2.charAt(20))) {
                                    btbVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            String queryParameter3 = parse.getQueryParameter("rotation");
                            if (!TextUtils.isEmpty(queryParameter3)) {
                                btbVar.y = Utilities.z(queryParameter3).intValue();
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        try {
                            if (btbVar.c != null) {
                                new File(btbVar.c).delete();
                            }
                        } catch (Exception unused4) {
                        }
                        btbVar.c = null;
                        ctb.g0 = null;
                    }
                    if (!z25 && ctb.M == null) {
                        ctb.K = btbVar;
                        if (ctb.I == ctb.J) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            ctb.T = 2000;
                            ctb.U = SystemClock.elapsedRealtime();
                            gl.e3(new xj6((byte) 4), 2100L);
                        }
                    }
                    ctb.I = btbVar;
                    ctb.r1(false, false);
                } catch (Exception e5) {
                    ae4.g(e5, true);
                }
                if (ctb.M == null && !ctb.Q) {
                    fg7.s1(btbVar.F).I4(btbVar, btbVar.i(false), z25, false);
                }
                c1Var.run();
                return;
            case 19:
                ((scc) this.c).w0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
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
