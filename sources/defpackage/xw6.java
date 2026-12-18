package defpackage;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_map;
public final class xw6 {
    public static final xw6[] l = new xw6[4];
    public final int a;
    public final File b;
    public int c;
    public TL_map.mapIndex d;
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final LinkedHashSet g = new LinkedHashSet();
    public final HashMap h = new HashMap();
    public final HashMap i = new HashMap();
    public boolean j;
    public int k;

    public xw6(int i) {
        this.a = i;
        Context context = a.b;
        File externalFilesDir = context.getExternalFilesDir("maps");
        externalFilesDir = externalFilesDir == null ? new File(context.getFilesDir(), "maps") : externalFilesDir;
        externalFilesDir.mkdirs();
        this.b = externalFilesDir;
    }

    public static xw6 d(int i) {
        xw6 xw6Var;
        xw6[] xw6VarArr = l;
        xw6 xw6Var2 = xw6VarArr[i];
        if (xw6Var2 == null) {
            synchronized (xw6.class) {
                xw6Var = xw6VarArr[i];
                if (xw6Var == null) {
                    xw6Var = new xw6(i);
                    xw6VarArr[i] = xw6Var;
                }
            }
            return xw6Var;
        }
        return xw6Var2;
    }

    public final TLObject a(TLMethod tLMethod) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference();
        synchronized (this) {
            this.k++;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new sh5(atomicReference, atomicReference2, countDownLatch, (byte) 13), 2);
        try {
            if (countDownLatch.await(60L, TimeUnit.SECONDS)) {
                if (atomicReference2.get() == null) {
                    return (TLObject) atomicReference.get();
                }
                nn6.o(((TLRPC.TL_error) atomicReference2.get()).text);
                return null;
            }
            throw new IOException("TIMEOUT");
        } catch (InterruptedException unused) {
            nn6.o("interrupted");
            return null;
        }
    }

    public final void b() {
        int i;
        synchronized (this) {
            i = this.c;
        }
        TL_map.getMapIndex getmapindex = new TL_map.getMapIndex();
        getmapindex.version = i;
        TLObject a = a(getmapindex);
        if (a instanceof TL_map.mapIndex) {
            synchronized (this) {
                if (this.c != i) {
                    return;
                }
                TL_map.mapIndex mapindex = (TL_map.mapIndex) a;
                this.d = mapindex;
                TLRPC.Document[] documentArr = {mapindex.index, mapindex.style, mapindex.glyphs};
                for (int i2 = 0; i2 < 3; i2++) {
                    TLRPC.Document document = documentArr[i2];
                    qw6 qw6Var = (qw6) this.f.get(Long.valueOf(document.id));
                    if (qw6Var != null) {
                        qw6Var.k(document);
                    }
                }
                k();
                return;
            }
        }
        nn6.o("BAD_MAP_INDEX");
    }

    public final synchronized qw6 c(TLRPC.Document document, pw6 pw6Var) {
        qw6 qw6Var;
        qw6Var = (qw6) this.f.get(Long.valueOf(document.id));
        if (qw6Var == null) {
            qw6Var = new qw6(this.a, this.b, document, pw6Var);
            this.f.put(Long.valueOf(document.id), qw6Var);
        } else {
            qw6Var.k(document);
        }
        return qw6Var;
    }

    public final qw6 e(long j) {
        TLRPC.Document document;
        synchronized (this) {
            document = (TLRPC.Document) this.e.get(Long.valueOf(j));
        }
        if (document == null) {
            document = i(j);
        }
        return c(document, new o22(this, j, (byte) 9));
    }

    public final synchronized int f() {
        return this.k;
    }

    public final void g() {
        SerializedData serializedData;
        HashMap hashMap = this.e;
        File file = new File(this.b, cyb.h(new StringBuilder("release_"), this.c, ".dat"));
        if (file.exists()) {
            try {
                serializedData = new SerializedData(file);
                try {
                    if (serializedData.readInt32(true) == 1296126001) {
                        this.d = TL_map.mapIndex.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                        int readInt32 = serializedData.readInt32(true);
                        for (int i = 0; i < readInt32; i++) {
                            long readInt64 = serializedData.readInt64(true);
                            TLRPC.Document TLdeserialize = TLRPC.Document.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                            if (TLdeserialize != null) {
                                hashMap.put(Long.valueOf(readInt64), TLdeserialize);
                            }
                        }
                    }
                    serializedData.cleanup();
                } catch (Throwable th) {
                    th = th;
                    try {
                        pj4.g(th, true);
                        this.d = null;
                        hashMap.clear();
                    } finally {
                        if (serializedData != null) {
                            serializedData.cleanup();
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                serializedData = null;
            }
        }
    }

    public final int h() {
        int f = ep7.s1(this.a).q4.z.f();
        if (f != 0) {
            synchronized (this) {
                if (this.c != f) {
                    this.c = f;
                    this.d = null;
                    this.e.clear();
                    for (qw6 qw6Var : this.f.values()) {
                        qw6Var.b();
                    }
                    this.f.clear();
                    g();
                }
                if (this.d != null) {
                    return this.c;
                }
                b();
                return this.c;
            }
        }
        nn6.o("MAP_UNAVAILABLE");
        return 0;
    }

    public final TLRPC.Document i(long j) {
        TLRPC.Document document;
        synchronized (this) {
            TLRPC.Document document2 = (TLRPC.Document) this.e.get(Long.valueOf(j));
            if (document2 != null) {
                return document2;
            }
            CountDownLatch countDownLatch = (CountDownLatch) this.h.get(Long.valueOf(j));
            if (countDownLatch == null) {
                countDownLatch = new CountDownLatch(1);
                this.h.put(Long.valueOf(j), countDownLatch);
                this.g.add(Long.valueOf(j));
                if (!this.j) {
                    this.j = true;
                    jw6.b().postRunnable(new ww6(this, (byte) 0), 15L);
                }
            }
            try {
                countDownLatch.await(90L, TimeUnit.SECONDS);
                synchronized (this) {
                    document = (TLRPC.Document) this.e.get(Long.valueOf(j));
                    if (document == null) {
                        String str = (String) this.i.remove(Long.valueOf(j));
                        if (str == null) {
                            str = "MAP_PACK_TIMEOUT";
                        }
                        throw new IOException(str);
                    }
                }
                return document;
            } catch (InterruptedException unused) {
                nn6.o("interrupted");
                return null;
            }
        }
    }

    public final synchronized TL_map.mapIndex j() {
        TL_map.mapIndex mapindex;
        mapindex = this.d;
        if (mapindex == null) {
            throw new IOException("MAP_INDEX_NOT_LOADED");
        }
        return mapindex;
    }

    public final void k() {
        if (this.d == null) {
            return;
        }
        SerializedData serializedData = new SerializedData();
        serializedData.writeInt32(1296126001);
        this.d.serializeToStream(serializedData);
        HashMap hashMap = this.e;
        serializedData.writeInt32(hashMap.size());
        for (Map.Entry entry : hashMap.entrySet()) {
            serializedData.writeInt64(((Long) entry.getKey()).longValue());
            ((TLRPC.Document) entry.getValue()).serializeToStream(serializedData);
        }
        byte[] byteArray = serializedData.toByteArray();
        serializedData.cleanup();
        jw6.a().postRunnable(new ps6(new File(this.b, cyb.h(new StringBuilder("release_"), this.c, ".dat")), byteArray, (byte) 10));
    }

    public final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xw6.l():void");
    }
}
