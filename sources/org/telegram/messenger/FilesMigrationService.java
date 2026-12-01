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
    public static kb0 e = null;
    public static boolean f = false;
    public int a;
    public int b;

    public static void a(yk3 yk3Var) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("systemConfig", 0);
        if (Environment.isExternalStorageLegacy() && !sharedPreferences.getBoolean("migration_to_scoped_storage_finished", false) && sharedPreferences.getInt("migration_to_scoped_storage_count", 0) < 5 && !f && e == null && !d) {
            if (Build.VERSION.SDK_INT >= 30) {
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (!TextUtils.isEmpty(vja.e0)) {
                    ArrayList d1 = gl.d1();
                    int size = d1.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        File file = (File) d1.get(i);
                        if (file.getAbsolutePath().startsWith(vja.e0)) {
                            externalStorageDirectory = file;
                            break;
                        }
                        i++;
                    }
                }
                c = new File(externalStorageDirectory, "Telegram").exists();
            }
            if (c) {
                kb0 kb0Var = new kb0((Context) yk3Var.getParentActivity(), false);
                kb0Var.i1 = yk3Var;
                kb0Var.setCanceledOnTouchOutside(false);
                Activity parentActivity = yk3Var.getParentActivity();
                LinearLayout l = of4.l(parentActivity, 1);
                a8b a8bVar = new a8b(parentActivity, kb0Var.a);
                a8bVar.setStickerNum(7);
                a8bVar.getImageReceiver().M(1);
                l.addView(a8bVar, uxe.t(144, 144, 1, 0, 16, 0, 0));
                TextView textView = new TextView(parentActivity);
                textView.setGravity(8388611);
                int i2 = ctb.j5;
                of4.x(textView, i2, null, 1, 20.0f);
                textView.setText(ve6.M0(2131748177, null));
                l.addView(textView, uxe.d(-1, -2.0f, 0, 21.0f, 30.0f, 21.0f, 0.0f));
                TextView textView2 = new TextView(parentActivity);
                textView2.setGravity(8388611);
                textView2.setTextSize(1, 15.0f);
                aub.X(textView2, i2, null);
                textView2.setText(gl.T2(ve6.M0(2131748178, null)));
                l.addView(textView2, uxe.d(-1, -2.0f, 0, 21.0f, 15.0f, 21.0f, 16.0f));
                TextView textView3 = new TextView(parentActivity);
                textView3.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                textView3.setGravity(17);
                textView3.setTextSize(1, 14.0f);
                textView3.setTypeface(gl.o());
                textView3.setText(ve6.M0(2131748179, null));
                aub.X(textView3, ctb.Ji, null);
                textView3.setBackground(usb.f(ctb.Fi, 6.0f));
                l.addView(textView3, uxe.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
                textView3.setOnClickListener(new ri3(kb0Var, (byte) 10));
                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.addView(l);
                kb0Var.N = scrollView;
                e = kb0Var;
                kb0Var.show();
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
                    convert.forEach(new yz2(this, file2, (byte) 1));
                    convert.close();
                } catch (Exception e2) {
                    ae4.g(e2, true);
                }
                try {
                    file.delete();
                } catch (Exception e3) {
                    ae4.g(e3, true);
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
        ot7.c();
        et2.p();
        Notification build = fk.b(this, ot7.k0).setContentTitle(ve6.M0(2131748176, null)).setAutoCancel(false).setSmallIcon(2131232471).build();
        d = true;
        new pf4(this).start();
        try {
            startForeground(301, build);
        } catch (Throwable th) {
            ae4.g(th, true);
        }
        return super.onStartCommand(intent, i, i2);
    }

    public final void onTimeout(int i, int i2) {
        ae4.b("FilesMigrationService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}
