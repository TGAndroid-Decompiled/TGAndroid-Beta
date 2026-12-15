package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class zk0 {
    public static volatile zk0[] f = new zk0[4];
    public static final Object[] g = new Object[4];
    public final int a;
    public long b;
    public xk0 c;
    public final Set d;
    public boolean e;

    static {
        for (int i = 0; i < 4; i++) {
            g[i] = new Object();
        }
    }

    public zk0(int i) {
        zk0 zk0Var;
        Exception exc;
        yk0 yk0Var;
        this.a = i;
        SharedPreferences sharedPreferences = lj7.s1(i).a4;
        this.b = sharedPreferences.getLong("bday_check", 0L);
        yk0 yk0Var2 = null;
        String string = sharedPreferences.getString("bday_contacts", null);
        if (string != null) {
            try {
                SerializedData serializedData = new SerializedData(Utilities.v(string));
                int readInt32 = serializedData.readInt32(true);
                if (readInt32 != 290452237) {
                    try {
                        int i2 = yk0.b;
                    } catch (Exception e) {
                        exc = e;
                        zk0Var = this;
                        bg4.g(exc, true);
                        zk0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                    }
                } else {
                    try {
                        yk0Var2 = new yk0();
                    } catch (Exception e2) {
                        zk0Var = this;
                        exc = e2;
                        bg4.g(exc, true);
                        zk0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                    }
                }
                yk0Var = (yk0) TLObject.TLdeserialize(yk0.class, yk0Var2, serializedData, readInt32, true);
            } catch (Exception e3) {
                e = e3;
                zk0Var = this;
            }
            if (yk0Var != null && !yk0Var.a.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < yk0Var.a.size(); i3++) {
                    arrayList.add(Long.valueOf(((TL_account.TL_contactBirthday) yk0Var.a.get(i3)).contact_id));
                }
                zk0Var = this;
                try {
                    zl7.a0(i).a.b(new mv6(zk0Var, i, arrayList, yk0Var, (byte) 6));
                } catch (Exception e4) {
                    e = e4;
                    exc = e;
                    bg4.g(exc, true);
                    zk0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                }
                zk0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
            }
        }
        zk0Var = this;
        zk0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
    }

    public static zk0 a(int i) {
        zk0 zk0Var;
        zk0 zk0Var2 = f[i];
        if (zk0Var2 == null) {
            synchronized (g[i]) {
                zk0Var = f[i];
                if (zk0Var == null) {
                    zk0[] zk0VarArr = f;
                    zk0 zk0Var3 = new zk0(i);
                    zk0VarArr[i] = zk0Var3;
                    zk0Var = zk0Var3;
                }
            }
            return zk0Var;
        }
        return zk0Var2;
    }

    public static boolean d(TLRPC.UserFull userFull) {
        if (userFull == null || !e(userFull.birthday) || rlc.c(userFull)) {
            return false;
        }
        return true;
    }

    public static boolean e(TL_account.TL_birthday tL_birthday) {
        if (tL_birthday == null) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(5);
        int i2 = calendar.get(2) + 1;
        if (tL_birthday.day != i || tL_birthday.month != i2) {
            return false;
        }
        return true;
    }

    public final xk0 b() {
        xk0 xk0Var = this.c;
        if (xk0Var == null || this.d.contains(xk0Var.a)) {
            return null;
        }
        return this.c;
    }

    public final boolean c(long j) {
        xk0 xk0Var = this.c;
        if (xk0Var != null && xk0Var.a(j)) {
            return true;
        }
        TLRPC.UserFull Y1 = lj7.s1(this.a).Y1(j);
        if (Y1 != null && e(Y1.birthday) && !rlc.c(Y1)) {
            return true;
        }
        return false;
    }
}
