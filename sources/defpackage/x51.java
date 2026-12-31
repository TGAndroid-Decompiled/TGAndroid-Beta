package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class x51 {
    public static volatile x51[] e = new x51[4];
    public static final Object[] f = new Object[4];
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c = false;
    public boolean d = false;

    static {
        for (int i = 0; i < 4; i++) {
            f[i] = new Object();
        }
    }

    public x51(int i) {
        this.a = i;
    }

    public static x51 d(int i) {
        x51 x51Var;
        x51 x51Var2 = e[i];
        if (x51Var2 == null) {
            synchronized (f[i]) {
                x51Var = e[i];
                if (x51Var == null) {
                    x51[] x51VarArr = e;
                    x51 x51Var3 = new x51(i);
                    x51VarArr[i] = x51Var3;
                    x51Var = x51Var3;
                }
            }
            return x51Var;
        }
        return x51Var2;
    }

    public final void a(t51 t51Var, String str) {
        lnb c = c(str);
        if (c != null) {
            ArrayList arrayList = this.b;
            int indexOf = arrayList.indexOf(c);
            arrayList.remove(c);
            ws7.f(this.a).k(ws7.L1, new Object[0]);
            j41.b0(t51Var).U(rf6.M0(2131752658, null), true, new rg7(this, indexOf, c, (byte) 8), new zv0(this, str, c, (byte) 8)).j();
        }
    }

    public final void b(lnb lnbVar, yzb yzbVar, fw1 fw1Var) {
        ?? tLMethod = new TLMethod();
        tLMethod.slug = lnbVar.link;
        if (!yzbVar.entities.isEmpty()) {
            yzbVar.flags |= 1;
        }
        if (!TextUtils.isEmpty(yzbVar.title)) {
            yzbVar.flags |= 2;
        }
        tLMethod.link = yzbVar;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new wo0(this, lnbVar, fw1Var, (byte) 9));
    }

    public final lnb c(String str) {
        lnb lnbVar;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                lnbVar = (lnb) arrayList.get(i);
                if (!TextUtils.equals(lnbVar.link, str)) {
                    String str2 = lnbVar.link;
                    if (!TextUtils.equals(str2, "https://" + str)) {
                        String str3 = lnbVar.link;
                        if (!TextUtils.equals(str3, "https://t.me/m/" + str)) {
                            String str4 = lnbVar.link;
                            if (TextUtils.equals(str4, "tg://message?slug=" + str)) {
                                break;
                            }
                            i++;
                        } else {
                            break;
                        }
                    } else {
                        break;
                    }
                } else {
                    break;
                }
            } else {
                return null;
            }
        }
        return lnbVar;
    }

    public final void e(boolean z, boolean z2) {
        if (!this.c) {
            if (!this.d || (z2 && !z)) {
                this.c = true;
                int i = this.a;
                if (z) {
                    wi7 c0 = wi7.c0(i);
                    c0.a.b(new kd7(this, c0, z2, (byte) 6));
                    return;
                }
                ConnectionsManager.getInstance(i).sendRequest(new ewd((byte) 4), new v51(this, (byte) 0));
            }
        }
    }

    public final void f() {
        ArrayList arrayList = new ArrayList(this.b);
        wi7 c0 = wi7.c0(this.a);
        c0.a.b(new w51(c0, arrayList, (byte) 0));
    }
}
