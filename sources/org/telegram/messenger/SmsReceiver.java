package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class SmsReceiver extends BroadcastReceiver {
    public static volatile int a = -1;
    public static volatile String b;
    public static volatile String c;
    public static volatile boolean d;
    public static volatile String e;

    public static void a(Throwable th) {
        d = true;
        b = "error";
        String str = "OTHER";
        if (th instanceof np) {
            String a2 = bch.a(((np) th).getStatusCode());
            if (a2.matches("[A-Z_]{1,32}")) {
                str = a2;
            }
            c = str;
        } else if (th instanceof SecurityException) {
            c = "SECURITY_ERROR";
        } else {
            c = "OTHER";
        }
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        boolean z;
        if (intent != null) {
            try {
                String str = "";
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
                String string = sharedPreferences.getString("sms_hash", null);
                if ("com.google.android.gms.auth.api.phone.SMS_RETRIEVED".equals(intent.getAction())) {
                    synchronized (nm.k) {
                        z = nm.j;
                    }
                    if (z) {
                        Bundle extras = intent.getExtras();
                        Object obj = extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS");
                        if (obj instanceof Status) {
                            int i = ((Status) obj).a;
                            if (i == 0) {
                                b = "received";
                            } else if (i == 15) {
                                b = "timeout";
                                c = "TIMEOUT";
                            } else {
                                b = "error";
                                String a2 = bch.a(i);
                                if (!a2.matches("[A-Z_]{1,32}")) {
                                    a2 = "OTHER";
                                }
                                c = a2;
                            }
                        }
                        String str2 = (String) extras.get("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
                        a = extras.getInt("com.google.android.gms.auth.api.phone.EXTRA_SIM_SUBSCRIPTION_ID", -1);
                        str = str2;
                    } else {
                        return;
                    }
                }
                if (!TextUtils.isEmpty(str)) {
                    Matcher matcher = Pattern.compile("[0-9\\-]+").matcher(str);
                    if (matcher.find()) {
                        String replace = matcher.group(0).replace("-", "");
                        if (replace.length() >= 3) {
                            e = replace;
                            if (string != null) {
                                SharedPreferences.Editor edit = sharedPreferences.edit();
                                edit.putString("sms_hash_code", string + "|" + replace).commit();
                            }
                            nm.h3(new nw2(replace, (byte) 7));
                        }
                    }
                }
            } catch (Throwable th) {
                tg4.g(th, true);
            }
        }
    }
}
