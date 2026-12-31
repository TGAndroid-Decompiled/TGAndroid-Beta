package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
public class NotificationsDisabledReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if ("android.app.action.NOTIFICATION_CHANNEL_BLOCK_STATE_CHANGED".equals(intent.getAction())) {
            String stringExtra = intent.getStringExtra("android.app.extra.NOTIFICATION_CHANNEL_ID");
            int i = 0;
            boolean booleanExtra = intent.getBooleanExtra("android.app.extra.BLOCKED_STATE", false);
            if (!TextUtils.isEmpty(stringExtra) && !stringExtra.contains("_ia_")) {
                String[] split = stringExtra.split("_");
                if (split.length >= 3) {
                    a.v();
                    int intValue = Utilities.A(split[0]).intValue();
                    if (intValue >= 0 && intValue < 4) {
                        if (n21.a) {
                            qe4.b("received disabled notification channel event for " + stringExtra + " state = " + booleanExtra);
                        }
                        if (SystemClock.elapsedRealtime() - vu7.o(l5.a(intValue).a).S <= 1000) {
                            if (n21.a) {
                                qe4.b("received disable notification event right after creating notification channel, ignoring");
                                return;
                            }
                            return;
                        }
                        SharedPreferences d = l5.a(intValue).d();
                        int i2 = Integer.MAX_VALUE;
                        if (split[1].startsWith("channel")) {
                            if (stringExtra.equals(d.getString("channels", null))) {
                                if (n21.a) {
                                    qe4.b("apply channel{channel} " + stringExtra + " state");
                                }
                                SharedPreferences.Editor edit = d.edit();
                                String l = vu7.l(2);
                                if (booleanExtra) {
                                    i = Integer.MAX_VALUE;
                                }
                                edit.putInt(l, i).commit();
                                vu7.o(l5.a(intValue).a).f0(2);
                            } else {
                                return;
                            }
                        } else if (split[1].startsWith("groups")) {
                            if (stringExtra.equals(d.getString("groups", null))) {
                                if (n21.a) {
                                    qe4.b("apply channel{groups} " + stringExtra + " state");
                                }
                                SharedPreferences.Editor edit2 = d.edit();
                                String l2 = vu7.l(0);
                                if (!booleanExtra) {
                                    i2 = 0;
                                }
                                edit2.putInt(l2, i2).commit();
                                vu7.o(l5.a(intValue).a).f0(0);
                            } else {
                                return;
                            }
                        } else if (split[1].startsWith("private")) {
                            if (stringExtra.equals(d.getString("private", null))) {
                                if (n21.a) {
                                    qe4.b("apply channel{private} " + stringExtra + " state");
                                }
                                SharedPreferences.Editor edit3 = d.edit();
                                String l3 = vu7.l(1);
                                if (booleanExtra) {
                                    i = Integer.MAX_VALUE;
                                }
                                edit3.putInt(l3, i).commit();
                                vu7.o(l5.a(intValue).a).f0(1);
                            } else {
                                return;
                            }
                        } else if (split[1].startsWith("stories")) {
                            if (stringExtra.equals(d.getString("stories", null))) {
                                if (n21.a) {
                                    qe4.b("apply channel{stories} " + stringExtra + " state");
                                }
                                d.edit().putBoolean(vu7.l(3), !booleanExtra).commit();
                                vu7.o(l5.a(intValue).a).f0(1);
                            } else {
                                return;
                            }
                        } else {
                            long longValue = Utilities.B(split[1]).longValue();
                            if (longValue != 0) {
                                String r = vu7.r(longValue, 0L, false);
                                if (stringExtra.equals(d.getString("org.telegram.key" + longValue, null))) {
                                    if (n21.a) {
                                        qe4.b("apply channel{else} " + stringExtra + " state");
                                    }
                                    SharedPreferences.Editor edit4 = d.edit();
                                    String i3 = c50.i("notify2_", r);
                                    if (booleanExtra) {
                                        i = 2;
                                    }
                                    edit4.putInt(i3, i);
                                    if (!booleanExtra) {
                                        edit4.remove("notifyuntil_" + r);
                                    }
                                    edit4.commit();
                                    vu7.o(l5.a(intValue).a).g0(longValue, 0L, true);
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        ConnectionsManager.getInstance(l5.a(intValue).a).resumeNetworkMaybe();
                    }
                }
            }
        }
    }
}
