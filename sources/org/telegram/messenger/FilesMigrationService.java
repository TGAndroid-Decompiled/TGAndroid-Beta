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
    public static ic0 e = null;
    public static boolean f = false;
    public int a;
    public int b;

    public static void a(bm3 bm3Var) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("systemConfig", 0);
        if (Environment.isExternalStorageLegacy() && !sharedPreferences.getBoolean("migration_to_scoped_storage_finished", false) && sharedPreferences.getInt("migration_to_scoped_storage_count", 0) < 5 && !f && e == null && !d) {
            if (Build.VERSION.SDK_INT >= 30) {
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (!TextUtils.isEmpty(bna.d0)) {
                    ArrayList f1 = bm.f1();
                    int size = f1.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        File file = (File) f1.get(i);
                        if (file.getAbsolutePath().startsWith(bna.d0)) {
                            externalStorageDirectory = file;
                            break;
                        }
                        i++;
                    }
                }
                c = new File(externalStorageDirectory, "Telegram").exists();
            }
            if (c) {
                ic0 ic0Var = new ic0((Context) bm3Var.getParentActivity(), false);
                ic0Var.i1 = bm3Var;
                ic0Var.setCanceledOnTouchOutside(false);
                Activity parentActivity = bm3Var.getParentActivity();
                LinearLayout l = lu2.l(parentActivity, 1);
                lbb lbbVar = new lbb(parentActivity, ic0Var.a);
                lbbVar.setStickerNum(7);
                lbbVar.getImageReceiver().M(1);
                l.addView(lbbVar, k1f.t(144, 144, 1, 0, 16, 0, 0));
                TextView textView = new TextView(parentActivity);
                textView.setGravity(8388611);
                int i2 = nwb.j5;
                bh4.w(textView, i2, null, 1, 20.0f);
                textView.setText(kh6.M0(2131748166, null));
                l.addView(textView, k1f.d(-1, -2.0f, 0, 21.0f, 30.0f, 21.0f, 0.0f));
                TextView textView2 = new TextView(parentActivity);
                textView2.setGravity(8388611);
                textView2.setTextSize(1, 15.0f);
                lxb.X(textView2, i2, null);
                textView2.setText(bm.V2(kh6.M0(2131748167, null)));
                l.addView(textView2, k1f.d(-1, -2.0f, 0, 21.0f, 15.0f, 21.0f, 16.0f));
                TextView textView3 = new TextView(parentActivity);
                textView3.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                textView3.setGravity(17);
                textView3.setTextSize(1, 14.0f);
                textView3.setTypeface(bm.o());
                textView3.setText(kh6.M0(2131748168, null));
                lxb.X(textView3, nwb.Hi, null);
                textView3.setBackground(ewb.f(nwb.Di, 6.0f));
                l.addView(textView3, k1f.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
                textView3.setOnClickListener(new kh3(ic0Var, (byte) 11));
                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.addView(l);
                ic0Var.N = scrollView;
                e = ic0Var;
                ic0Var.show();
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
                    convert.forEach(new b13(this, file2, (byte) 1));
                    convert.close();
                } catch (Exception e2) {
                    mf4.g(e2, true);
                }
                try {
                    file.delete();
                } catch (Exception e3) {
                    mf4.g(e3, true);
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
        cx7.c();
        lu2.p();
        Notification build = al.b(this, cx7.k0).setContentTitle(kh6.M0(2131748165, null)).setAutoCancel(false).setSmallIcon(2131232478).build();
        d = true;
        new ch4(this).start();
        try {
            startForeground(301, build);
        } catch (Throwable th) {
            mf4.g(th, true);
        }
        return super.onStartCommand(intent, i, i2);
    }

    public final void onTimeout(int i, int i2) {
        mf4.b("FilesMigrationService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}
