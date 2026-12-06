package defpackage;

import android.os.AsyncTask;
import android.util.Pair;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class ye4 implements Runnable {
    public final byte a;
    public final byte b;
    public final Object c;
    public final Object d;

    public ye4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override
    public final void run() {
        int Q;
        int i;
        fr5 fr5Var;
        sr5 sr5Var;
        TLRPC.Document document;
        r5a r5aVar;
        x5d x5dVar;
        TLRPC.FileLocation fileLocation;
        r5a r5aVar2;
        String str;
        x5d x5dVar2;
        String file;
        ArrayList arrayList;
        String str2;
        TLRPC.PhotoSize photoSize;
        int i2;
        int i3;
        byte b = this.a;
        int i4 = 7;
        byte b2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                df4 df4Var = (df4) obj2;
                String str3 = (String) obj;
                ne4 ne4Var = (ne4) df4Var.w.get(str3);
                if (ne4Var != null && ne4Var.W0 != (Q = df4Var.Q(b2))) {
                    ne4Var.W0 = Q;
                    ff4 ff4Var = ne4Var.e1;
                    ((ArrayList) ff4Var.d).remove(ne4Var);
                    ff4Var.a(ne4Var);
                    ff4Var.b(false);
                    StringBuilder p = er8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) ne4Var.e1.d).indexOf(ne4Var));
                    p.append(" account=");
                    f10.q(df4Var.currentAccount, p);
                    return;
                }
                return;
            case 1:
                ((n19) ((ch3) obj2).c).h(b2, (Serializable) obj);
                return;
            case 2:
                tt3 tt3Var = (tt3) obj2;
                ((ut3) obj).n(tt3Var.a, tt3Var.b, b2);
                return;
            case 3:
                rr5 rr5Var = (rr5) obj2;
                ImageReceiver imageReceiver = (ImageReceiver) obj;
                for (int i5 = 0; i5 < 3; i5++) {
                    if (i5 == 0) {
                        i = 1;
                    } else if (i5 == 1) {
                        i = 0;
                    } else {
                        i = 3;
                    }
                    int A = imageReceiver.A(i);
                    if (A != 0 && (fr5Var = (fr5) rr5Var.k.get(A)) != null && (sr5Var = fr5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = sr5Var.f;
                        if (tL_fileLocationToBeDeprecated != null) {
                            str = fr5Var.g;
                            fileLocation = tL_fileLocationToBeDeprecated;
                            document = null;
                            r5aVar = null;
                            x5dVar2 = null;
                        } else {
                            TLRPC.Document document2 = sr5Var.i;
                            if (document2 != null) {
                                document = document2;
                                r5aVar = null;
                            } else {
                                r5a r5aVar3 = sr5Var.h;
                                if (r5aVar3 != null) {
                                    r5aVar = r5aVar3;
                                    document = null;
                                    r5aVar2 = null;
                                    fileLocation = r5aVar2;
                                    x5dVar = r5aVar2;
                                    str = fileLocation;
                                    x5dVar2 = x5dVar;
                                } else {
                                    x5d x5dVar3 = sr5Var.v;
                                    if (x5dVar3 != null) {
                                        x5dVar = x5dVar3;
                                        document = null;
                                        r5aVar = null;
                                        fileLocation = null;
                                        str = fileLocation;
                                        x5dVar2 = x5dVar;
                                    } else {
                                        document = null;
                                        r5aVar = null;
                                    }
                                }
                            }
                            r5aVar2 = r5aVar;
                            fileLocation = r5aVar2;
                            x5dVar = r5aVar2;
                            str = fileLocation;
                            x5dVar2 = x5dVar;
                        }
                        df4.H(fr5Var.o).i(this.b, document, r5aVar, x5dVar2, fileLocation, str);
                    }
                }
                return;
            case 4:
                rr5 rr5Var2 = (rr5) obj2;
                ir5 ir5Var = (ir5) obj;
                LinkedList linkedList = rr5Var2.B;
                HashMap hashMap = rr5Var2.C;
                if (ir5Var != null) {
                    File file2 = ir5Var.b;
                    rr5Var2.E--;
                    int i6 = ir5Var.h;
                    String str4 = ir5Var.a;
                    if (b2 == 1) {
                        if (ir5Var.f) {
                            ir5 ir5Var2 = new ir5(rr5Var2, ir5Var.a, file2, ir5Var.c, ir5Var.h);
                            rr5Var2 = rr5Var2;
                            uh5 uh5Var = new uh5(rr5Var2, ir5Var2, (byte) 7);
                            rr5Var2.D.put(str4, uh5Var);
                            ul.f3(uh5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            yt7.f(i6).k(139, str4, 0);
                        }
                    } else if (b2 == 2) {
                        hashMap.remove(str4);
                        File file3 = new File(df4.A(4), Utilities.a(str4) + "." + ir5Var.c);
                        if (file2.renameTo(file3)) {
                            file = file3.toString();
                        } else {
                            file = file2.toString();
                        }
                        yt7.f(i6).k(138, str4, file);
                    }
                }
                while (rr5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((ir5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    rr5Var2.E++;
                }
                return;
            case 5:
                zh6 zh6Var = (zh6) obj2;
                yh6 yh6Var = (yh6) obj;
                try {
                    if (b2 == 2) {
                        zh6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b2 == 1) {
                        if (yh6Var != null) {
                            zh6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + yh6Var.a).stepThis().dispose();
                        } else {
                            return;
                        }
                    } else if (yh6Var != null) {
                        SQLitePreparedStatement executeFast = zh6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(yh6Var.h.k.getObjectSize());
                        yh6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, yh6Var.a);
                        executeFast.bindInteger(2, yh6Var.b);
                        executeFast.bindInteger(3, yh6Var.c);
                        executeFast.bindInteger(4, yh6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, yh6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 6:
                yw6 yw6Var = (yw6) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b2 == 0) {
                    i4 = 3;
                } else if (b2 == 1) {
                    i4 = 4;
                } else if (b2 != 5) {
                    i4 = 5;
                }
                try {
                    yw6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
            case 7:
                yw6 yw6Var2 = (yw6) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    yw6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b2)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = yw6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b2);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    if4.g(e3, true);
                }
                yw6Var2.I0[b2] = false;
                return;
            case 8:
                yw6 yw6Var3 = (yw6) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                yw6Var3.U.l(stickerSet.id);
                yw6Var3.d1(this.b, false, true, false, new wv6(yw6Var3, stickerSet, (byte) 1));
                return;
            case 9:
                Pair pair = (Pair) obj;
                ((t47) obj2).b.i.n(((Integer) pair.first).intValue(), (j47) pair.second, b2);
                return;
            case 10:
                qh7 qh7Var = (qh7) obj2;
                jq2 jq2Var = (jq2) obj;
                if (jq2Var != null) {
                    jq2Var.a(Integer.valueOf(b2), null);
                }
                qh7Var.getNotificationCenter().k(2, 8192);
                return;
            case 11:
                gk7 gk7Var = (gk7) obj2;
                gk7Var.g1((TLRPC.messages_Dialogs) obj, b2);
                try {
                    gk7Var.a.b(new di7(gk7Var, (byte) 25));
                    return;
                } catch (Exception e4) {
                    gk7Var.p(e4, true);
                    return;
                }
            case 12:
                ArrayList arrayList2 = (ArrayList) obj;
                ss3 downloadController = ((gk7) obj2).getDownloadController();
                HashMap hashMap2 = downloadController.f;
                if (!arrayList2.isEmpty()) {
                    if (b2 == 1) {
                        arrayList = downloadController.b;
                    } else if (b2 == 2) {
                        arrayList = downloadController.c;
                    } else if (b2 == 4) {
                        arrayList = downloadController.e;
                    } else {
                        arrayList = downloadController.d;
                    }
                    for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                        ts3 ts3Var = (ts3) arrayList2.get(i7);
                        TLObject tLObject = ts3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            str2 = df4.s(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize x = df4.x(((TLRPC.Photo) tLObject).sizes, ul.Z0(false), false, null, false);
                            photoSize = x;
                            str2 = df4.s(null, x);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject2 = ts3Var.a;
                            if (photoSize != null) {
                                TLRPC.Photo photo = (TLRPC.Photo) tLObject2;
                                if (ts3Var.d) {
                                    i3 = 2;
                                } else if (ts3Var.e) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                downloadController.getFileLoader().X(sr5.i(photoSize, photo), ts3Var.f, null, 0, i3);
                            } else if (tLObject2 instanceof TLRPC.Document) {
                                TLRPC.Document document4 = (TLRPC.Document) tLObject2;
                                df4 fileLoader = downloadController.getFileLoader();
                                String str5 = ts3Var.f;
                                if (ts3Var.d) {
                                    i2 = 2;
                                } else {
                                    i2 = 0;
                                }
                                fileLoader.Z(document4, str5, 0, i2);
                            }
                            arrayList.add(ts3Var);
                            hashMap2.put(str2, ts3Var);
                            downloadController.h.put(new Pair(Long.valueOf(ts3Var.c), Integer.valueOf(ts3Var.b)), ts3Var);
                        }
                    }
                    return;
                }
                return;
            case 13:
                ((r78) obj2).x1((r5a) obj, b2);
                return;
            default:
                ql0 ql0Var = (ql0) obj;
                kt9 kt9Var = ((ft9) obj2).a;
                if (kt9Var.E != null) {
                    kt9.c(ql0Var.b, "");
                    ((yo9) kt9Var.E).c(ql0Var, b2);
                    return;
                }
                return;
        }
    }

    public ye4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
