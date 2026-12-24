package defpackage;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_upload_getCdnFile;
import org.telegram.tlgen.TLMethod_upload_getCdnFileHashes;
import org.telegram.tlgen.TLMethod_upload_getFile;
import org.telegram.tlgen.TLMethod_upload_reuploadCdnFile;
public final class zr6 {
    public static final xr3 q = sr6.a();
    public static final AtomicLong r = new AtomicLong();
    public final int a;
    public final yr6 b;
    public final long c;
    public final int d;
    public final File e;
    public final File f;
    public volatile TLRPC.Document g;
    public RandomAccessFile h;
    public final BitSet i;
    public boolean k;
    public int l;
    public byte[] m;
    public byte[] n;
    public byte[] o;
    public final HashMap j = new HashMap();
    public final HashMap p = new HashMap();

    public zr6(int i, File file, TLRPC.Document document, yr6 yr6Var) {
        BitSet bitSet;
        this.a = i;
        this.g = document;
        this.b = yr6Var;
        long j = document.size;
        this.c = j;
        this.d = (int) ((32767 + j) / 32768);
        File file2 = new File(file, j47.p(new StringBuilder(), document.id, ".bin"));
        this.e = file2;
        File file3 = new File(file, j47.p(new StringBuilder(), document.id, ".mask32"));
        this.f = file3;
        if (file2.exists() && file2.length() == j && file3.exists()) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "r");
                byte[] bArr = new byte[(int) randomAccessFile.length()];
                randomAccessFile.readFully(bArr);
                bitSet = BitSet.valueOf(bArr);
                randomAccessFile.close();
            } catch (Exception e) {
                zf4.g(e, true);
            }
            this.i = bitSet;
        }
        bitSet = new BitSet(this.d);
        this.i = bitSet;
    }

    public final void a(ArrayList arrayList) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) obj;
                this.p.put(Long.valueOf(tL_fileHash.offset), tL_fileHash.hash);
            }
        }
    }

    public final synchronized void b() {
        RandomAccessFile randomAccessFile = this.h;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (IOException unused) {
            }
            this.h = null;
        }
    }

    public final void c(int i, int i2) {
        int i3;
        int intValue;
        int i4 = 0;
        while (true) {
            xr6[] xr6VarArr = new xr6[(i2 - i) + 1];
            synchronized (this) {
                i3 = 0;
                for (int i5 = i; i5 <= i2; i5++) {
                    if (!this.i.get(i5)) {
                        xr6 xr6Var = (xr6) this.j.get(Integer.valueOf(i5));
                        if (xr6Var == null) {
                            xr6Var = new xr6(i5);
                            this.j.put(Integer.valueOf(i5), xr6Var);
                            if (this.k) {
                                l(xr6Var);
                            }
                            h(xr6Var);
                        }
                        xr6VarArr[i3] = xr6Var;
                        i3++;
                    }
                }
            }
            if (i3 == 0) {
                return;
            }
            String str = null;
            for (int i6 = 0; i6 < i3; i6++) {
                try {
                    if (!xr6VarArr[i6].f.await(60L, TimeUnit.SECONDS)) {
                        str = "TIMEOUT";
                        synchronized (this) {
                            xr6 xr6Var2 = xr6VarArr[i6];
                            xr6Var2.e = false;
                            j(xr6Var2);
                        }
                    }
                    if (xr6VarArr[i6].g != null && str == null) {
                        str = xr6VarArr[i6].g;
                    }
                } catch (InterruptedException unused) {
                    vi6.l("interrupted");
                    return;
                }
            }
            if (str != null) {
                if (i4 + 1 < 4) {
                    if (vg4.r(str)) {
                        k(this.b.f(this.g));
                    } else if (!str.startsWith("FLOOD_WAIT_") && !str.startsWith("FLOOD_PREMIUM_WAIT_")) {
                        if (!"TIMEOUT".equals(str) && !str.startsWith("RETRY")) {
                            vi6.l(str);
                            return;
                        }
                    } else {
                        if (Utilities.z(str).intValue() <= 30) {
                            try {
                                Thread.sleep(Math.max(1, intValue) * 1000);
                            } catch (InterruptedException unused2) {
                                vi6.l("interrupted");
                                return;
                            }
                        } else {
                            vi6.l(str);
                            return;
                        }
                    }
                } else {
                    vi6.l(str);
                    return;
                }
            }
            i4++;
        }
    }

    public final void d(xr6 xr6Var, String str) {
        xr6Var.g = str;
        xr6Var.e = false;
        j(xr6Var);
        xr6Var.f.countDown();
    }

    public final void e(xr6 xr6Var, TLObject tLObject, TLObject tLObject2, TLRPC.TL_error tL_error) {
        byte[] bArr;
        synchronized (this) {
            if (!xr6Var.e) {
                return;
            }
            if (tL_error != null) {
                if ((tLObject instanceof TLMethod_upload_getCdnFile) && "FILE_TOKEN_INVALID".equals(tL_error.text)) {
                    this.k = false;
                    h(xr6Var);
                    return;
                }
                String str = tL_error.text;
                if (str == null) {
                    str = "ERROR_" + tL_error.code;
                }
                d(xr6Var, str);
                return;
            }
            if (tLObject2 instanceof TLRPC.TL_upload_fileCdnRedirect) {
                TLRPC.TL_upload_fileCdnRedirect tL_upload_fileCdnRedirect = (TLRPC.TL_upload_fileCdnRedirect) tLObject2;
                byte[] bArr2 = tL_upload_fileCdnRedirect.encryption_key;
                if (bArr2 != null && bArr2.length == 32 && (bArr = tL_upload_fileCdnRedirect.encryption_iv) != null && bArr.length == 16) {
                    this.k = true;
                    this.l = tL_upload_fileCdnRedirect.dc_id;
                    this.m = tL_upload_fileCdnRedirect.file_token;
                    this.n = bArr2;
                    this.o = bArr;
                    this.p.clear();
                    a(tL_upload_fileCdnRedirect.file_hashes);
                    l(xr6Var);
                    h(xr6Var);
                } else {
                    d(xr6Var, "BAD_CDN_REDIRECT");
                }
            } else if (tLObject2 instanceof TLRPC.TL_upload_cdnFileReuploadNeeded) {
                TLMethod_upload_reuploadCdnFile tLMethod_upload_reuploadCdnFile = new TLMethod_upload_reuploadCdnFile();
                tLMethod_upload_reuploadCdnFile.file_token = this.m;
                tLMethod_upload_reuploadCdnFile.request_token = ((TLRPC.TL_upload_cdnFileReuploadNeeded) tLObject2).request_token;
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_upload_reuploadCdnFile, new oz3(this, xr6Var, (byte) 25), null, null, 0, this.g.dc_id, 1, true);
            } else if (tLObject2 instanceof TLRPC.TL_upload_file) {
                NativeByteBuffer nativeByteBuffer = ((TLRPC.TL_upload_file) tLObject2).bytes;
                byte[] bArr3 = new byte[nativeByteBuffer.limit()];
                nativeByteBuffer.buffer.position(0);
                nativeByteBuffer.buffer.get(bArr3);
                q.postRunnable(new wr6(this, xr6Var, bArr3, (byte) 1));
            } else if (tLObject2 instanceof TLRPC.TL_upload_cdnFile) {
                NativeByteBuffer nativeByteBuffer2 = ((TLRPC.TL_upload_cdnFile) tLObject2).bytes;
                byte[] bArr4 = new byte[nativeByteBuffer2.limit()];
                nativeByteBuffer2.buffer.position(0);
                nativeByteBuffer2.buffer.get(bArr4);
                q.postRunnable(new wr6(this, xr6Var, bArr4, (byte) 2));
            } else {
                d(xr6Var, "UNEXPECTED_RESPONSE");
            }
        }
    }

    public final RandomAccessFile f() {
        if (this.h == null) {
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.e, "rw");
            this.h = randomAccessFile;
            long length = randomAccessFile.length();
            long j = this.c;
            if (length != j) {
                this.h.setLength(j);
            }
        }
        return this.h;
    }

    public final byte[] g(int i, long j) {
        if (j >= 0 && i >= 0) {
            long j2 = i + j;
            if (j2 <= this.c) {
                byte[] bArr = new byte[i];
                if (i == 0) {
                    return bArr;
                }
                c((int) (j / 32768), (int) ((j2 - 1) / 32768));
                synchronized (this) {
                    RandomAccessFile f = f();
                    f.seek(j);
                    f.readFully(bArr);
                }
                return bArr;
            }
        }
        long j3 = this.c;
        throw new IOException("range " + j + "+" + i + " out of " + j3);
    }

    public final void h(xr6 xr6Var) {
        byte[] bArr;
        long j = xr6Var.c;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a);
        if (this.k) {
            TLMethod_upload_getCdnFile tLMethod_upload_getCdnFile = new TLMethod_upload_getCdnFile();
            tLMethod_upload_getCdnFile.file_token = this.m;
            tLMethod_upload_getCdnFile.offset = j;
            tLMethod_upload_getCdnFile.limit = xr6Var.d;
            connectionsManager.sendRequest(tLMethod_upload_getCdnFile, new jd5(this, xr6Var, tLMethod_upload_getCdnFile, (byte) 11), null, null, 1, this.l, 2, true);
            return;
        }
        TLRPC.TL_inputDocumentFileLocation tL_inputDocumentFileLocation = new TLRPC.TL_inputDocumentFileLocation();
        tL_inputDocumentFileLocation.id = this.g.id;
        tL_inputDocumentFileLocation.access_hash = this.g.access_hash;
        if (this.g.file_reference != null) {
            bArr = this.g.file_reference;
        } else {
            bArr = new byte[0];
        }
        tL_inputDocumentFileLocation.file_reference = bArr;
        tL_inputDocumentFileLocation.thumb_size = "";
        TLMethod_upload_getFile tLMethod_upload_getFile = new TLMethod_upload_getFile();
        tLMethod_upload_getFile.location = tL_inputDocumentFileLocation;
        tLMethod_upload_getFile.offset = j;
        tLMethod_upload_getFile.limit = xr6Var.d;
        tLMethod_upload_getFile.cdn_supported = true;
        connectionsManager.sendRequest(tLMethod_upload_getFile, new jd5(this, xr6Var, tLMethod_upload_getFile, (byte) 12), null, null, 0, this.g.dc_id, 2, true);
    }

    public final void i(xr6 xr6Var, byte[] bArr, boolean z) {
        byte[] bArr2;
        long j = xr6Var.c;
        int min = (int) Math.min(xr6Var.d, this.c - j);
        if (bArr.length != min) {
            d(xr6Var, "SHORT_BLOCK_" + bArr.length + "_" + min);
            return;
        }
        if (z) {
            byte[] copyOf = Arrays.copyOf(this.o, 16);
            long j2 = j / 16;
            copyOf[15] = (byte) j2;
            copyOf[14] = (byte) (j2 >> 8);
            copyOf[13] = (byte) (j2 >> 16);
            copyOf[12] = (byte) (j2 >> 24);
            Utilities.aesCtrDecryptionByteArray(bArr, this.n, copyOf, 0, bArr.length, 0);
            byte[] bArr3 = (byte[]) this.p.get(Long.valueOf(j));
            if (bArr3 == null) {
                long j3 = xr6Var.c;
                TLMethod_upload_getCdnFileHashes tLMethod_upload_getCdnFileHashes = new TLMethod_upload_getCdnFileHashes();
                tLMethod_upload_getCdnFileHashes.file_token = this.m;
                tLMethod_upload_getCdnFileHashes.offset = j3;
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_upload_getCdnFileHashes, new ku0(this, j3, xr6Var, bArr, (byte) 3), null, null, 0, this.g.dc_id, 1, true);
                return;
            }
            try {
                bArr2 = MessageDigest.getInstance("SHA-256").digest(bArr);
            } catch (Exception unused) {
                bArr2 = new byte[0];
            }
            if (!Arrays.equals(bArr3, bArr2)) {
                zf4.d("map: cdn hash mismatch doc=" + this.g.id + " offset=" + j);
                this.k = false;
                d(xr6Var, "RETRY_CDN_HASH");
                return;
            }
        }
        m(xr6Var, bArr);
    }

    public final void j(xr6 xr6Var) {
        for (int i = xr6Var.a; i <= xr6Var.b; i++) {
            Integer valueOf = Integer.valueOf(i);
            HashMap hashMap = this.j;
            if (hashMap.get(valueOf) == xr6Var) {
                hashMap.remove(Integer.valueOf(i));
            }
        }
    }

    public final void k(TLRPC.Document document) {
        if (document != null && document.id == this.g.id) {
            this.g = document;
        }
    }

    public final void l(xr6 xr6Var) {
        int i = (xr6Var.a / 4) << 2;
        int min = Math.min(this.d - 1, i + 3);
        xr6Var.a = i;
        xr6Var.b = min;
        xr6Var.c = i << 15;
        xr6Var.d = 131072;
        while (i <= min) {
            if (!this.i.get(i)) {
                Integer valueOf = Integer.valueOf(i);
                HashMap hashMap = this.j;
                if (!hashMap.containsKey(valueOf)) {
                    hashMap.put(Integer.valueOf(i), xr6Var);
                }
            }
            i++;
        }
    }

    public final void m(xr6 xr6Var, byte[] bArr) {
        BitSet bitSet = this.i;
        try {
            RandomAccessFile f = f();
            f.seek(xr6Var.c);
            f.write(bArr);
            bitSet.set(xr6Var.a, xr6Var.b + 1);
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.f, "rw");
            byte[] byteArray = bitSet.toByteArray();
            randomAccessFile.setLength(0L);
            randomAccessFile.write(byteArray);
            randomAccessFile.close();
            r.addAndGet(bArr.length);
            d(xr6Var, null);
        } catch (IOException e) {
            zf4.g(e, true);
            d(xr6Var, "IO");
        }
    }
}
