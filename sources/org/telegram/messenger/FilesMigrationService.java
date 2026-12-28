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
    public static dd0 e = null;
    public static boolean f = false;
    public int a;
    public int b;

    public static void a(zm3 zm3Var) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("systemConfig", 0);
        if (Environment.isExternalStorageLegacy() && !sharedPreferences.getBoolean("migration_to_scoped_storage_finished", false) && sharedPreferences.getInt("migration_to_scoped_storage_count", 0) < 5 && !f && e == null && !d) {
            if (Build.VERSION.SDK_INT >= 30) {
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (!TextUtils.isEmpty(fna.c0)) {
                    ArrayList g1 = nm.g1();
                    int size = g1.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        File file = (File) g1.get(i);
                        if (file.getAbsolutePath().startsWith(fna.c0)) {
                            externalStorageDirectory = file;
                            break;
                        }
                        i++;
                    }
                }
                c = new File(externalStorageDirectory, "Telegram").exists();
            }
            if (c) {
                dd0 dd0Var = new dd0((Context) zm3Var.getParentActivity(), false);
                dd0Var.l1 = zm3Var;
                dd0Var.setCanceledOnTouchOutside(false);
                Activity parentActivity = zm3Var.getParentActivity();
                LinearLayout m = rh4.m(parentActivity, 1);
                abb abbVar = new abb(parentActivity, dd0Var.a);
                abbVar.setStickerNum(7);
                abbVar.getImageReceiver().L(1);
                m.addView(abbVar, nqh.t(144, 144, 1, 0, 16, 0, 0));
                TextView textView = new TextView(parentActivity);
                textView.setGravity(8388611);
                int i2 = aje.d5;
                rh4.w(textView, i2, null, 1, 20.0f);
                textView.setText(ki6.M0(2131748065, null));
                m.addView(textView, nqh.d(-1, -2.0f, 0, 21.0f, 30.0f, 21.0f, 0.0f));
                TextView textView2 = new TextView(parentActivity);
                textView2.setGravity(8388611);
                textView2.setTextSize(1, 15.0f);
                cke.X(textView2, i2, null);
                textView2.setText(nm.X2(ki6.M0(2131748066, null)));
                m.addView(textView2, nqh.d(-1, -2.0f, 0, 21.0f, 15.0f, 21.0f, 16.0f));
                TextView textView3 = new TextView(parentActivity);
                textView3.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                textView3.setGravity(17);
                textView3.setTextSize(1, 14.0f);
                textView3.setTypeface(nm.o());
                textView3.setText(ki6.M0(2131748067, null));
                cke.X(textView3, aje.Bi, null);
                textView3.setBackground(sie.f(aje.xi, 6.0f));
                m.addView(textView3, nqh.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
                textView3.setOnClickListener(new th3(dd0Var, (byte) 12));
                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.addView(m);
                dd0Var.Q = scrollView;
                e = dd0Var;
                dd0Var.show();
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
                    convert.forEach(new p03(this, file2, (byte) 1));
                    convert.close();
                } catch (Exception e2) {
                    tg4.g(e2, true);
                }
                try {
                    file.delete();
                } catch (Exception e3) {
                    tg4.g(e3, true);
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
        xx7.c();
        rh4.t();
        Notification build = ml.b(this, xx7.n0).setContentTitle(ki6.M0(2131748064, null)).setAutoCancel(false).setSmallIcon(2131232483).build();
        d = true;
        new ki4(this).start();
        try {
            startForeground(301, build);
        } catch (Throwable th) {
            tg4.g(th, true);
        }
        return super.onStartCommand(intent, i, i2);
    }

    public final void onTimeout(int i, int i2) {
        tg4.b("FilesMigrationService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}
