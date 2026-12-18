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
    public static vc0 e = null;
    public static boolean f = false;
    public int a;
    public int b;

    public static void a(bp3 bp3Var) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("systemConfig", 0);
        if (Environment.isExternalStorageLegacy() && !sharedPreferences.getBoolean("migration_to_scoped_storage_finished", false) && sharedPreferences.getInt("migration_to_scoped_storage_count", 0) < 5 && !f && e == null && !d) {
            if (Build.VERSION.SDK_INT >= 30) {
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (!TextUtils.isEmpty(hwa.d0)) {
                    ArrayList f1 = cm.f1();
                    int size = f1.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        File file = (File) f1.get(i);
                        if (file.getAbsolutePath().startsWith(hwa.d0)) {
                            externalStorageDirectory = file;
                            break;
                        }
                        i++;
                    }
                }
                c = new File(externalStorageDirectory, "Telegram").exists();
            }
            if (c) {
                vc0 vc0Var = new vc0((Context) bp3Var.getParentActivity(), false);
                vc0Var.l1 = bp3Var;
                vc0Var.setCanceledOnTouchOutside(false);
                Activity parentActivity = bp3Var.getParentActivity();
                LinearLayout m = nk4.m(parentActivity, 1);
                skb skbVar = new skb(parentActivity, vc0Var.a);
                skbVar.setStickerNum(7);
                skbVar.getImageReceiver().L(1);
                m.addView(skbVar, zdf.t(144, 144, 1, 0, 16, 0, 0));
                TextView textView = new TextView(parentActivity);
                textView.setGravity(8388611);
                int i2 = j6c.d5;
                nk4.w(textView, i2, null, 1, 20.0f);
                textView.setText(on6.M0(2131748106, null));
                m.addView(textView, zdf.d(-1, -2.0f, 0, 21.0f, 30.0f, 21.0f, 0.0f));
                TextView textView2 = new TextView(parentActivity);
                textView2.setGravity(8388611);
                textView2.setTextSize(1, 15.0f);
                m7c.X(textView2, i2, null);
                textView2.setText(cm.V2(on6.M0(2131748107, null)));
                m.addView(textView2, zdf.d(-1, -2.0f, 0, 21.0f, 15.0f, 21.0f, 16.0f));
                TextView textView3 = new TextView(parentActivity);
                textView3.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
                textView3.setGravity(17);
                textView3.setTextSize(1, 14.0f);
                textView3.setTypeface(cm.o());
                textView3.setText(on6.M0(2131748108, null));
                m7c.X(textView3, j6c.Bi, null);
                textView3.setBackground(b6c.f(j6c.xi, 6.0f));
                m.addView(textView3, zdf.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
                textView3.setOnClickListener(new kk3(vc0Var, (byte) 11));
                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.addView(m);
                vc0Var.Q = scrollView;
                e = vc0Var;
                vc0Var.show();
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
                    convert.forEach(new q23(this, file2, (byte) 1));
                    convert.close();
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
                try {
                    file.delete();
                } catch (Exception e3) {
                    pj4.g(e3, true);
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
        t38.c();
        nk4.t();
        Notification build = bl.b(this, t38.n0).setContentTitle(on6.M0(2131748105, null)).setAutoCancel(false).setSmallIcon(2131232482).build();
        d = true;
        new gl4(this).start();
        try {
            startForeground(301, build);
        } catch (Throwable th) {
            pj4.g(th, true);
        }
        return super.onStartCommand(intent, i, i2);
    }

    public final void onTimeout(int i, int i2) {
        pj4.b("FilesMigrationService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}
