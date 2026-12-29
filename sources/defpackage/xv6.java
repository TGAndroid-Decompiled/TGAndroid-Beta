package defpackage;

import android.app.DownloadManager;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class xv6 implements ax7 {
    public final j5 a;
    public final ze b;
    public final ArrayList c;
    public float e;
    public boolean f;
    public boolean h;
    public int n;
    public CountDownLatch r;
    public final vm7 s;
    public final boolean w;
    public final HashMap d = new HashMap();
    public final AtomicBoolean x = new AtomicBoolean();

    public xv6(Context context, j5 j5Var, ArrayList arrayList, vm7 vm7Var) {
        y73 y73Var;
        this.a = j5Var;
        this.c = arrayList;
        this.s = vm7Var;
        this.w = ((dc7) arrayList.get(0)).W3();
        ex7.f(j5Var.a).a(this, ex7.a2);
        int i = j5Var.a;
        ex7.f(i).a(this, ex7.Z1);
        ex7.f(i).a(this, ex7.b2);
        if (PhotoViewer.s0().W0()) {
            y73Var = new y73();
        } else {
            y73Var = null;
        }
        ze zeVar = new ze(2, y73Var, context);
        this.b = zeVar;
        zeVar.n(fj6.M0(2131748415, null));
        zeVar.setCancelable(true);
        zeVar.L = true;
        zeVar.setOnCancelListener(new vt0(this, (byte) 14));
    }

    public final void a(java.io.File r28, java.io.File r29, java.lang.String r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xv6.a(java.io.File, java.io.File, java.lang.String):void");
    }

    public final boolean b(dc7 dc7Var) {
        TLRPC.MessageMedia s1;
        TLRPC.Photo photo;
        TLRPC.PhotoSize y;
        ?? r2;
        ?? r6;
        boolean z = false;
        if (!dc7Var.R3() || (s1 = dc7.s1(dc7Var.k)) == null || (photo = s1.photo) == null || s1.document == null || (y = pg4.y(photo.sizes, nm.b1(true), false, null, true)) == null) {
            return false;
        }
        pg4.I(this.a.a);
        File M = pg4.M(y, null, false, true);
        File M2 = pg4.M(s1.document, null, false, true);
        if (M != null && M.exists()) {
            r2 = 0;
        } else {
            r2 = 1;
        }
        if (M2 != null && M2.exists()) {
            r6 = 0;
        } else {
            r6 = 1;
        }
        int i = r2 + r6;
        if (i > 0) {
            this.r = new CountDownLatch(i);
            nm.h3(new ry6(this, (boolean) r2, y, dc7Var, s1.photo, (boolean) r6, s1.document));
            this.r.await();
        }
        if (!this.f) {
            if (M == null || !M.exists()) {
                M = pg4.M(y, null, true, true);
            }
            if (M2 == null || !M2.exists()) {
                M2 = pg4.M(s1.document, null, true, true);
            }
            if (M != null && M.exists() && M2 != null && M2.exists()) {
                String F = pg4.F(M);
                if (TextUtils.isEmpty(F)) {
                    F = "jpg";
                }
                String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(F.toLowerCase());
                if (TextUtils.isEmpty(mimeTypeFromExtension)) {
                    mimeTypeFromExtension = "image/jpeg";
                }
                String q0 = nm.q0(0, F);
                if (Build.VERSION.SDK_INT >= 29) {
                    ContentValues contentValues = new ContentValues();
                    Uri contentUri = MediaStore.Downloads.getContentUri("external_primary");
                    contentValues.put("relative_path", new File(Environment.DIRECTORY_DOWNLOADS, "Telegram") + File.separator);
                    contentValues.put("_display_name", q0);
                    contentValues.put("mime_type", mimeTypeFromExtension);
                    Uri insert = a.b.getContentResolver().insert(contentUri, contentValues);
                    if (insert != null) {
                        OutputStream openOutputStream = a.b.getContentResolver().openOutputStream(insert);
                        if (openOutputStream != null) {
                            try {
                                MediaController.G0(M, M2, openOutputStream, null);
                                z = !this.f;
                                openOutputStream.close();
                            } catch (Throwable th) {
                                try {
                                    openOutputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        }
                        if (z) {
                            this.n++;
                        } else {
                            try {
                                a.b.getContentResolver().delete(insert, null, null);
                            } catch (Exception unused) {
                            }
                        }
                    }
                } else {
                    File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "Telegram");
                    file.mkdirs();
                    File file2 = new File(file, q0);
                    if (!file2.exists()) {
                        file2.createNewFile();
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        MediaController.G0(M, M2, fileOutputStream, null);
                        fileOutputStream.close();
                        if (this.f) {
                            file2.delete();
                        } else {
                            ((DownloadManager) a.b.getSystemService("download")).addCompletedDownload(file2.getName(), file2.getName(), false, mimeTypeFromExtension, file2.getAbsolutePath(), file2.length(), true);
                            this.n++;
                        }
                    } catch (Throwable th3) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                }
                float size = (100.0f / this.c.size()) + this.e;
                this.e = size;
                nm.h3(new vv6(this, (int) size, (byte) 4));
                return true;
            }
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.a2;
        HashMap hashMap = this.d;
        if (i != i3 && i != ex7.b2) {
            if (i == ex7.Z1 && hashMap.containsKey((String) objArr[0])) {
                nm.h3(new vv6(this, (int) h50.B(((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()), this.c.size(), 100.0f, this.e), (byte) 0));
            }
        } else if (hashMap.remove((String) objArr[0]) != null) {
            this.r.countDown();
        }
    }
}
