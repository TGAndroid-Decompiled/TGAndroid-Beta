package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.Utilities;
public final class zl0 {
    public static int A;
    public static yq B;
    public static boolean v;
    public static volatile boolean x;
    public static ThreadPoolExecutor z;
    public final xl0 a;
    public final int b;
    public final int c;
    public final AtomicInteger d = new AtomicInteger(0);
    public final ArrayList e;
    public final boolean f;
    public byte[] g;
    public final Object h;
    public int i;
    public boolean j;
    public volatile boolean k;
    public final byte l;
    public final File m;
    public int n;
    public final AtomicBoolean o;
    public final o1 p;
    public volatile boolean q;
    public volatile boolean r;
    public RandomAccessFile s;
    public BitmapFactory.Options t;
    public Bitmap u;
    public static final ConcurrentHashMap w = new ConcurrentHashMap();
    public static final int y = Utilities.j(Runtime.getRuntime().availableProcessors() - 2, 6, 1);

    public zl0(File file, xl0 xl0Var, wl0 wl0Var, int i, int i2, boolean z2, int i3) {
        String str;
        String str2;
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.h = new Object();
        this.o = new AtomicBoolean(false);
        this.p = new o1(this, (byte) 10);
        this.a = xl0Var;
        this.b = i;
        this.c = i2;
        this.l = wl0Var.a;
        String name = file.getName();
        if (z == null) {
            int i4 = y;
            z = new ThreadPoolExecutor(i4, i4, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        }
        File file2 = new File(le4.k(4), "acache");
        boolean z3 = true;
        if (!v) {
            file2.mkdir();
            v = true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(name);
        sb.append("_");
        sb.append(i);
        sb.append("_");
        sb.append(i2);
        if (z2) {
            str = "_nolimit";
        } else {
            str = " ";
        }
        sb.append(str);
        if (i3 != 0) {
            str2 = loa.k(i3, "_fitz");
        } else {
            str2 = "";
        }
        File file3 = new File(file2, c50.k(sb, str2, ".pcache2"));
        this.m = file3;
        this.f = (i >= pm.M(60.0f) || i2 >= pm.M(60.0f)) ? false : z3;
        if (oia.o() >= 2) {
            this.k = file3.exists();
            if (this.k) {
                try {
                    try {
                        randomAccessFile = new RandomAccessFile(file3, "r");
                        try {
                            this.q = randomAccessFile.readBoolean();
                            if (this.q && arrayList.isEmpty()) {
                                randomAccessFile.seek(randomAccessFile.readInt());
                                int readInt = randomAccessFile.readInt();
                                e(randomAccessFile, readInt > 10000 ? 0 : readInt);
                                if (arrayList.size() == 0) {
                                    this.q = false;
                                    this.k = false;
                                    file3.delete();
                                } else {
                                    if (this.s != randomAccessFile) {
                                        b();
                                    }
                                    this.s = randomAccessFile;
                                }
                            }
                            if (this.s != randomAccessFile) {
                                randomAccessFile.close();
                            }
                        } catch (Throwable th) {
                            th = th;
                            try {
                                th.printStackTrace();
                                this.m.delete();
                                this.k = false;
                                if (this.s != randomAccessFile && randomAccessFile != null) {
                                    randomAccessFile.close();
                                }
                            } catch (Throwable th2) {
                                try {
                                    if (this.s != randomAccessFile && randomAccessFile != null) {
                                        randomAccessFile.close();
                                    }
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        randomAccessFile = null;
                    }
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
        } else {
            this.k = false;
            this.q = false;
        }
    }

    public static void a(CountDownLatch[] countDownLatchArr) {
        for (CountDownLatch countDownLatch : countDownLatchArr) {
            if (countDownLatch != null) {
                boolean z2 = false;
                while (true) {
                    try {
                        countDownLatch.await();
                        break;
                    } catch (InterruptedException unused) {
                        z2 = true;
                    }
                }
                if (z2) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public static void d() {
        int i = A - 1;
        A = i;
        if (i <= 0) {
            A = 0;
            a79.V0.postRunnable(new ud((byte) 9));
        }
    }

    public final void b() {
        RandomAccessFile randomAccessFile = this.s;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zl0.c():void");
    }

    public final void e(RandomAccessFile randomAccessFile, int i) {
        if (i != 0) {
            byte[] bArr = new byte[i << 3];
            randomAccessFile.read(bArr);
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            for (int i2 = 0; i2 < i; i2++) {
                yl0 yl0Var = new yl0(i2);
                yl0Var.c = wrap.getInt();
                yl0Var.b = wrap.getInt();
                this.e.add(yl0Var);
            }
        }
    }

    public final byte[] f(yl0 yl0Var) {
        boolean z2;
        byte[] bArr;
        if (this.f && Thread.currentThread().getName().startsWith("DispatchQueuePoolThreadSafety_")) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            bArr = (byte[]) w.get(Thread.currentThread());
        } else {
            bArr = this.g;
        }
        if (bArr != null && bArr.length >= yl0Var.b) {
            return bArr;
        }
        byte[] bArr2 = new byte[(int) (yl0Var.b * 1.3f)];
        if (z2) {
            w.put(Thread.currentThread(), bArr2);
            if (!x) {
                x = true;
                pm.i3(this.p, 5000L);
            }
            return bArr2;
        }
        this.g = bArr2;
        return bArr2;
    }

    public final int g(int i, Bitmap bitmap) {
        RandomAccessFile randomAccessFile;
        boolean z2;
        BitmapFactory.Options options;
        if (!this.j) {
            RandomAccessFile randomAccessFile2 = null;
            try {
                if (this.q || this.k) {
                    if (!this.q || (randomAccessFile = this.s) == null) {
                        randomAccessFile = new RandomAccessFile(this.m, "r");
                        try {
                            this.q = randomAccessFile.readBoolean();
                            if (this.q && this.e.isEmpty()) {
                                randomAccessFile.seek(randomAccessFile.readInt());
                                e(randomAccessFile, randomAccessFile.readInt());
                            }
                            if (this.e.size() == 0) {
                                this.q = false;
                            }
                            if (!this.q) {
                                randomAccessFile.close();
                                return -1;
                            }
                        } catch (FileNotFoundException unused) {
                            randomAccessFile2 = randomAccessFile;
                            if (this.j && randomAccessFile2 != null) {
                                try {
                                    randomAccessFile2.close();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                            return -1;
                        } catch (Throwable th) {
                            th = th;
                            randomAccessFile2 = randomAccessFile;
                            qe4.g(th, false);
                            int i2 = this.n + 1;
                            this.n = i2;
                            if (i2 > 10) {
                                this.j = true;
                            }
                            if (this.j) {
                                randomAccessFile2.close();
                            }
                            return -1;
                        }
                    }
                    if (this.e.size() != 0) {
                        yl0 yl0Var = (yl0) this.e.get(Utilities.j(i, this.e.size() - 1, 0));
                        randomAccessFile.seek(yl0Var.c);
                        byte[] f = f(yl0Var);
                        randomAccessFile.readFully(f, 0, yl0Var.b);
                        if (!this.r) {
                            if (this.s != randomAccessFile) {
                                b();
                            }
                            this.s = randomAccessFile;
                        } else {
                            this.s = null;
                            randomAccessFile.close();
                        }
                        if (this.t == null) {
                            this.t = new BitmapFactory.Options();
                        }
                        if (bitmap.getConfig() == Bitmap.Config.ALPHA_8) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            Bitmap bitmap2 = this.u;
                            if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || this.u.getHeight() != bitmap.getHeight()) {
                                this.u = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                            }
                            options = this.t;
                            options.inBitmap = this.u;
                        } else {
                            options = this.t;
                            options.inBitmap = bitmap;
                        }
                        BitmapFactory.decodeByteArray(f, 0, yl0Var.b, options);
                        if (z2) {
                            Utilities.extractAlpha(this.u, bitmap);
                        }
                        this.t.inBitmap = null;
                        return 0;
                    }
                }
            } catch (FileNotFoundException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return -1;
    }

    public final boolean h() {
        if (this.q && this.k) {
            return false;
        }
        return true;
    }
}
