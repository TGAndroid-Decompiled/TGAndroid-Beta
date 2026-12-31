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
    public static yc0 e = null;
    public static boolean f = false;
    public int a;
    public int b;

    public static void a(jl3 jl3Var) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("systemConfig", 0);
        if (Environment.isExternalStorageLegacy() && !sharedPreferences.getBoolean("migration_to_scoped_storage_finished", false) && sharedPreferences.getInt("migration_to_scoped_storage_count", 0) < 5 && !f && e == null && !d) {
            if (Build.VERSION.SDK_INT >= 30) {
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (!TextUtils.isEmpty(oia.c0)) {
                    ArrayList g1 = pm.g1();
                    int size = g1.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        File file = (File) g1.get(i);
                        if (file.getAbsolutePath().startsWith(oia.c0)) {
                            externalStorageDirectory = file;
                            break;
                        }
                        i++;
                    }
                }
                c = new File(externalStorageDirectory, "Telegram").exists();
            }
            if (c) {
                yc0 yc0Var = new yc0((Context) jl3Var.getParentActivity(), false);
                yc0Var.l1 = jl3Var;
                yc0Var.setCanceledOnTouchOutside(false);
                Activity parentActivity = jl3Var.getParentActivity();
                LinearLayout n = of4.n(parentActivity, 1);
                s5b s5bVar = new s5b(parentActivity, yc0Var.a);
                s5bVar.setStickerNum(7);
                s5bVar.getImageReceiver().L(1);
                n.addView(s5bVar, g2i.t(144, 144, 1, 0, 16, 0, 0));
                TextView textView = new TextView(parentActivity);
                textView.setGravity(8388611);
                int i2 = ave.d5;
                of4.x(textView, i2, null, 1, 20.0f);
                textView.setText(rf6.M0(2131748032, null));
                n.addView(textView, g2i.d(-1, -2.0f, 0, 21.0f, 30.0f, 21.0f, 0.0f));
                TextView textView2 = new TextView(parentActivity);
                textView2.setGravity(8388611);
                textView2.setTextSize(1, 15.0f);
                bwe.X(textView2, i2, null);
                textView2.setText(pm.X2(rf6.M0(2131748033, null)));
                n.addView(textView2, g2i.d(-1, -2.0f, 0, 21.0f, 15.0f, 21.0f, 16.0f));
                TextView textView3 = new TextView(parentActivity);
                textView3.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                textView3.setGravity(17);
                textView3.setTextSize(1, 14.0f);
                textView3.setTypeface(pm.o());
                textView3.setText(rf6.M0(2131748034, null));
                bwe.X(textView3, ave.Bi, null);
                textView3.setBackground(sue.f(ave.xi, 6.0f));
                n.addView(textView3, g2i.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
                textView3.setOnClickListener(new dg3(yc0Var, (byte) 12));
                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.addView(n);
                yc0Var.Q = scrollView;
                e = yc0Var;
                yc0Var.show();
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
                    convert.forEach(new cz2(this, file2, (byte) 1));
                    convert.close();
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
                try {
                    file.delete();
                } catch (Exception e3) {
                    qe4.g(e3, true);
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
        vu7.c();
        of4.u();
        Notification build = ol.b(this, vu7.n0).setContentTitle(rf6.M0(2131748031, null)).setAutoCancel(false).setSmallIcon(2131232483).build();
        d = true;
        new hg4(this).start();
        try {
            startForeground(301, build);
        } catch (Throwable th) {
            qe4.g(th, true);
        }
        return super.onStartCommand(intent, i, i2);
    }

    public final void onTimeout(int i, int i2) {
        qe4.b("FilesMigrationService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}
