package defpackage;

import android.media.MediaMetadataRetriever;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zj7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final int d;
    public final Object e;

    public zj7(jz1 jz1Var, int i, MediaMetadataRetriever mediaMetadataRetriever, long j) {
        this.a = (byte) 21;
        this.b = jz1Var;
        this.d = i;
        this.e = mediaMetadataRetriever;
        this.c = j;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zj7.a():void");
    }

    private final void b() {
        TLRPC.Chat Q;
        TLRPC.User j0;
        noa noaVar = (noa) this.b;
        byte[] bArr = (byte[]) this.e;
        StringBuilder sb = new StringBuilder();
        long j = this.c;
        sb.append(j);
        sb.append("_");
        int i = this.d;
        sb.append(i);
        sb.append("_");
        sb.append(Utilities.f(bArr));
        sb.append("_0");
        String sb2 = sb.toString();
        noaVar.r.put(sb2, Boolean.TRUE);
        HashMap hashMap = noaVar.s;
        List list = (List) hashMap.get(j + "_" + i);
        if (list == null) {
            list = new ArrayList();
            hashMap.put(j + "_" + i, list);
        }
        list.add(sb2);
        if (gl3.D(j)) {
            if (noaVar.getMessagesController().X1(Long.valueOf(j)) == null && (j0 = noaVar.getMessagesStorage().j0(j)) != null) {
                noaVar.getMessagesController().j4(j0, true, false);
            }
        } else {
            long j2 = -j;
            if (noaVar.getMessagesController().M0(Long.valueOf(j2)) == null && (Q = noaVar.getMessagesStorage().Q(j2)) != null) {
                noaVar.getMessagesController().b4(Q, true);
            }
        }
        TLRPC.TL_messages_getBotCallbackAnswer tL_messages_getBotCallbackAnswer = new TLRPC.TL_messages_getBotCallbackAnswer();
        tL_messages_getBotCallbackAnswer.peer = noaVar.getMessagesController().j1(j);
        tL_messages_getBotCallbackAnswer.msg_id = i;
        tL_messages_getBotCallbackAnswer.game = false;
        if (bArr != null) {
            tL_messages_getBotCallbackAnswer.flags |= 1;
            tL_messages_getBotCallbackAnswer.data = bArr;
        }
        noaVar.getConnectionsManager().sendRequest(tL_messages_getBotCallbackAnswer, new nh8(noaVar, sb2, list, (byte) 15), 2);
        noaVar.getMessagesController().r3(j, i, i, 0, false, 0L, 0, true, 0);
    }

    private final void c() {
        k2c k2cVar = (k2c) this.b;
        sr7 sr7Var = (sr7) this.e;
        long j = this.c;
        int i = this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            SQLiteDatabase sQLiteDatabase = sr7Var.b;
            Locale locale = Locale.US;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j + " AND +mid > 0 AND type = 4 ORDER BY date DESC, mid DESC", new Object[0]);
            while (queryFinalized.next()) {
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                if (byteBufferValue != null) {
                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                    TLdeserialize.readAttachPath(byteBufferValue, ztc.h(i).n);
                    byteBufferValue.reuse();
                    if (ug7.P3(TLdeserialize)) {
                        TLdeserialize.id = queryFinalized.intValue(1);
                        TLdeserialize.dialog_id = j;
                        ug7 ug7Var = new ug7(i, TLdeserialize, false, true);
                        arrayList.add(ug7Var);
                        arrayList2.add(new MediaSessionCompat$QueueItem(null, new MediaDescriptionCompat(j + "_" + arrayList.size(), ug7Var.z1(true), ug7Var.x1(true), null, null, null, null, null), arrayList2.size()));
                    }
                }
            }
            queryFinalized.dispose();
            Collections.reverse(arrayList);
            Collections.reverse(arrayList2);
        } catch (Exception e) {
            pj4.g(e, true);
        }
        cm.f3(new m00(k2cVar, i, j, arrayList, arrayList2, (byte) 13));
    }

    private final void d() {
        boc bocVar = (boc) this.b;
        ug7 ug7Var = (ug7) this.e;
        ug7Var.k.originalLanguage = "und";
        bocVar.getMessagesStorage().c2(this.c, ug7Var.k);
        bocVar.x.remove(Integer.valueOf(this.d));
    }

    private final void e() {
        jz1 jz1Var = (jz1) this.b;
        int i = this.d;
        MediaMetadataRetriever mediaMetadataRetriever = (MediaMetadataRetriever) this.e;
        long j = this.c;
        if (i != jz1Var.k0) {
            try {
                mediaMetadataRetriever.release();
                return;
            } catch (Exception unused) {
                return;
            }
        }
        synchronized (l1d.m0) {
            jz1Var.r = mediaMetadataRetriever;
        }
        if (j > 0) {
            jz1Var.a = j;
        }
        jz1Var.invalidate();
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zj7.run():void");
    }

    public zj7(sr7 sr7Var, int i, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.b = sr7Var;
        this.d = i;
        this.c = j;
        this.e = tLObject;
    }

    public zj7(Object obj, long j, int i, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = i;
        this.e = obj2;
    }

    public zj7(Object obj, long j, Object obj2, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.e = obj2;
        this.d = i;
    }

    public zj7(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = i;
        this.c = j;
    }

    public zj7(Object obj, Object obj2, long j, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.d = i;
    }
}
