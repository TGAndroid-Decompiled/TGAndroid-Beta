package org.telegram.utils.twidget;

import android.app.Service;
import android.content.Intent;
import android.content.res.AssetManager;
import android.os.Build;
import android.os.Debug;
import android.os.IBinder;
import android.os.Process;
import android.os.SystemClock;
import android.system.OsConstants;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipFile;
public class WidgetEngineService extends Service {
    public static volatile String b;
    public static String c;
    public static final ThreadPoolExecutor d = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new v30((byte) 11));
    public static volatile boolean e;
    public static boolean f;
    public static volatile boolean h;
    public final n a = new n(this);

    public static final class Forked extends WidgetEngineService {
    }

    public static byte[] c(dzb dzbVar, String str) {
        if (!str.contains("..") && !str.startsWith("/")) {
            InputStream i = dzbVar.i("WidgetJS/".concat(str));
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[16384];
                while (true) {
                    int read = i.read(bArr);
                    if (read != -1) {
                        byteArrayOutputStream.write(bArr, 0, read);
                    } else {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        i.close();
                        return byteArray;
                    }
                }
            } catch (Throwable th) {
                if (i != null) {
                    try {
                        i.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } else {
            pf6.i("Invalid bundle path");
            return null;
        }
    }

    public static boolean d() {
        if (Build.VERSION.SDK_INT >= 28 && Process.isIsolated()) {
            return true;
        }
        String str = b;
        if (str == null) {
            try {
                FileInputStream fileInputStream = new FileInputStream("/proc/self/cmdline");
                byte[] bArr = new byte[256];
                int read = fileInputStream.read(bArr);
                int i = 0;
                while (i < Math.max(0, read) && bArr[i] != 0) {
                    i++;
                }
                String str2 = new String(bArr, 0, i, StandardCharsets.UTF_8);
                fileInputStream.close();
                str = str2;
            } catch (Exception unused) {
                str = "";
            }
            b = str;
        }
        return str.contains(":widgets");
    }

    public static String e() {
        return "Widget engine: libtwidget did not load: " + WidgetSandboxNative.loadError();
    }

    public static native void exitNow(int i);

    public static void f(String str) {
        SystemClock.uptimeMillis();
        if (WidgetSandboxNative.available()) {
            ZipFile zipFile = new ZipFile(str);
            try {
                g(new dzb(zipFile, (byte) 21));
                zipFile.close();
                String[] strArr = {"WidgetEngineBackend", "WidgetSandboxBackend", "WidgetSandboxIntl", "WidgetPng", "IWidgetEngine$Stub", "IWidgetEngineCallback$Stub$Proxy"};
                for (int i = 0; i < 6; i++) {
                    String str2 = strArr[i];
                    try {
                        Class.forName("org.telegram.utils.twidget." + str2);
                    } catch (Throwable unused) {
                    }
                }
                return;
            } catch (Throwable th) {
                try {
                    zipFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        knb.g("libtwidget is missing");
    }

    public static native void fileGate(IBinder iBinder);

    public static synchronized String g(dzb dzbVar) {
        String[] strArr;
        int i;
        dzb dzbVar2 = dzbVar;
        synchronized (WidgetEngineService.class) {
            String str = c;
            if (str != null) {
                return str;
            }
            try {
                try {
                    InputStream i2 = dzbVar2.i("manifest.txt");
                    try {
                        String a = p7d.a(i2);
                        i2.close();
                        String[] split = a.split("\n");
                        int length = split.length;
                        byte[] bArr = null;
                        byte[] bArr2 = null;
                        byte[] bArr3 = null;
                        int i3 = 0;
                        while (i3 < length) {
                            String str2 = split[i3];
                            if (str2.isEmpty()) {
                                strArr = split;
                                i = length;
                            } else {
                                String[] split2 = str2.split(" ", 2);
                                byte[] c2 = c(dzbVar2, split2[1]);
                                StringBuilder sb = new StringBuilder();
                                byte[] digest = MessageDigest.getInstance("SHA-256").digest(c2);
                                int length2 = digest.length;
                                int i4 = 0;
                                while (i4 < length2) {
                                    sb.append(String.format("%02x", Integer.valueOf(digest[i4] & 255)));
                                    i4++;
                                    split = split;
                                    length = length;
                                }
                                strArr = split;
                                i = length;
                                if (split2[0].equals(sb.toString())) {
                                    String str3 = split2[1];
                                    int hashCode = str3.hashCode();
                                    if (hashCode != -1818708305) {
                                        if (hashCode != -1529025109) {
                                            if (hashCode == -754904710 && str3.equals("validator-bundle.js")) {
                                                bArr2 = c2;
                                            }
                                        } else if (str3.equals("renderer-bundle.js")) {
                                            bArr3 = c2;
                                        }
                                    } else if (str3.equals("sandbox-bundle.js")) {
                                        bArr = c2;
                                    }
                                } else {
                                    throw new IllegalStateException("Bundle checksum mismatch: " + split2[1]);
                                }
                            }
                            i3++;
                            dzbVar2 = dzbVar;
                            split = strArr;
                            length = i;
                        }
                        if (bArr != null && bArr2 != null) {
                            byte[] digest2 = MessageDigest.getInstance("SHA-256").digest(a.getBytes(StandardCharsets.UTF_8));
                            StringBuilder sb2 = new StringBuilder("assets:");
                            for (int i5 = 0; i5 < 12; i5++) {
                                sb2.append(String.format("%02x", Integer.valueOf(digest2[i5] & 255)));
                            }
                            WidgetSandboxNative.registerResources(sb2.toString().getBytes(StandardCharsets.UTF_8), bArr, bArr2, bArr3);
                            String sb3 = sb2.toString();
                            c = sb3;
                            return sb3;
                        }
                        throw new IllegalStateException("Widget bundles are missing");
                    } catch (Throwable th) {
                        if (i2 != null) {
                            try {
                                i2.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (RuntimeException e2) {
                    throw e2;
                }
            } catch (Exception e3) {
                throw new IllegalStateException("Widget bundles: " + e3);
            }
        }
    }

    private static native int installSeccomp(boolean z, boolean z2, boolean z3, int i);

    @Override
    public final IBinder onBind(Intent intent) {
        boolean z;
        if (!WidgetSandboxNative.available()) {
            return this.a;
        }
        if (Build.VERSION.SDK_INT >= 29 && !intent.getBooleanExtra("shared", true)) {
            z = false;
        } else {
            z = true;
        }
        AssetManager assets = getAssets();
        synchronized (WidgetEngineService.class) {
            if (!f) {
                f = true;
                h = !z;
                SystemClock.uptimeMillis();
                cpd.a();
                d.prestartCoreThread();
                try {
                    g(new dzb(assets, (byte) 22));
                } catch (RuntimeException e2) {
                    Log.e("WidgetEngine", "bundles", e2);
                }
                Debug.getNativeHeapAllocatedSize();
                SystemClock.uptimeMillis();
                if (!z) {
                    WidgetSandboxNative.reserveThreads(21);
                }
                SystemClock.uptimeMillis();
                int installSeccomp = installSeccomp(true, false, z, Build.VERSION.SDK_INT);
                if (installSeccomp != 0) {
                    if (installSeccomp != OsConstants.ENOSYS && installSeccomp != OsConstants.EINVAL) {
                        Log.e("WidgetEngine", "seccomp filter refused (errno " + installSeccomp + "): the engine does not start");
                        Process.killProcess(Process.myPid());
                    } else {
                        e = true;
                        Log.e("WidgetEngine", "no seccomp filter in this kernel (errno " + installSeccomp + "): the engine makes no session");
                    }
                }
            }
        }
        return this.a;
    }

    @Override
    public final void onCreate() {
        super.onCreate();
        SystemClock.uptimeMillis();
        if (!WidgetSandboxNative.available()) {
            Log.e("WidgetEngine", e());
        }
        SystemClock.uptimeMillis();
    }

    @Override
    public final boolean onUnbind(Intent intent) {
        if (h) {
            exitNow(0);
        }
        return false;
    }
}
