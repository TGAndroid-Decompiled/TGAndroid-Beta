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
    public final cm7 b;
    public final ArrayList c;

    public z51(cm7 cm7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = cm7Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        SQLitePreparedStatement executeFast;
        int i;
        cm7 cm7Var;
        SQLiteCursor queryFinalized;
        TLRPC.PhotoSize x;
        db7 db7Var;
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
        cm7 cm7Var2 = this.b;
        ArrayList arrayList = this.c;
        try {
            switch (b) {
                case 0:
                    try {
                        try {
                            SQLiteDatabase sQLiteDatabase3 = cm7Var2.b;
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
                        cg4.g(e, true);
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement2.dispose();
                    return;
                case 1:
                    try {
                        SQLiteDatabase sQLiteDatabase4 = cm7Var2.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.executeFast("DELETE FROM story_drafts WHERE id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                            return;
                        }
                        return;
                    } catch (Exception e2) {
                        cg4.g(e2, true);
                        return;
                    }
                case 2:
                    if (cm7Var2.getMessagesController().F1().p(arrayList)) {
                        cm7Var2.getMessagesController().F1().k();
                        return;
                    }
                    return;
                case 3:
                    cm7 cm7Var3 = this.b;
                    try {
                        try {
                            String join = TextUtils.join(",", arrayList);
                            SQLiteDatabase sQLiteDatabase5 = cm7Var3.b;
                            Locale locale = Locale.US;
                            queryFinalized = sQLiteDatabase5.queryFinalized("SELECT mid, uid FROM randoms_v2 WHERE random_id IN(" + join + ")", new Object[0]);
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        try {
                            wo6 wo6Var = new wo6();
                            while (queryFinalized.next()) {
                                long longValue = queryFinalized.longValue(1);
                                ArrayList arrayList2 = (ArrayList) wo6Var.f(longValue);
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                    wo6Var.k(longValue, arrayList2);
                                }
                                arrayList2.add(Integer.valueOf(queryFinalized.intValue(0)));
                            }
                            queryFinalized.dispose();
                            if (!wo6Var.i()) {
                                int m = wo6Var.m();
                                int i3 = 0;
                                while (i3 < m) {
                                    long j = wo6Var.j(i3);
                                    ArrayList arrayList3 = (ArrayList) wo6Var.n(i3);
                                    bm.f3(new z51(cm7Var3, arrayList3, (byte) 8));
                                    cm7Var = cm7Var3;
                                    try {
                                        cm7Var.Z1(arrayList3, null, null, null, null);
                                        cm7Var.T0(0, 0, j, arrayList3, true);
                                        cm7Var.X1(j, 0L, arrayList3, null);
                                        i3++;
                                        cm7Var3 = cm7Var;
                                    } catch (Exception e3) {
                                        e = e3;
                                        cm7Var.p(e, true);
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
                            cm7Var = cm7Var3;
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
                        cm7Var = cm7Var3;
                    }
                case 4:
                    HashSet hashSet = new HashSet();
                    wo6 wo6Var2 = new wo6();
                    wo6 wo6Var3 = new wo6();
                    int i4 = 0;
                    boolean z2 = false;
                    while (i4 < arrayList.size()) {
                        zl7 zl7Var = (zl7) arrayList.get(i4);
                        TLRPC.TL_messageReactions tL_messageReactions = zl7Var.b;
                        long j2 = zl7Var.a;
                        TLRPC.TL_messageReactions tL_messageReactions2 = zl7Var.c;
                        wo6Var2.b();
                        wo6Var3.b();
                        if (tL_messageReactions != null && tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
                            int i5 = 0;
                            while (i5 < tL_messageReactions.results.size()) {
                                ae9 d = ae9.d(tL_messageReactions.results.get(i5).reaction);
                                wo6Var2.k(d.h, d);
                                i5++;
                                cm7Var2 = cm7Var2;
                            }
                        }
                        cm7 cm7Var4 = cm7Var2;
                        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
                            for (int i6 = 0; i6 < tL_messageReactions2.results.size(); i6++) {
                                ae9 d2 = ae9.d(tL_messageReactions2.results.get(i6).reaction);
                                wo6Var3.k(d2.h, d2);
                            }
                        }
                        for (int i7 = 0; i7 < wo6Var2.m(); i7++) {
                            long j3 = wo6Var2.j(i7);
                            ae9 ae9Var = (ae9) wo6Var2.n(i7);
                            if (!wo6Var3.d(j3) && cm7Var4.getMessagesController().H5(j2, ae9Var, false)) {
                                hashSet.add(Long.valueOf(j2));
                                z2 = true;
                            }
                        }
                        for (int i8 = 0; i8 < wo6Var3.m(); i8++) {
                            long j4 = wo6Var3.j(i8);
                            ae9 ae9Var2 = (ae9) wo6Var3.n(i8);
                            if (!wo6Var2.d(j4) && cm7Var4.getMessagesController().H5(j2, ae9Var2, true)) {
                                hashSet.add(Long.valueOf(j2));
                                z2 = true;
                            }
                        }
                        i4++;
                        cm7Var2 = cm7Var4;
                    }
                    cm7 cm7Var5 = cm7Var2;
                    if (z2 && !hashSet.isEmpty()) {
                        cm7Var5.getMessagesController().G5(hashSet);
                        return;
                    }
                    return;
                case 5:
                    cm7Var2.getFileLoader().h(arrayList);
                    return;
                case 6:
                    ArrayList arrayList4 = cm7Var2.I;
                    arrayList4.clear();
                    SparseArray sparseArray = cm7Var2.J;
                    sparseArray.clear();
                    arrayList4.addAll(arrayList);
                    while (i2 < arrayList.size()) {
                        ((ti7) arrayList.get(i2)).f = i2;
                        sparseArray.put(((ti7) arrayList.get(i2)).a, (ti7) arrayList.get(i2));
                        i2++;
                    }
                    cm7Var2.D1();
                    return;
                case 7:
                    lt3 downloadController = cm7Var2.getDownloadController();
                    downloadController.getClass();
                    int size = arrayList.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        mt3 mt3Var = (mt3) downloadController.h.get((Pair) arrayList.get(i9));
                        if (mt3Var != null) {
                            TLObject tLObject = mt3Var.a;
                            if (tLObject instanceof TLRPC.Document) {
                                downloadController.getFileLoader().g((TLRPC.Document) tLObject);
                            } else if ((tLObject instanceof TLRPC.Photo) && (x = xf4.x(((TLRPC.Photo) tLObject).sizes, bm.a1(false), false, null, false)) != null) {
                                downloadController.getFileLoader().f(x);
                            }
                        }
                    }
                    return;
                case 8:
                    cm7Var2.getNotificationCenter().k(7, arrayList, 0L, Boolean.FALSE);
                    return;
                case 9:
                    cm7Var2.getNotificationCenter().k(61, arrayList);
                    return;
                case 10:
                    cm7Var2.getFileLoader().h(arrayList);
                    return;
                case 11:
                    HashSet hashSet2 = new HashSet();
                    long[] jArr = new long[1];
                    int i10 = 0;
                    boolean z3 = false;
                    while (i10 < arrayList.size()) {
                        sy6 mediaDataController = cm7Var2.getMediaDataController();
                        int intValue = ((Integer) arrayList.get(i10)).intValue();
                        ArrayList arrayList5 = mediaDataController.d1;
                        int i11 = 0;
                        while (true) {
                            if (i11 < arrayList5.size()) {
                                if (((db7) arrayList5.get(i11)).f1() == intValue) {
                                    db7Var = (db7) arrayList5.get(i11);
                                } else {
                                    i11++;
                                }
                            } else {
                                db7Var = null;
                            }
                        }
                        if (db7Var != null && db7.B0(db7Var.k) == mediaDataController.getUserConfig().e()) {
                            z = mediaDataController.getMessagesController().R3(db7Var.k);
                            jArr[0] = db7.R1(mediaDataController.getUserConfig().e(), db7Var.k);
                        } else {
                            z = false;
                        }
                        arrayList5.remove(db7Var);
                        if (z) {
                            hashSet2.add(Long.valueOf(jArr[0]));
                            z3 = true;
                        }
                        i10++;
                        z3 = z3;
                    }
                    if (z3) {
                        cm7Var2.getMessagesController().G5(hashSet2);
                        return;
                    }
                    return;
                case 12:
                    for (int i12 = 0; i12 < arrayList.size(); i12++) {
                        cm7Var2.getNotificationCenter().k(51, arrayList.get(i12));
                    }
                    return;
                case 13:
                    cm7Var2.getFileLoader().h(arrayList);
                    return;
                case 14:
                    if (cm7Var2.getMessagesController().F1().p(arrayList)) {
                        cm7Var2.getMessagesController().F1().k();
                        return;
                    }
                    return;
                case 15:
                    try {
                        cm7Var2.b.beginTransaction();
                        try {
                            executeFast = cm7Var2.b.executeFast("UPDATE messages_v2 SET imp = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e6) {
                            e = e6;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Exception e7) {
                        e = e7;
                    }
                    try {
                        int size2 = arrayList.size();
                        for (int i13 = 0; i13 < size2; i13++) {
                            TLRPC.Message message = (TLRPC.Message) arrayList.get(i13);
                            executeFast.requery();
                            int i14 = message.stickerVerified;
                            if (i14 == 0) {
                                i = 1;
                            } else if (i14 == 2) {
                                i = 2;
                            } else {
                                i = 0;
                            }
                            executeFast.bindInteger(1, i);
                            executeFast.bindInteger(2, message.id);
                            executeFast.bindLong(3, db7.B0(message));
                            executeFast.step();
                        }
                        executeFast.dispose();
                        cm7Var2.b.commitTransaction();
                        return;
                    } catch (Exception e8) {
                        e = e8;
                        sQLitePreparedStatement = executeFast;
                        i2 = 1;
                        cm7Var2.p(e, true);
                        if (i2 != 0 && (sQLiteDatabase2 = cm7Var2.b) != null) {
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
                        if (i2 != 0 && (sQLiteDatabase = cm7Var2.b) != null) {
                            sQLiteDatabase.commitTransaction();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                case 16:
                    cm7Var2.getFileLoader().h(arrayList);
                    return;
                case 17:
                    if (cm7Var2.getMessagesController().F1().p(arrayList)) {
                        cm7Var2.getMessagesController().F1().k();
                        return;
                    }
                    return;
                case 18:
                    cm7Var2.getFileLoader().h(arrayList);
                    return;
                case 19:
                    int size3 = arrayList.size();
                    while (i2 < size3) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        cm7Var2.getMessagesController().z3((db7) obj);
                    }
                    return;
                case 20:
                    cm7Var2.getMessagesController().d4(arrayList, true);
                    return;
                case 21:
                    cm7Var2.getMessagesController().k4(arrayList, true);
                    return;
                case 22:
                    try {
                        String join2 = TextUtils.join(",", arrayList);
                        cm7Var2.b.executeFast("DELETE FROM contacts WHERE uid IN(" + join2 + ")").stepThis().dispose();
                        return;
                    } catch (Exception e9) {
                        cm7Var2.p(e9, true);
                        return;
                    }
                case 23:
                    int size4 = arrayList.size();
                    int i15 = 0;
                    while (i15 < size4) {
                        Object obj2 = arrayList.get(i15);
                        i15++;
                        Pair pair = (Pair) obj2;
                        cm7Var2.getMessagesController().z4(((Integer) pair.second).intValue(), ((Long) pair.first).longValue(), false);
                    }
                    return;
                default:
                    try {
                        cm7Var2.b.executeFast("DELETE FROM quick_replies_messages WHERE topic_id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                        return;
                    } catch (Exception e10) {
                        cg4.g(e10, true);
                        return;
                    }
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }
}
