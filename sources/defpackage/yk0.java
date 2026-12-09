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
public final class yk0 {
    public static volatile yk0[] f = new yk0[4];
    public static final Object[] g = new Object[4];
    public final int a;
    public long b;
    public wk0 c;
    public final Set d;
    public boolean e;

    static {
        for (int i = 0; i < 4; i++) {
            g[i] = new Object();
        }
    }

    public yk0(int i) {
        yk0 yk0Var;
        Exception exc;
        xk0 xk0Var;
        this.a = i;
        SharedPreferences sharedPreferences = xi7.s1(i).a4;
        this.b = sharedPreferences.getLong("bday_check", 0L);
        xk0 xk0Var2 = null;
        String string = sharedPreferences.getString("bday_contacts", null);
        if (string != null) {
            try {
                SerializedData serializedData = new SerializedData(Utilities.v(string));
                int readInt32 = serializedData.readInt32(true);
                if (readInt32 != 290452237) {
                    try {
                        int i2 = xk0.b;
                    } catch (Exception e) {
                        exc = e;
                        yk0Var = this;
                        mf4.g(exc, true);
                        yk0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                    }
                } else {
                    try {
                        xk0Var2 = new xk0();
                    } catch (Exception e2) {
                        yk0Var = this;
                        exc = e2;
                        mf4.g(exc, true);
                        yk0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                    }
                }
                xk0Var = (xk0) TLObject.TLdeserialize(xk0.class, xk0Var2, serializedData, readInt32, true);
            } catch (Exception e3) {
                e = e3;
                yk0Var = this;
            }
            if (xk0Var != null && !xk0Var.a.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < xk0Var.a.size(); i3++) {
                    arrayList.add(Long.valueOf(((TL_account.TL_contactBirthday) xk0Var.a.get(i3)).contact_id));
                }
                yk0Var = this;
                try {
                    ml7.a0(i).a.b(new av6(yk0Var, i, arrayList, xk0Var, (byte) 6));
                } catch (Exception e4) {
                    e = e4;
                    exc = e;
                    mf4.g(exc, true);
                    yk0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
                }
                yk0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
            }
        }
        yk0Var = this;
        yk0Var.d = sharedPreferences.getStringSet("bday_hidden", new HashSet());
    }

    public static yk0 a(int i) {
        yk0 yk0Var;
        yk0 yk0Var2 = f[i];
        if (yk0Var2 == null) {
            synchronized (g[i]) {
                yk0Var = f[i];
                if (yk0Var == null) {
                    yk0[] yk0VarArr = f;
                    yk0 yk0Var3 = new yk0(i);
                    yk0VarArr[i] = yk0Var3;
                    yk0Var = yk0Var3;
                }
            }
            return yk0Var;
        }
        return yk0Var2;
    }

    public static boolean d(TLRPC.UserFull userFull) {
        if (userFull == null || !e(userFull.birthday) || bkc.c(userFull)) {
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

    public final wk0 b() {
        wk0 wk0Var = this.c;
        if (wk0Var == null || this.d.contains(wk0Var.a)) {
            return null;
        }
        return this.c;
    }

    public final boolean c(long j) {
        wk0 wk0Var = this.c;
        if (wk0Var != null && wk0Var.a(j)) {
            return true;
        }
        TLRPC.UserFull Y1 = xi7.s1(this.a).Y1(j);
        if (Y1 != null && e(Y1.birthday) && !bkc.c(Y1)) {
            return true;
        }
        return false;
    }
}
