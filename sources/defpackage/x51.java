package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_editBusinessChatLink;
import org.telegram.tlgen.TLMethod_account_getBusinessChatLinks;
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
        TL_account.TL_businessChatLink c = c(str);
        if (c != null) {
            ArrayList arrayList = this.b;
            int indexOf = arrayList.indexOf(c);
            arrayList.remove(c);
            xw7.f(this.a).k(xw7.L1, new Object[0]);
            j41.b0(t51Var).U(wi6.M0(2131752690, null), true, new um7(this, indexOf, c, (byte) 8), new tw0(this, str, c, (byte) 7)).j();
        }
    }

    public final void b(TL_account.TL_businessChatLink tL_businessChatLink, TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink, gx1 gx1Var) {
        TLMethod_account_editBusinessChatLink tLMethod_account_editBusinessChatLink = new TLMethod_account_editBusinessChatLink();
        tLMethod_account_editBusinessChatLink.slug = tL_businessChatLink.link;
        if (!tL_inputBusinessChatLink.entities.isEmpty()) {
            tL_inputBusinessChatLink.flags |= 1;
        }
        if (!TextUtils.isEmpty(tL_inputBusinessChatLink.title)) {
            tL_inputBusinessChatLink.flags |= 2;
        }
        tLMethod_account_editBusinessChatLink.link = tL_inputBusinessChatLink;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_account_editBusinessChatLink, new mo0(this, tL_businessChatLink, gx1Var, (byte) 9));
    }

    public final TL_account.TL_businessChatLink c(String str) {
        TL_account.TL_businessChatLink tL_businessChatLink;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                tL_businessChatLink = (TL_account.TL_businessChatLink) arrayList.get(i);
                if (!TextUtils.equals(tL_businessChatLink.link, str)) {
                    String str2 = tL_businessChatLink.link;
                    if (!TextUtils.equals(str2, "https://" + str)) {
                        String str3 = tL_businessChatLink.link;
                        if (!TextUtils.equals(str3, "https://t.me/m/" + str)) {
                            String str4 = tL_businessChatLink.link;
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
        return tL_businessChatLink;
    }

    public final void e(boolean z, boolean z2) {
        if (!this.c) {
            if (!this.d || (z2 && !z)) {
                this.c = true;
                int i = this.a;
                if (z) {
                    en7 a0 = en7.a0(i);
                    a0.a.b(new vh7(this, a0, z2, (byte) 6));
                    return;
                }
                ConnectionsManager.getInstance(i).sendRequest(new TLMethod_account_getBusinessChatLinks(), new v51(this, (byte) 0));
            }
        }
    }

    public final void f() {
        ArrayList arrayList = new ArrayList(this.b);
        en7 a0 = en7.a0(this.a);
        a0.a.b(new w51(a0, arrayList, (byte) 0));
    }
}
