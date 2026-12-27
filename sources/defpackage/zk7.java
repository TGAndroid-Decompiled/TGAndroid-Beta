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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zk7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final int d;
    public final Object e;

    public zk7(a02 a02Var, int i, MediaMetadataRetriever mediaMetadataRetriever, long j) {
        this.a = (byte) 21;
        this.b = a02Var;
        this.d = i;
        this.e = mediaMetadataRetriever;
        this.c = j;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zk7.a():void");
    }

    private final void b() {
        TLRPC.Chat R;
        TLRPC.User k0;
        wpa wpaVar = (wpa) this.b;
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
        wpaVar.r.put(sb2, Boolean.TRUE);
        HashMap hashMap = wpaVar.s;
        List list = (List) hashMap.get(j + "_" + i);
        if (list == null) {
            list = new ArrayList();
            hashMap.put(j + "_" + i, list);
        }
        list.add(sb2);
        if (dm3.D(j)) {
            if (wpaVar.getMessagesController().b2(Long.valueOf(j)) == null && (k0 = wpaVar.getMessagesStorage().k0(j)) != null) {
                wpaVar.getMessagesController().p4(k0, true, false);
            }
        } else {
            long j2 = -j;
            if (wpaVar.getMessagesController().O0(Long.valueOf(j2)) == null && (R = wpaVar.getMessagesStorage().R(j2)) != null) {
                wpaVar.getMessagesController().h4(R, true);
            }
        }
        ?? tLMethod = new TLMethod();
        tLMethod.peer = wpaVar.getMessagesController().n1(j);
        tLMethod.msg_id = i;
        tLMethod.game = false;
        if (bArr != null) {
            tLMethod.data = bArr;
        }
        wpaVar.getConnectionsManager().sendRequest(tLMethod, new ui8(wpaVar, sb2, list, (byte) 14), 2);
        wpaVar.getMessagesController().w3(j, i, i, 0, false, 0L, 0, true, 0);
    }

    private final void c() {
        qnd qndVar = (qnd) this.b;
        at7 at7Var = (at7) this.e;
        long j = this.c;
        int i = this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            SQLiteDatabase sQLiteDatabase = at7Var.b;
            Locale locale = Locale.US;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j + " AND +mid > 0 AND type = 4 ORDER BY date DESC, mid DESC", new Object[0]);
            while (queryFinalized.next()) {
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                if (byteBufferValue != null) {
                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                    TLdeserialize.readAttachPath(byteBufferValue, mfe.h(i).n);
                    byteBufferValue.reuse();
                    if (vh7.W3(TLdeserialize)) {
                        TLdeserialize.id = queryFinalized.intValue(1);
                        TLdeserialize.dialog_id = j;
                        vh7 vh7Var = new vh7(i, TLdeserialize, false, true);
                        arrayList.add(vh7Var);
                        arrayList2.add(new MediaSessionCompat$QueueItem(null, new MediaDescriptionCompat(j + "_" + arrayList.size(), vh7Var.C1(true), vh7Var.A1(true), null, null, null, null, null), arrayList2.size()));
                    }
                }
            }
            queryFinalized.dispose();
            Collections.reverse(arrayList);
            Collections.reverse(arrayList2);
        } catch (Exception e) {
            mk4.g(e, true);
        }
        an.h3(new k10(qndVar, i, j, arrayList, arrayList2, (byte) 13));
    }

    private final void d() {
        l9e l9eVar = (l9e) this.b;
        vh7 vh7Var = (vh7) this.e;
        vh7Var.k.originalLanguage = "und";
        l9eVar.getMessagesStorage().d2(this.c, vh7Var.k);
        l9eVar.y.remove(Integer.valueOf(this.d));
    }

    private final void e() {
        a02 a02Var = (a02) this.b;
        int i = this.d;
        MediaMetadataRetriever mediaMetadataRetriever = (MediaMetadataRetriever) this.e;
        long j = this.c;
        if (i != a02Var.k0) {
            try {
                mediaMetadataRetriever.release();
                return;
            } catch (Exception unused) {
                return;
            }
        }
        synchronized (bne.m0) {
            a02Var.r = mediaMetadataRetriever;
        }
        if (j > 0) {
            a02Var.a = j;
        }
        a02Var.invalidate();
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zk7.run():void");
    }

    public zk7(at7 at7Var, int i, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.b = at7Var;
        this.d = i;
        this.c = j;
        this.e = tLObject;
    }

    public zk7(Object obj, long j, int i, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = i;
        this.e = obj2;
    }

    public zk7(Object obj, long j, Object obj2, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.e = obj2;
        this.d = i;
    }

    public zk7(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = i;
        this.c = j;
    }

    public zk7(Object obj, Object obj2, long j, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.d = i;
    }
}
