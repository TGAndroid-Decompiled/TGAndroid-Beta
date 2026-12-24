package org.telegram.messenger;

import android.app.Activity;
import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Environment;
import android.os.IBinder;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import j$.util.stream.Stream;
import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
public class FilesMigrationService extends Service {
    public static boolean c = false;
    public static boolean d = false;
    public static vd0 e = null;
    public static boolean f = false;
    public int a;
    public int b;

    public static void a(gq3 gq3Var) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("systemConfig", 0);
        if (Environment.isExternalStorageLegacy() && !sharedPreferences.getBoolean("migration_to_scoped_storage_finished", false) && sharedPreferences.getInt("migration_to_scoped_storage_count", 0) < 5 && !f && e == null && !d) {
            if (Build.VERSION.SDK_INT >= 30) {
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (!TextUtils.isEmpty(yxa.c0)) {
                    ArrayList g1 = cn.g1();
                    int size = g1.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        File file = (File) g1.get(i);
                        if (file.getAbsolutePath().startsWith(yxa.c0)) {
                            externalStorageDirectory = file;
                            break;
                        }
                        i++;
                    }
                }
                c = new File(externalStorageDirectory, "Telegram").exists();
            }
            if (c) {
                vd0 vd0Var = new vd0((Context) gq3Var.getParentActivity(), false);
                vd0Var.l1 = gq3Var;
                vd0Var.setCanceledOnTouchOutside(false);
                Activity parentActivity = gq3Var.getParentActivity();
                LinearLayout m = rl4.m(parentActivity, 1);
                pmb pmbVar = new pmb(parentActivity, vd0Var.a);
                pmbVar.setStickerNum(7);
                pmbVar.getImageReceiver().L(1);
                m.addView(pmbVar, mgf.t(144, 144, 1, 0, 16, 0, 0));
                TextView textView = new TextView(parentActivity);
                textView.setGravity(8388611);
                int i2 = l8c.d5;
                rl4.w(textView, i2, null, 1, 20.0f);
                textView.setText(xo6.M0(2131748062, null));
                m.addView(textView, mgf.d(-1, -2.0f, 0, 21.0f, 30.0f, 21.0f, 0.0f));
                TextView textView2 = new TextView(parentActivity);
                textView2.setGravity(8388611);
                textView2.setTextSize(1, 15.0f);
                n9c.X(textView2, i2, null);
                textView2.setText(cn.W2(xo6.M0(2131748063, null)));
                m.addView(textView2, mgf.d(-1, -2.0f, 0, 21.0f, 15.0f, 21.0f, 16.0f));
                TextView textView3 = new TextView(parentActivity);
                textView3.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                textView3.setGravity(17);
                textView3.setTextSize(1, 14.0f);
                textView3.setTypeface(cn.o());
                textView3.setText(xo6.M0(2131748064, null));
                n9c.X(textView3, l8c.Bi, null);
                textView3.setBackground(d8c.f(l8c.xi, 6.0f));
                m.addView(textView3, mgf.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
                textView3.setOnClickListener(new xk3(vd0Var, (byte) 12));
                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.addView(m);
                vd0Var.Q = scrollView;
                e = vd0Var;
                vd0Var.show();
                f = true;
                sharedPreferences.edit().putInt("migration_to_scoped_storage_count", sharedPreferences.getInt("migration_to_scoped_storage_count", 0) + 1).apply();
                return;
            }
            sharedPreferences.edit().putBoolean("migration_to_scoped_storage_finished", true).apply();
        }
    }

    public static int b(File file) {
        File[] listFiles;
        if (!file.exists() || (listFiles = file.listFiles()) == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < listFiles.length; i2++) {
            if (listFiles[i2].isDirectory()) {
                i = b(listFiles[i2]) + i;
            } else {
                i++;
            }
        }
        return i;
    }

    public final void c(File file, File file2) {
        Stream convert;
        if (file.exists()) {
            if (file2.exists() || file2.mkdir()) {
                try {
                    convert = Stream.VivifiedWrapper.convert(Files.list(file.toPath()));
                    convert.forEach(new s33(this, file2, (byte) 1));
                    convert.close();
                } catch (Exception e2) {
                    tk4.g(e2, true);
                }
                try {
                    file.delete();
                } catch (Exception e3) {
                    tk4.g(e3, true);
                }
            }
        }
    }

    @Override
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        h58.c();
        rl4.t();
        Notification build = bm.b(this, h58.n0).setContentTitle(xo6.M0(2131748061, null)).setAutoCancel(false).setSmallIcon(2131232483).build();
        d = true;
        new km4(this).start();
        try {
            startForeground(301, build);
        } catch (Throwable th) {
            tk4.g(th, true);
        }
        return super.onStartCommand(intent, i, i2);
    }

    public final void onTimeout(int i, int i2) {
        tk4.b("FilesMigrationService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}
