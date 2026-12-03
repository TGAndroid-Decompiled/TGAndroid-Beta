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
    public static xb0 e = null;
    public static boolean f = false;
    public int a;
    public int b;

    public static void a(rl3 rl3Var) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("systemConfig", 0);
        if (Environment.isExternalStorageLegacy() && !sharedPreferences.getBoolean("migration_to_scoped_storage_finished", false) && sharedPreferences.getInt("migration_to_scoped_storage_count", 0) < 5 && !f && e == null && !d) {
            if (Build.VERSION.SDK_INT >= 30) {
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (!TextUtils.isEmpty(lka.d0)) {
                    ArrayList d1 = ol.d1();
                    int size = d1.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        File file = (File) d1.get(i);
                        if (file.getAbsolutePath().startsWith(lka.d0)) {
                            externalStorageDirectory = file;
                            break;
                        }
                        i++;
                    }
                }
                c = new File(externalStorageDirectory, "Telegram").exists();
            }
            if (c) {
                xb0 xb0Var = new xb0((Context) rl3Var.getParentActivity(), false);
                xb0Var.i1 = rl3Var;
                xb0Var.setCanceledOnTouchOutside(false);
                Activity parentActivity = rl3Var.getParentActivity();
                LinearLayout m = wt2.m(parentActivity, 1);
                t8b t8bVar = new t8b(parentActivity, xb0Var.a);
                t8bVar.setStickerNum(7);
                t8bVar.getImageReceiver().M(1);
                m.addView(t8bVar, sye.t(144, 144, 1, 0, 16, 0, 0));
                TextView textView = new TextView(parentActivity);
                textView.setGravity(8388611);
                int i2 = wtb.j5;
                ig4.w(textView, i2, null, 1, 20.0f);
                textView.setText(of6.M0(2131748174, null));
                m.addView(textView, sye.d(-1, -2.0f, 0, 21.0f, 30.0f, 21.0f, 0.0f));
                TextView textView2 = new TextView(parentActivity);
                textView2.setGravity(8388611);
                textView2.setTextSize(1, 15.0f);
                uub.X(textView2, i2, null);
                textView2.setText(ol.T2(of6.M0(2131748175, null)));
                m.addView(textView2, sye.d(-1, -2.0f, 0, 21.0f, 15.0f, 21.0f, 16.0f));
                TextView textView3 = new TextView(parentActivity);
                textView3.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                textView3.setGravity(17);
                textView3.setTextSize(1, 14.0f);
                textView3.setTypeface(ol.o());
                textView3.setText(of6.M0(2131748176, null));
                uub.X(textView3, wtb.Ji, null);
                textView3.setBackground(ntb.f(wtb.Fi, 6.0f));
                m.addView(textView3, sye.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
                textView3.setOnClickListener(new kj3(xb0Var, (byte) 10));
                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.addView(m);
                xb0Var.N = scrollView;
                e = xb0Var;
                xb0Var.show();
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
                    convert.forEach(new r03(this, file2, (byte) 1));
                    convert.close();
                } catch (Exception e2) {
                    ue4.g(e2, true);
                }
                try {
                    file.delete();
                } catch (Exception e3) {
                    ue4.g(e3, true);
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
        eu7.c();
        wt2.q();
        Notification build = nk.b(this, eu7.k0).setContentTitle(of6.M0(2131748173, null)).setAutoCancel(false).setSmallIcon(2131232472).build();
        d = true;
        new jg4(this).start();
        try {
            startForeground(301, build);
        } catch (Throwable th) {
            ue4.g(th, true);
        }
        return super.onStartCommand(intent, i, i2);
    }

    public final void onTimeout(int i, int i2) {
        ue4.b("FilesMigrationService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}
