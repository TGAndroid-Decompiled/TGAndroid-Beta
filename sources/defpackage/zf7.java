package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableStringBuilder;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class zf7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public zf7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        wi7 wi7Var = (wi7) this.b;
        HashMap hashMap = (HashMap) this.c;
        for (vi7 vi7Var : hashMap.keySet()) {
            Integer num = (Integer) hashMap.get(vi7Var);
            num.getClass();
            try {
                SQLiteDatabase sQLiteDatabase = wi7Var.b;
                Locale locale = Locale.US;
                long j = vi7Var.a;
                long j2 = vi7Var.b;
                sQLiteDatabase.executeFast("UPDATE topics SET read_outbox = max((SELECT read_outbox FROM topics WHERE did = " + j + " AND topic_id = " + j2 + "), " + num + ") WHERE did = " + j + " AND topic_id = " + j2).stepThis().dispose();
            } catch (SQLiteException e) {
                wi7Var.p(e, true);
            }
        }
    }

    private final void b() {
        Context context = (Context) this.c;
        hw2 hw2Var = (hw2) ((il) this.b).b;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i = 0;
        if (connectivityManager != null) {
            try {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                    int type = activeNetworkInfo.getType();
                    if (type != 0) {
                        if (type != 1) {
                            if (type != 4 && type != 5) {
                                if (type != 6) {
                                    i = type != 9 ? 8 : 7;
                                }
                                i = 5;
                            }
                        }
                        i = 2;
                    }
                    switch (activeNetworkInfo.getSubtype()) {
                        case 1:
                        case 2:
                            i = 3;
                            break;
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 14:
                        case 15:
                        case 17:
                            i = 4;
                            break;
                        case 13:
                            i = 5;
                            break;
                        case 16:
                        case 19:
                        default:
                            i = 6;
                            break;
                        case 18:
                            i = 2;
                            break;
                        case 20:
                            if (Build.VERSION.SDK_INT >= 29) {
                                i = 9;
                                break;
                            }
                            break;
                    }
                } else {
                    i = 1;
                }
            } catch (SecurityException unused) {
            }
        }
        if (Build.VERSION.SDK_INT >= 31 && i == 5) {
            rz.i(context, hw2Var);
        } else {
            hw2Var.i(i);
        }
    }

    private final void c() {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("sms:+" + ((String) this.c)));
        intent.putExtra("sms_body", rf6.a0(null, null, 2131748758, "https://telegram.org/dl"));
        ((kp7) this.b).getContext().startActivity(intent);
    }

    private final void d() {
        rq7 rq7Var = (rq7) this.b;
        wj5 wj5Var = (wj5) this.c;
        rq7Var.getClass();
        pm.F2(wj5Var);
        if (rq7Var.F0 == wj5Var) {
            rq7Var.F0 = null;
        }
    }

    private final void e() {
        int[] iArr = (int[]) this.c;
        rq7 rq7Var = (rq7) ((WeakReference) this.b).get();
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i == 0 && rq7Var != null) {
            nq7 nq7Var = rq7Var.b[0];
            if (!rq7Var.h) {
                boolean z = nq7Var.E;
                ArrayList arrayList = nq7Var.a;
                if (z) {
                    boolean z2 = nq7Var.t;
                    if (z2 && nq7Var.y) {
                        nq7Var.A = true;
                        nq7Var.x = true;
                    } else if (!nq7Var.u) {
                        nq7Var.B = z2;
                    } else {
                        rq7Var.B1();
                        int size = arrayList.size() - 1;
                        while (size >= 0 && (!(arrayList.get(size) instanceof z77) || !nq7Var.g.contains(rq7.M1(((z77) arrayList.get(size)).k)))) {
                            size--;
                        }
                        HashSet hashSet = new HashSet();
                        for (int size2 = arrayList.size() - 1; size2 > size; size2--) {
                            if (arrayList.get(size2) instanceof z77) {
                                hashSet.add(rq7.N1(nq7Var, size2));
                            } else {
                                arrayList.remove(size2);
                            }
                        }
                        joa n0 = rq7Var.n0(0);
                        if (n0 != null) {
                            ArrayList arrayList2 = (ArrayList) n0.i;
                            int i2 = 0;
                            int i3 = 0;
                            while (i2 < arrayList2.size()) {
                                sq7 sq7Var = (sq7) arrayList2.get(i2);
                                if (hashSet.contains(sq7Var.i)) {
                                    int i4 = i2 - 1;
                                    arrayList2.remove(i2);
                                    sq7Var.i = null;
                                    if (!sq7Var.k && !sq7Var.j) {
                                        n0.c.add(i3, sq7Var);
                                        i2 = i4;
                                        i3++;
                                    } else {
                                        i2 = i4;
                                    }
                                }
                                i2++;
                            }
                        }
                        nq7Var.v = false;
                        nq7Var.w = false;
                        nq7Var.A = false;
                        rq7Var.y0(0);
                        rq7Var.h2(true);
                        rq7Var.Q1(0);
                        if (nq7Var.t) {
                            nq7Var.B = true;
                            rq7Var.g2(nq7Var);
                            return;
                        }
                        rq7Var.y1(0, false);
                    }
                }
            }
        }
    }

    private final void f() {
        ((rq7) this.b).g1((mq7) this.c);
    }

    private final void g() {
        j41.b0((e) this.b).Q(2131624127, 36, (SpannableStringBuilder) this.c).j();
    }

    private final void h() {
        ((sca) this.b).C(ProfileActivity.m3(((s8d[]) this.c)[0].id));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zf7.run():void");
    }
}
