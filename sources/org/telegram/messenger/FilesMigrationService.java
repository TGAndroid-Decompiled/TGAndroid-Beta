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
    public static dc0 e = null;
    public static boolean f = false;
    public int a;
    public int b;

    public static void a(xl3 xl3Var) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("systemConfig", 0);
        if (Environment.isExternalStorageLegacy() && !sharedPreferences.getBoolean("migration_to_scoped_storage_finished", false) && sharedPreferences.getInt("migration_to_scoped_storage_count", 0) < 5 && !f && e == null && !d) {
            if (Build.VERSION.SDK_INT >= 30) {
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (!TextUtils.isEmpty(fma.d0)) {
                    ArrayList e1 = ul.e1();
                    int size = e1.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        File file = (File) e1.get(i);
                        if (file.getAbsolutePath().startsWith(fma.d0)) {
                            externalStorageDirectory = file;
                            break;
                        }
                        i++;
                    }
                }
                c = new File(externalStorageDirectory, "Telegram").exists();
            }
            if (c) {
                dc0 dc0Var = new dc0((Context) xl3Var.getParentActivity(), false);
                dc0Var.i1 = xl3Var;
                dc0Var.setCanceledOnTouchOutside(false);
                Activity parentActivity = xl3Var.getParentActivity();
                LinearLayout l = gu2.l(parentActivity, 1);
                qab qabVar = new qab(parentActivity, dc0Var.a);
                qabVar.setStickerNum(7);
                qabVar.getImageReceiver().M(1);
                l.addView(qabVar, n0f.t(144, 144, 1, 0, 16, 0, 0));
                TextView textView = new TextView(parentActivity);
                textView.setGravity(8388611);
                int i2 = svb.j5;
                xg4.w(textView, i2, null, 1, 20.0f);
                textView.setText(fg6.M0(2131748175, null));
                l.addView(textView, n0f.d(-1, -2.0f, 0, 21.0f, 30.0f, 21.0f, 0.0f));
                TextView textView2 = new TextView(parentActivity);
                textView2.setGravity(8388611);
                textView2.setTextSize(1, 15.0f);
                qwb.X(textView2, i2, null);
                textView2.setText(ul.U2(fg6.M0(2131748176, null)));
                l.addView(textView2, n0f.d(-1, -2.0f, 0, 21.0f, 15.0f, 21.0f, 16.0f));
                TextView textView3 = new TextView(parentActivity);
                textView3.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
                textView3.setGravity(17);
                textView3.setTextSize(1, 14.0f);
                textView3.setTypeface(ul.o());
                textView3.setText(fg6.M0(2131748177, null));
                qwb.X(textView3, svb.Hi, null);
                textView3.setBackground(jvb.f(svb.Di, 6.0f));
                l.addView(textView3, n0f.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
                textView3.setOnClickListener(new qj3(dc0Var, (byte) 10));
                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.addView(l);
                dc0Var.N = scrollView;
                e = dc0Var;
                dc0Var.show();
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
                    convert.forEach(new w03(this, file2, (byte) 1));
                    convert.close();
                } catch (Exception e2) {
                    if4.g(e2, true);
                }
                try {
                    file.delete();
                } catch (Exception e3) {
                    if4.g(e3, true);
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
        xv7.c();
        gu2.p();
        Notification build = uk.b(this, xv7.k0).setContentTitle(fg6.M0(2131748174, null)).setAutoCancel(false).setSmallIcon(2131232476).build();
        d = true;
        new yg4(this).start();
        try {
            startForeground(301, build);
        } catch (Throwable th) {
            if4.g(th, true);
        }
        return super.onStartCommand(intent, i, i2);
    }

    public final void onTimeout(int i, int i2) {
        if4.b("FilesMigrationService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}
