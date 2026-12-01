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

    public we7(aa8 aa8Var, View view, o99 o99Var, boolean z, boolean z2) {
        this.a = (byte) 10;
        this.c = aa8Var;
        this.d = view;
        this.e = o99Var;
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
        ArrayList arrayList;
        int i4;
        Integer num2;
        Integer num3;
        Integer num4;
        int i5;
        int i6;
        byte[] bArr;
        byte[] bArr2;
        ?? r12;
        boolean z4;
        int i7;
        int i8;
        boolean z5;
        Bitmap.CompressFormat compressFormat;
        boolean z6;
        String[] split;
        Object obj = null;
        Boolean bool = null;
        r8 = null;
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
                    or7 f = or7.f(i9);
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
                qq7 qq7Var = (qq7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                dn1 dn1Var = (dn1) this.e;
                boolean z9 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    qq7Var.a().j4(tL_contacts_resolvedPeer.users, false);
                    qq7Var.a().c4(tL_contacts_resolvedPeer.chats, false);
                    long n = bh3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        obj = qq7Var.a().X1(Long.valueOf(n));
                    } else {
                        obj = qq7Var.a().M0(Long.valueOf(-n));
                    }
                } else {
                    qq7Var.getClass();
                }
                dn1Var.a(obj, Boolean.valueOf(z9));
                return;
            case 4:
                pt7 pt7Var = (pt7) this.c;
                fl6 fl6Var2 = (fl6) this.d;
                boolean z10 = this.b;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = pt7Var.b;
                fl6 fl6Var3 = pt7Var.c;
                fl6 fl6Var4 = pt7Var.f;
                int i10 = pt7Var.J;
                pt7Var.getAccountInstance().d();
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
                        int i12 = 0;
                        for (int size2 = arrayList6.size(); i12 < size2; size2 = i4) {
                            fl6 fl6Var5 = fl6Var2;
                            int intValue = ((Integer) arrayList6.get(i12)).intValue();
                            boolean z11 = z10;
                            z77 z77Var = (z77) sparseArray.get(intValue);
                            Integer num6 = num5;
                            if (z77Var == null || z77Var.J || (z11 && !z77Var.I)) {
                                i3 = i11;
                                arrayList = arrayList6;
                                i4 = size2;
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
                                    arrayList = arrayList6;
                                    pt7Var.e.l(B0);
                                    Integer num8 = num2;
                                    i4 = size2;
                                    num3 = num8;
                                    num4 = num6;
                                } else {
                                    arrayList = arrayList6;
                                    Integer num9 = num2;
                                    i4 = size2;
                                    num3 = num9;
                                    num4 = valueOf;
                                }
                                if (!num4.equals(num3)) {
                                    Integer num10 = num3;
                                    if (!pt7Var.getMessagesController().n2(B0)) {
                                        boolean v2 = pt7Var.getMessagesController().v2(B0);
                                        int i13 = pt7Var.J;
                                        if (v2) {
                                            if (num10.intValue() > 0) {
                                                i5 = 1;
                                            } else {
                                                i5 = 0;
                                            }
                                            int i14 = i13 - i5;
                                            pt7Var.J = i14;
                                            if (num4.intValue() > 0) {
                                                i6 = 1;
                                            } else {
                                                i6 = 0;
                                            }
                                            pt7Var.J = i14 + i6;
                                        } else {
                                            int intValue3 = i13 - num10.intValue();
                                            pt7Var.J = intValue3;
                                            pt7Var.J = num4.intValue() + intValue3;
                                        }
                                    }
                                    fl6Var4.k(B0, num4);
                                }
                                if (num4.intValue() == 0) {
                                    fl6Var4.l(B0);
                                    pt7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList5.remove(z77Var);
                                pt7Var.a.remove(z77Var);
                                if (pt7.y(z77Var)) {
                                    pt7Var.K--;
                                }
                                arrayList4.add(z77Var);
                            }
                            i12++;
                            num5 = num6;
                            i11 = i3;
                            fl6Var2 = fl6Var5;
                            z10 = z11;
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
                    gl.d3(new et7(pt7Var, arrayList4, (byte) 1));
                }
                if (i10 != pt7Var.J) {
                    if (!pt7Var.L) {
                        arrayList5.clear();
                        pt7Var.Z(pt7Var.L);
                    } else {
                        if (pt7Var.M > pt7Var.getConnectionsManager().getCurrentTime()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        pt7Var.Q(z2);
                    }
                    gl.d3(new it7(pt7Var, fl6Var4.m(), (byte) 1));
                }
                pt7Var.L = false;
                if (pt7Var.S) {
                    pt7Var.S(pt7Var.t());
                    return;
                }
                return;
            case 5:
                w18 w18Var = (w18) this.c;
                boolean z12 = this.b;
                w18Var.f.f(new u18(w18Var, (px) this.d, (byte) 0));
                w18Var.f.f(new u18(w18Var, (px) this.e, (byte) 0));
                w18Var.E = z12;
                return;
            case 6:
                a58 a58Var = (a58) this.c;
                boolean z13 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                l58 l58Var = a58Var.e;
                l58Var.e1 = ((TL_account.passwordSettings) this.d).email;
                if (z13) {
                    l58Var.f1 = l58Var.Q0;
                }
                byte[] bArr5 = l58Var.d1;
                byte[] bArr6 = l58Var.f1;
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
                if (l58.S0(bArr3, Long.valueOf(l58Var.c1)) && bArr4.length != 0 && l58Var.c1 != 0) {
                    if (l58Var.c == 0) {
                        ConnectionsManager.getInstance(l58.y0(l58Var)).sendRequest(new TL_account.getAllSecureValues(), new x48(a58Var, (byte) 1));
                        return;
                    } else {
                        a58Var.a();
                        return;
                    }
                } else if (z13) {
                    dgc.h(l58.x0(l58Var)).t();
                    l58Var.O0 = (byte) 0;
                    l58Var.V1();
                    return;
                } else {
                    TL_account.authorizationForm authorizationform = l58Var.E;
                    if (authorizationform != null) {
                        authorizationform.values.clear();
                        l58Var.E.errors.clear();
                    }
                    byte[] bArr10 = l58Var.d1;
                    if (bArr10 != null && bArr10.length != 0) {
                        a58Var.b();
                        return;
                    } else {
                        Utilities.e.c(new ah7(a58Var, a58Var.b, a58Var.d, (byte) 24));
                        return;
                    }
                }
            case 7:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z14 = this.b;
                l58 l58Var2 = ((a58) this.c).e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    l58Var2.K = password;
                    TwoStepVerificationActivity.f0(password);
                    l58Var2.E1(z14);
                    return;
                }
                return;
            case 8:
                a58 a58Var2 = (a58) this.c;
                String str = (String) this.e;
                boolean z15 = this.b;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) ((TLObject) this.d);
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings.secure_settings;
                l58 l58Var3 = a58Var2.e;
                if (tL_secureSecretSettings != null) {
                    l58Var3.d1 = tL_secureSecretSettings.secure_secret;
                    l58Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        l58Var3.f1 = Utilities.s(bArr, gl.h1(str), bArr);
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                        byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                        l58Var3.f1 = Utilities.m(gl.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                        bArr2 = bArr11;
                        gl.d3(new we7(a58Var2, passwordsettings, z15, bArr2, (byte) 6));
                        return;
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                        gl.d3(new ja7(a58Var2, (byte) 29));
                        return;
                    } else {
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = l58Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        l58Var3.f1 = Utilities.m(gl.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    l58Var3.d1 = null;
                    l58Var3.c1 = 0L;
                }
                bArr2 = bArr;
                gl.d3(new we7(a58Var2, passwordsettings, z15, bArr2, (byte) 6));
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
                    TwoStepVerificationActivity.f0(password2);
                    pVar.G0(z16);
                    return;
                }
                return;
            case 10:
                aa8 aa8Var = (aa8) this.c;
                o99 o99Var = (o99) this.e;
                boolean z17 = this.b;
                ya8 ya8Var = aa8Var.a;
                ij.X(ya8Var.s2, ya8Var.r1, 1, new lw1(aa8Var, z17, o99Var, (View) this.d));
                return;
            case 11:
                e eVar = (e) this.d;
                boolean z18 = this.b;
                fn9 fn9Var = (fn9) this.e;
                String trim = ((EditTextBoldCursor) this.c).getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    vn9.k(eVar, z18, new wc8(fn9Var, trim, (byte) 23));
                    return;
                }
                return;
            case 12:
                du9 du9Var = (du9) this.c;
                xs9 xs9Var = (xs9) this.d;
                boolean z19 = this.b;
                zt9 zt9Var = (zt9) this.e;
                long j2 = du9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    xs9Var.g();
                    long h = xs9Var.h();
                    os9 os9Var = du9Var.m;
                    r12 = new StringBuilder("active output finalized: size=");
                    r12.append(xs9Var.a.length());
                    r12.append(", durationMs=");
                    r12.append(h);
                    r12.append(", elapsedMs=");
                    r12.append(du9.f(nanoTime));
                    os9Var.b(r12.toString());
                    du9Var.g();
                    if (h > j2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    try {
                        if (z19 && !z4) {
                            File file = xs9Var.a;
                            ?? r0 = du9Var.k;
                            ?? st9Var = new st9(du9Var, zt9Var, file, h, true);
                            r0.execute(st9Var);
                            du9Var = st9Var;
                        } else {
                            File file2 = xs9Var.a;
                            try {
                                synchronized (xs9Var) {
                                    try {
                                        i7 = xs9Var.t;
                                    } finally {
                                        th = th;
                                        File file3 = file2;
                                        while (true) {
                                            try {
                                                try {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    u3f.c(file3);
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
                                du9Var.u(file2, i7, 0L, min, z19, i8);
                                u3f.c(file2);
                                du9Var = du9Var;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        r12.i.post(new qt9(r12, e, (byte) 2));
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    r12 = du9Var;
                }
            case 13:
                lca lcaVar = (lca) this.c;
                nca ncaVar = (nca) this.e;
                boolean z20 = this.b;
                lcaVar.a = oca.B(((k5) this.d).a).z(ncaVar.c, ncaVar.a, ncaVar.x);
                if (z20 && ncaVar.r) {
                    new File(ncaVar.c).delete();
                }
                lcaVar.c.countDown();
                return;
            case 14:
                dfa dfaVar = (dfa) this.c;
                b13 b13Var = (b13) this.d;
                m64 m64Var = (m64) this.e;
                boolean z21 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                dfaVar.b.e(b13Var, m64Var.a, z21);
                return;
            case 15:
                a2b a2bVar = (a2b) this.c;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z22 = this.b;
                ArrayList arrayList7 = a2bVar.l;
                int i15 = a2bVar.a;
                if (((int[]) this.d)[0] == a2bVar.m) {
                    a2bVar.i = false;
                    a2bVar.m = -1;
                    if (tLObject5 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject5;
                        fg7.s1(i15).j4(tL_payments_savedStarGifts.users, false);
                        fg7.s1(i15).c4(tL_payments_savedStarGifts.chats, false);
                        if (z22) {
                            arrayList7.clear();
                        }
                        arrayList7.addAll(tL_payments_savedStarGifts.gifts);
                        a2bVar.k = tL_payments_savedStarGifts.next_offset;
                        a2bVar.n = tL_payments_savedStarGifts.count;
                        if ((tL_payments_savedStarGifts.flags & 2) != 0) {
                            bool = Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled);
                        }
                        a2bVar.h = bool;
                        if (arrayList7.size() <= a2bVar.n && a2bVar.k != null) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        a2bVar.j = z5;
                    } else {
                        a2bVar.j = true;
                    }
                    or7.f(i15).k(232, Long.valueOf(a2bVar.b), a2bVar);
                    return;
                }
                return;
            case 16:
                TLObject tLObject6 = (TLObject) this.d;
                boolean z23 = this.b;
                hd hdVar = (hd) this.e;
                u9b u9bVar = ((j9b) this.c).a;
                if (tLObject6 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    nv6.d0(dgc.t0).M1(tL_messages_stickerSet, true);
                    if (z23) {
                        nv6.d0(dgc.t0).i2(null, tLObject6, 0, null, false, false);
                    } else {
                        u9bVar.I1 = tL_messages_stickerSet;
                        u9bVar.G0();
                        u9bVar.O0();
                    }
                }
                hdVar.dismiss();
                return;
            case 17:
                ddb ddbVar = (ddb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z24 = this.b;
                Runnable runnable = (Runnable) this.e;
                ddbVar.getClass();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(ddbVar.Z0);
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
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(ddbVar.Z0));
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
                dtb dtbVar = (dtb) this.d;
                boolean z25 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    etb.f0 = etb.km.get(etb.g5, -1);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        String str2 = strArr[0];
                        etb.g0 = str2;
                        String absolutePath = x0d.d(str2).getAbsolutePath();
                        try {
                            String str3 = dtbVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(dtbVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        dtbVar.c = absolutePath;
                        Uri parse = Uri.parse(etb.g0);
                        dtbVar.e = parse.getQueryParameter("slug");
                        String queryParameter = parse.getQueryParameter("mode");
                        if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                            for (int i16 = 0; i16 < split.length; i16++) {
                                if ("blur".equals(split[i16])) {
                                    dtbVar.h = true;
                                } else if ("motion".equals(split[i16])) {
                                    dtbVar.n = true;
                                }
                            }
                        }
                        Utilities.z(parse.getQueryParameter("intensity"));
                        dtbVar.y = 45;
                        try {
                            String queryParameter2 = parse.getQueryParameter("bg_color");
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                dtbVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                if (queryParameter2.length() >= 13 && gl.R1(queryParameter2.charAt(6))) {
                                    dtbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && gl.R1(queryParameter2.charAt(13))) {
                                    dtbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && gl.R1(queryParameter2.charAt(20))) {
                                    dtbVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            String queryParameter3 = parse.getQueryParameter("rotation");
                            if (!TextUtils.isEmpty(queryParameter3)) {
                                dtbVar.y = Utilities.z(queryParameter3).intValue();
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        try {
                            if (dtbVar.c != null) {
                                new File(dtbVar.c).delete();
                            }
                        } catch (Exception unused4) {
                        }
                        dtbVar.c = null;
                        etb.g0 = null;
                    }
                    if (!z25 && etb.M == null) {
                        etb.K = dtbVar;
                        if (etb.I == etb.J) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            etb.T = 2000;
                            etb.U = SystemClock.elapsedRealtime();
                            gl.e3(new wj6((byte) 4), 2100L);
                        }
                    }
                    etb.I = dtbVar;
                    etb.r1(false, false);
                } catch (Exception e5) {
                    zd4.g(e5, true);
                }
                if (etb.M == null && !etb.Q) {
                    fg7.s1(dtbVar.F).I4(dtbVar, dtbVar.i(false), z25, false);
                }
                c1Var.run();
                return;
            case 19:
                ((ucc) this.c).x0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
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
