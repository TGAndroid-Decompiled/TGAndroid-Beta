package defpackage;

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import j$.util.concurrent.ConcurrentMap$EL;
import java.io.File;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class xk4 implements ib3, vi4 {
    public static final ConcurrentHashMap L = new ConcurrentHashMap();
    public static final ConcurrentHashMap M = new ConcurrentHashMap();
    public boolean H = true;
    public final ArrayList I = new ArrayList(1);
    public int J;
    public ob3 K;
    public ui4 a;
    public Uri b;
    public long c;
    public long d;
    public long e;
    public boolean f;
    public long h;
    public CountDownLatch n;
    public RandomAccessFile r;
    public TLRPC.TL_document s;
    public Object w;
    public int x;
    public File y;

    public static Uri d(int i, Object obj, TLRPC.Document document) {
        String s = kj4.s(null, document);
        kj4.H(i);
        File K = kj4.K(document);
        if (K != null && K.exists()) {
            return Uri.fromFile(K);
        }
        try {
            StringBuilder sb = new StringBuilder("?account=");
            sb.append(i);
            sb.append("&id=");
            sb.append(document.id);
            sb.append("&hash=");
            sb.append(document.access_hash);
            sb.append("&dc=");
            sb.append(document.dc_id);
            sb.append("&size=");
            sb.append(document.size);
            sb.append("&mime=");
            sb.append(URLEncoder.encode(document.mime_type, "UTF-8"));
            sb.append("&rid=");
            sb.append(kj4.H(i).G(obj));
            sb.append("&name=");
            sb.append(URLEncoder.encode(kj4.C(document), "UTF-8"));
            sb.append("&reference=");
            byte[] bArr = document.file_reference;
            if (bArr == null) {
                bArr = new byte[0];
            }
            sb.append(Utilities.f(bArr));
            String sb2 = sb.toString();
            return Uri.parse("tg://" + s + sb2);
        } catch (UnsupportedEncodingException e) {
            pj4.g(e, true);
            return null;
        }
    }

    @Override
    public final void a() {
        CountDownLatch countDownLatch = this.n;
        this.n = null;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    @Override
    public final void addTransferListener(olc olcVar) {
        olcVar.getClass();
        ArrayList arrayList = this.I;
        if (!arrayList.contains(olcVar)) {
            arrayList.add(olcVar);
            this.J++;
        }
    }

    public final void b(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk4.b(int):void");
    }

    public final int c() {
        Integer num = (Integer) ConcurrentMap$EL.getOrDefault(M, Long.valueOf(this.s.id), null);
        if (num != null) {
            return num.intValue();
        }
        return 3;
    }

    @Override
    public final void close() {
        pj4.d("FileStreamLoadOperation " + this.s.id + " close me=" + this);
        ui4 ui4Var = this.a;
        if (ui4Var != null) {
            Utilities.d.b(new li4(ui4Var, this, (byte) 1));
        }
        RandomAccessFile randomAccessFile = this.r;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (Exception e) {
                pj4.g(e, true);
            }
            this.r = null;
        }
        this.b = null;
        L.remove(Long.valueOf(this.s.id));
        if (this.f) {
            this.f = false;
            ob3 ob3Var = this.K;
            String str = ovc.a;
            for (int i = 0; i < this.J; i++) {
                ((ve3) ((olc) this.I.get(i))).g(ob3Var, this.H);
            }
            this.K = null;
        }
        CountDownLatch countDownLatch = this.n;
        if (countDownLatch != null) {
            countDownLatch.countDown();
            this.n = null;
        }
    }

    @Override
    public final Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    @Override
    public final Uri getUri() {
        return this.b;
    }

    @Override
    public final long open(defpackage.ob3 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk4.open(ob3):long");
    }

    @Override
    public final int read(byte[] r27, int r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk4.read(byte[], int, int):int");
    }
}
