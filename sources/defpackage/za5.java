package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class za5 {
    public static final long[] w = {4000, 10000, 30000, 60000, 120000};
    public static final long[] x = {3000, 8000, 15000, 35000, 60000};
    public static final za5[] y = new za5[4];
    public final int a;
    public TL_wallet.walletStakingInfo b;
    public long c;
    public long d;
    public TL_wallet.walletStakingInfo f;
    public int j;
    public int k;
    public boolean l;
    public long n;
    public long o;
    public int s;
    public jf7 u;
    public int e = -1;
    public int g = -1;
    public final ta5 h = new Runnable(this) {
        public final za5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            za5 za5Var = this.b;
            switch (b) {
                case 0:
                    if (za5Var.g >= 0) {
                        za5Var.k(true);
                        int i = za5Var.g + 1;
                        za5Var.g = i;
                        if (i >= 5) {
                            za5Var.q(0L);
                            return;
                        } else {
                            nm.i3(za5Var.h, za5.w[i]);
                            return;
                        }
                    }
                    return;
                case 1:
                    za5Var.j = 0;
                    za5Var.k(true);
                    c.F(za5Var.a).O();
                    return;
                default:
                    int i2 = za5Var.p;
                    if (i2 >= 0) {
                        za5Var.p = i2 + 1;
                        if (!za5Var.i() && za5Var.p < 5) {
                            c.F(za5Var.a).O();
                            nm.i3(za5Var.q, za5.x[za5Var.p]);
                            return;
                        }
                        za5Var.r();
                        return;
                    }
                    return;
            }
        }
    };
    public final ta5 i = new Runnable(this) {
        public final za5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            za5 za5Var = this.b;
            switch (b) {
                case 0:
                    if (za5Var.g >= 0) {
                        za5Var.k(true);
                        int i = za5Var.g + 1;
                        za5Var.g = i;
                        if (i >= 5) {
                            za5Var.q(0L);
                            return;
                        } else {
                            nm.i3(za5Var.h, za5.w[i]);
                            return;
                        }
                    }
                    return;
                case 1:
                    za5Var.j = 0;
                    za5Var.k(true);
                    c.F(za5Var.a).O();
                    return;
                default:
                    int i2 = za5Var.p;
                    if (i2 >= 0) {
                        za5Var.p = i2 + 1;
                        if (!za5Var.i() && za5Var.p < 5) {
                            c.F(za5Var.a).O();
                            nm.i3(za5Var.q, za5.x[za5Var.p]);
                            return;
                        }
                        za5Var.r();
                        return;
                    }
                    return;
            }
        }
    };
    public long m = -1;
    public int p = -1;
    public final ta5 q = new Runnable(this) {
        public final za5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            za5 za5Var = this.b;
            switch (b) {
                case 0:
                    if (za5Var.g >= 0) {
                        za5Var.k(true);
                        int i = za5Var.g + 1;
                        za5Var.g = i;
                        if (i >= 5) {
                            za5Var.q(0L);
                            return;
                        } else {
                            nm.i3(za5Var.h, za5.w[i]);
                            return;
                        }
                    }
                    return;
                case 1:
                    za5Var.j = 0;
                    za5Var.k(true);
                    c.F(za5Var.a).O();
                    return;
                default:
                    int i2 = za5Var.p;
                    if (i2 >= 0) {
                        za5Var.p = i2 + 1;
                        if (!za5Var.i() && za5Var.p < 5) {
                            c.F(za5Var.a).O();
                            nm.i3(za5Var.q, za5.x[za5Var.p]);
                            return;
                        }
                        za5Var.r();
                        return;
                    }
                    return;
            }
        }
    };
    public final jx2 r = new jx2(this, (byte) 2);
    public int t = -1;
    public final ArrayList v = new ArrayList();

    public za5(int i) {
        this.a = i;
        TL_wallet.walletStakingInfo walletstakinginfo = null;
        try {
            long e = b6f.h(i).e();
            if (m(i).getLong("user_id", 0L) != e) {
                m(i).edit().clear().putLong("user_id", e).apply();
            } else {
                String string = m(i).getString("info", null);
                if (!TextUtils.isEmpty(string)) {
                    SerializedData serializedData = new SerializedData(Utilities.w(string));
                    TL_wallet.walletStakingInfo TLdeserialize = TL_wallet.walletStakingInfo.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                    serializedData.cleanup();
                    walletstakinginfo = TLdeserialize;
                }
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
        this.b = walletstakinginfo;
        this.k = m(this.a).getInt("no_pending_since", 0);
    }

    public static String c(int i) {
        int max = Math.max(0, i);
        int i2 = max / 3600;
        int i3 = (max / 60) % 60;
        int i4 = max % 60;
        if (i2 > 0) {
            return String.format(Locale.US, "%d:%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        }
        return String.format(Locale.US, "%d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
    }

    public static za5 e(int i) {
        za5 za5Var;
        za5[] za5VarArr = y;
        za5 za5Var2 = za5VarArr[i];
        if (za5Var2 == null) {
            synchronized (za5.class) {
                za5Var = za5VarArr[i];
                if (za5Var == null) {
                    za5Var = new za5(i);
                    za5VarArr[i] = za5Var;
                }
            }
            return za5Var;
        }
        return za5Var2;
    }

    public static SharedPreferences m(int i) {
        Context context = a.b;
        return context.getSharedPreferences("wallet_staking_" + i, 0);
    }

    public final boolean a() {
        if (this.t < 0 && this.u == null) {
            return false;
        }
        b();
        this.l = false;
        yv7.f(this.a).k(yv7.k4, new Object[0]);
        return true;
    }

    public final void b() {
        this.s++;
        if (this.t >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.t, true);
            this.t = -1;
        }
        jf7 jf7Var = this.u;
        if (jf7Var != null) {
            nm.r(jf7Var);
            this.u = null;
        }
    }

    public final TL_wallet.walletStakingInfo d() {
        if (h()) {
            return this.b;
        }
        return null;
    }

    public final long f() {
        long j = 0;
        if ((this.g >= 0 || this.p >= 0) && this.m >= 0 && h()) {
            return this.m;
        }
        long C = c.F(this.a).C();
        TL_wallet.walletStakingInfo d = d();
        if (d != null) {
            j = Math.max(0L, d.staked);
        }
        return j + C;
    }

    public final boolean g(TL_wallet.walletTransaction wallettransaction) {
        TL_wallet.walletStakingInfo d;
        if (wallettransaction != null) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            if ((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerStaking) && ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer).action == z1d.walletStakingActionWithdrawPending && (d = d()) != null && d.pending_ton > 0 && wallettransaction.date >= this.k) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        if (gj7.w1(this.a).r4.G0.f && c.F(this.a).R()) {
            return true;
        }
        return false;
    }

    public final boolean i() {
        if (Math.abs((c.F(this.a).C() - this.n) - this.o) <= 100000000) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        if (!this.l && this.g < 0 && !c.F(this.a).L()) {
            return false;
        }
        return true;
    }

    public final void k(boolean z) {
        if (h() && this.e < 0) {
            if (z || this.b == null || SystemClock.elapsedRealtime() - this.c >= 60000) {
                if (z || this.d <= 0 || SystemClock.elapsedRealtime() - this.d >= 15000) {
                    this.e = ConnectionsManager.getInstance(this.a).sendRequestTyped(new TLMethod(), new lc((byte) 0), new iz4(this, (byte) 6));
                }
            }
        }
    }

    public final void l(TL_wallet.walletStakingInfo walletstakinginfo) {
        ta5 ta5Var = this.h;
        nm.r(ta5Var);
        if (this.g < 0) {
            long f = f();
            this.m = f;
            TL_wallet.walletStakingInfo d = d();
            long j = 0;
            if (d != null) {
                j = Math.max(0L, d.staked);
            }
            this.n = f - j;
            r();
        }
        this.f = walletstakinginfo;
        this.g = 0;
        nm.i3(ta5Var, w[0]);
        yv7.f(this.a).k(yv7.k4, new Object[0]);
    }

    public final void n(TLMethod tLMethod, boolean z, xa5 xa5Var, ua5 ua5Var, ua5 ua5Var2, bsf bsfVar) {
        int i = this.a;
        if (z) {
            if (j()) {
                bsfVar.a("WALLET_STAKING_BUSY");
                return;
            } else {
                this.l = true;
                yv7.f(i).k(yv7.k4, new Object[0]);
            }
        }
        aa5 aa5Var = new aa5(this, bsfVar, (byte) 3);
        int i2 = 1 + this.s;
        this.s = i2;
        this.t = ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new lc((byte) 0), new dj(this, i2, z, tLMethod, xa5Var, ua5Var, ua5Var2, bsfVar, aa5Var));
    }

    public final int o() {
        int i;
        TL_wallet.walletStakingInfo d = d();
        if (d == null || (i = d.round_closes_at) <= 0) {
            return 0;
        }
        return Math.max(0, i - ConnectionsManager.getInstance(this.a).getCurrentTime());
    }

    public final void p(TL_wallet.walletStakingInfo walletstakinginfo) {
        long j;
        TL_wallet.walletStakingInfo walletstakinginfo2;
        TL_wallet.walletStakingInfo walletstakinginfo3;
        int i;
        TL_wallet.walletStakingInfo walletstakinginfo4 = this.b;
        long j2 = 0;
        if (walletstakinginfo4 != null) {
            j = walletstakinginfo4.pending_ton;
        } else {
            j = 0;
        }
        this.b = walletstakinginfo;
        this.c = SystemClock.elapsedRealtime();
        int i2 = this.a;
        if (walletstakinginfo == null) {
            m(i2).edit().remove("info").apply();
        } else {
            SerializedData serializedData = new SerializedData(walletstakinginfo.getObjectSize());
            walletstakinginfo.serializeToStream(serializedData);
            m(i2).edit().putString("info", Utilities.f(serializedData.toByteArray())).putLong("user_id", b6f.h(i2).e()).apply();
            serializedData.cleanup();
            if (walletstakinginfo.pending_ton <= 0 && this.g < 0) {
                this.k = Math.max(this.k, ConnectionsManager.getInstance(i2).getCurrentTime() - 150);
                m(i2).edit().putInt("no_pending_since", this.k).apply();
            }
        }
        if (walletstakinginfo != null && j > 0 && walletstakinginfo.pending_ton < j) {
            c.F(i2).O();
        }
        TL_wallet.walletStakingInfo walletstakinginfo5 = this.b;
        ta5 ta5Var = this.i;
        if (walletstakinginfo5 != null && walletstakinginfo5.pending_ton > 0 && (i = walletstakinginfo5.round_closes_at) > 0) {
            if (this.j != i) {
                this.j = i;
                nm.r(ta5Var);
                nm.i3(ta5Var, (o() * 1000) + 30000);
            }
        } else {
            nm.r(ta5Var);
            this.j = 0;
        }
        if (this.g >= 0 && ((walletstakinginfo2 = this.f) == null || walletstakinginfo == null ? walletstakinginfo2 != walletstakinginfo : !(Math.abs(walletstakinginfo2.staked - walletstakinginfo.staked) < 10000000 && walletstakinginfo2.pending_ton == walletstakinginfo.pending_ton && Math.abs(walletstakinginfo2.available - walletstakinginfo.available) < 10000000))) {
            if (walletstakinginfo != null && (walletstakinginfo3 = this.f) != null) {
                j2 = (walletstakinginfo3.staked - walletstakinginfo.staked) + (walletstakinginfo3.pending_ton - walletstakinginfo.pending_ton);
            }
            q(j2);
        }
        yv7.f(i2).k(yv7.k4, new Object[0]);
    }

    public final void q(long j) {
        nm.r(this.h);
        this.g = -1;
        this.f = null;
        this.o = j;
        int i = (this.m > 0L ? 1 : (this.m == 0L ? 0 : -1));
        int i2 = this.a;
        if (i >= 0 && Math.abs(j) > 100000000 && !i()) {
            this.p = 0;
            yv7.f(i2).a(this.r, yv7.i4);
            c.F(i2).O();
            nm.i3(this.q, x[0]);
        } else {
            this.m = -1L;
        }
        yv7.f(i2).k(yv7.k4, new Object[0]);
    }

    public final void r() {
        if (this.p >= 0) {
            nm.r(this.q);
            this.p = -1;
            int i = this.a;
            yv7.f(i).n(this.r, yv7.i4);
            if (this.g < 0) {
                this.m = -1L;
                yv7.f(i).k(yv7.k4, new Object[0]);
            }
        }
    }
}
