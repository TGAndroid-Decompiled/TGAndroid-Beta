package defpackage;

import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class z51 implements Runnable {
    public final byte a;
    public final zk7 b;
    public final ArrayList c;

    public z51(zk7 zk7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = zk7Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        SQLitePreparedStatement executeFast;
        int i;
        SQLiteCursor queryFinalized;
        TLRPC.PhotoSize x;
        ca7 ca7Var;
        boolean z;
        byte b = this.a;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r7 = null;
        r7 = null;
        SQLiteCursor sQLiteCursor = null;
        r7 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        sQLitePreparedStatement = null;
        sQLitePreparedStatement = null;
        sQLitePreparedStatement = null;
        int i2 = 0;
        zk7 zk7Var = this.b;
        ArrayList arrayList = this.c;
        try {
            switch (b) {
                case 0:
                    try {
                        try {
                            SQLiteDatabase sQLiteDatabase3 = zk7Var.b;
                            sQLiteDatabase3.executeFast("DELETE FROM business_links").stepThis().dispose();
                            sQLitePreparedStatement2 = sQLiteDatabase3.executeFast("REPLACE INTO business_links VALUES(?, ?)");
                            while (i2 < arrayList.size()) {
                                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) arrayList.get(i2);
                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_businessChatLink.getObjectSize());
                                tL_businessChatLink.serializeToStream(nativeByteBuffer);
                                sQLitePreparedStatement2.requery();
                                sQLitePreparedStatement2.bindByteBuffer(1, nativeByteBuffer);
                                sQLitePreparedStatement2.bindInteger(2, i2);
                                sQLitePreparedStatement2.step();
                                i2++;
                            }
                            if (sQLitePreparedStatement2 == null) {
                                return;
                            }
                        } catch (Throwable th) {
                            if (sQLitePreparedStatement2 != null) {
                                sQLitePreparedStatement2.dispose();
                            }
                            throw th;
                        }
                    } catch (Exception e) {
                        lf4.g(e, true);
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement2.dispose();
                    return;
                case 1:
                    try {
                        SQLiteDatabase sQLiteDatabase4 = zk7Var.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.executeFast("DELETE FROM story_drafts WHERE id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                            return;
                        }
                        return;
                    } catch (Exception e2) {
                        lf4.g(e2, true);
                        return;
                    }
                case 2:
                    if (zk7Var.getMessagesController().F1().p(arrayList)) {
                        zk7Var.getMessagesController().F1().k();
                        return;
                    }
                    return;
                case 3:
                    zk7 zk7Var2 = this.b;
                    try {
                        try {
                            String join = TextUtils.join(",", arrayList);
                            SQLiteDatabase sQLiteDatabase5 = zk7Var2.b;
                            Locale locale = Locale.US;
                            queryFinalized = sQLiteDatabase5.queryFinalized("SELECT mid, uid FROM randoms_v2 WHERE random_id IN(" + join + ")", new Object[0]);
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        try {
                            vn6 vn6Var = new vn6();
                            while (queryFinalized.next()) {
                                long longValue = queryFinalized.longValue(1);
                                ArrayList arrayList2 = (ArrayList) vn6Var.f(longValue);
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                    vn6Var.k(longValue, arrayList2);
                                }
                                arrayList2.add(Integer.valueOf(queryFinalized.intValue(0)));
                            }
                            queryFinalized.dispose();
                            if (!vn6Var.i()) {
                                int m = vn6Var.m();
                                while (i2 < m) {
                                    long j = vn6Var.j(i2);
                                    ArrayList arrayList3 = (ArrayList) vn6Var.n(i2);
                                    am.f3(new z51(zk7Var2, arrayList3, (byte) 12));
                                    zk7 zk7Var3 = zk7Var2;
                                    try {
                                        zk7Var3.X1(arrayList3, null, null, null, null);
                                        zk7Var3.R0(0, 0, j, arrayList3, true);
                                        zk7Var3.V1(j, 0L, arrayList3, null);
                                        zk7Var2 = zk7Var3;
                                        i2++;
                                    } catch (Exception e3) {
                                        e = e3;
                                        zk7Var2 = zk7Var3;
                                        zk7Var2.p(e, true);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                            return;
                                        }
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        } catch (Exception e4) {
                            e = e4;
                            sQLiteCursor = queryFinalized;
                        } catch (Throwable th3) {
                            th = th3;
                            sQLiteCursor = queryFinalized;
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            throw th;
                        }
                    } catch (Exception e5) {
                        e = e5;
                    }
                case 4:
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        zk7Var.getMessagesController().z3((ca7) obj);
                    }
                    return;
                case 5:
                    HashSet hashSet = new HashSet();
                    vn6 vn6Var2 = new vn6();
                    vn6 vn6Var3 = new vn6();
                    int i3 = 0;
                    boolean z2 = false;
                    while (i3 < arrayList.size()) {
                        wk7 wk7Var = (wk7) arrayList.get(i3);
                        TLRPC.TL_messageReactions tL_messageReactions = wk7Var.b;
                        long j2 = wk7Var.a;
                        TLRPC.TL_messageReactions tL_messageReactions2 = wk7Var.c;
                        vn6Var2.b();
                        vn6Var3.b();
                        if (tL_messageReactions != null && tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
                            int i4 = 0;
                            while (i4 < tL_messageReactions.results.size()) {
                                sc9 d = sc9.d(tL_messageReactions.results.get(i4).reaction);
                                vn6Var2.k(d.h, d);
                                i4++;
                                zk7Var = zk7Var;
                            }
                        }
                        zk7 zk7Var4 = zk7Var;
                        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
                            for (int i5 = 0; i5 < tL_messageReactions2.results.size(); i5++) {
                                sc9 d2 = sc9.d(tL_messageReactions2.results.get(i5).reaction);
                                vn6Var3.k(d2.h, d2);
                            }
                        }
                        for (int i6 = 0; i6 < vn6Var2.m(); i6++) {
                            long j3 = vn6Var2.j(i6);
                            sc9 sc9Var = (sc9) vn6Var2.n(i6);
                            if (!vn6Var3.d(j3) && zk7Var4.getMessagesController().H5(j2, sc9Var, false)) {
                                hashSet.add(Long.valueOf(j2));
                                z2 = true;
                            }
                        }
                        for (int i7 = 0; i7 < vn6Var3.m(); i7++) {
                            long j4 = vn6Var3.j(i7);
                            sc9 sc9Var2 = (sc9) vn6Var3.n(i7);
                            if (!vn6Var2.d(j4) && zk7Var4.getMessagesController().H5(j2, sc9Var2, true)) {
                                hashSet.add(Long.valueOf(j2));
                                z2 = true;
                            }
                        }
                        i3++;
                        zk7Var = zk7Var4;
                    }
                    zk7 zk7Var5 = zk7Var;
                    if (z2 && !hashSet.isEmpty()) {
                        zk7Var5.getMessagesController().G5(hashSet);
                        return;
                    }
                    return;
                case 6:
                    ArrayList arrayList4 = zk7Var.I;
                    arrayList4.clear();
                    SparseArray sparseArray = zk7Var.J;
                    sparseArray.clear();
                    arrayList4.addAll(arrayList);
                    while (i2 < arrayList.size()) {
                        ((qh7) arrayList.get(i2)).f = i2;
                        sparseArray.put(((qh7) arrayList.get(i2)).a, (qh7) arrayList.get(i2));
                        i2++;
                    }
                    zk7Var.B1();
                    return;
                case 7:
                    zk7Var.getFileLoader().h(arrayList);
                    return;
                case 8:
                    zk7Var.getNotificationCenter().k(61, arrayList);
                    return;
                case 9:
                    us3 downloadController = zk7Var.getDownloadController();
                    downloadController.getClass();
                    int size2 = arrayList.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        vs3 vs3Var = (vs3) downloadController.h.get((Pair) arrayList.get(i8));
                        if (vs3Var != null) {
                            TLObject tLObject = vs3Var.a;
                            if (tLObject instanceof TLRPC.Document) {
                                downloadController.getFileLoader().g((TLRPC.Document) tLObject);
                            } else if ((tLObject instanceof TLRPC.Photo) && (x = gf4.x(((TLRPC.Photo) tLObject).sizes, am.a1(false), false, null, false)) != null) {
                                downloadController.getFileLoader().f(x);
                            }
                        }
                    }
                    return;
                case 10:
                    zk7Var.getFileLoader().h(arrayList);
                    return;
                case 11:
                    HashSet hashSet2 = new HashSet();
                    long[] jArr = new long[1];
                    int i9 = 0;
                    boolean z3 = false;
                    while (i9 < arrayList.size()) {
                        rx6 mediaDataController = zk7Var.getMediaDataController();
                        int intValue = ((Integer) arrayList.get(i9)).intValue();
                        ArrayList arrayList5 = mediaDataController.d1;
                        int i10 = 0;
                        while (true) {
                            if (i10 < arrayList5.size()) {
                                if (((ca7) arrayList5.get(i10)).f1() == intValue) {
                                    ca7Var = (ca7) arrayList5.get(i10);
                                } else {
                                    i10++;
                                }
                            } else {
                                ca7Var = null;
                            }
                        }
                        if (ca7Var != null && ca7.B0(ca7Var.k) == mediaDataController.getUserConfig().e()) {
                            z = mediaDataController.getMessagesController().R3(ca7Var.k);
                            jArr[0] = ca7.R1(mediaDataController.getUserConfig().e(), ca7Var.k);
                        } else {
                            z = false;
                        }
                        arrayList5.remove(ca7Var);
                        if (z) {
                            hashSet2.add(Long.valueOf(jArr[0]));
                            z3 = true;
                        }
                        i9++;
                        z3 = z3;
                    }
                    if (z3) {
                        zk7Var.getMessagesController().G5(hashSet2);
                        return;
                    }
                    return;
                case 12:
                    zk7Var.getNotificationCenter().k(7, arrayList, 0L, Boolean.FALSE);
                    return;
                case 13:
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        zk7Var.getNotificationCenter().k(51, arrayList.get(i11));
                    }
                    return;
                case 14:
                    zk7Var.getFileLoader().h(arrayList);
                    return;
                case 15:
                    if (zk7Var.getMessagesController().F1().p(arrayList)) {
                        zk7Var.getMessagesController().F1().k();
                        return;
                    }
                    return;
                case 16:
                    try {
                        zk7Var.b.beginTransaction();
                        try {
                            executeFast = zk7Var.b.executeFast("UPDATE messages_v2 SET imp = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e6) {
                            e = e6;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Exception e7) {
                        e = e7;
                    }
                    try {
                        int size3 = arrayList.size();
                        for (int i12 = 0; i12 < size3; i12++) {
                            TLRPC.Message message = (TLRPC.Message) arrayList.get(i12);
                            executeFast.requery();
                            int i13 = message.stickerVerified;
                            if (i13 == 0) {
                                i = 1;
                            } else if (i13 == 2) {
                                i = 2;
                            } else {
                                i = 0;
                            }
                            executeFast.bindInteger(1, i);
                            executeFast.bindInteger(2, message.id);
                            executeFast.bindLong(3, ca7.B0(message));
                            executeFast.step();
                        }
                        executeFast.dispose();
                        zk7Var.b.commitTransaction();
                        return;
                    } catch (Exception e8) {
                        e = e8;
                        sQLitePreparedStatement = executeFast;
                        i2 = 1;
                        zk7Var.p(e, true);
                        if (i2 != 0 && (sQLiteDatabase2 = zk7Var.b) != null) {
                            sQLiteDatabase2.commitTransaction();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                            return;
                        }
                        return;
                    } catch (Throwable th5) {
                        th = th5;
                        sQLitePreparedStatement = executeFast;
                        i2 = 1;
                        if (i2 != 0 && (sQLiteDatabase = zk7Var.b) != null) {
                            sQLiteDatabase.commitTransaction();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                case 17:
                    zk7Var.getFileLoader().h(arrayList);
                    return;
                case 18:
                    if (zk7Var.getMessagesController().F1().p(arrayList)) {
                        zk7Var.getMessagesController().F1().k();
                        return;
                    }
                    return;
                case 19:
                    zk7Var.getFileLoader().h(arrayList);
                    return;
                case 20:
                    try {
                        String join2 = TextUtils.join(",", arrayList);
                        zk7Var.b.executeFast("DELETE FROM contacts WHERE uid IN(" + join2 + ")").stepThis().dispose();
                        return;
                    } catch (Exception e9) {
                        zk7Var.p(e9, true);
                        return;
                    }
                case 21:
                    zk7Var.getMessagesController().d4(arrayList, true);
                    return;
                case 22:
                    zk7Var.getMessagesController().k4(arrayList, true);
                    return;
                case 23:
                    int size4 = arrayList.size();
                    int i14 = 0;
                    while (i14 < size4) {
                        Object obj2 = arrayList.get(i14);
                        i14++;
                        Pair pair = (Pair) obj2;
                        zk7Var.getMessagesController().z4(((Integer) pair.second).intValue(), ((Long) pair.first).longValue(), false);
                    }
                    return;
                default:
                    try {
                        zk7Var.b.executeFast("DELETE FROM quick_replies_messages WHERE topic_id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                        return;
                    } catch (Exception e10) {
                        lf4.g(e10, true);
                        return;
                    }
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }
}
