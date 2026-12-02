package defpackage;

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class z65 {
    public static final long[] l = {4000, 10000, 30000, 60000, 120000};
    public static final z65[] m = new z65[4];
    public final int a;
    public TL_wallet.walletStakingInfo b;
    public long c;
    public TL_wallet.walletStakingInfo e;
    public int i;
    public int j;
    public boolean k;
    public int d = -1;
    public int f = -1;
    public final r65 g = new Runnable(this) {
        public final z65 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            z65 z65Var = this.b;
            switch (b) {
                case 0:
                    if (z65Var.f >= 0) {
                        z65Var.g(true);
                        int i = z65Var.f + 1;
                        z65Var.f = i;
                        if (i >= 5) {
                            z65Var.m();
                            return;
                        } else {
                            ol.e3(z65Var.g, z65.l[i]);
                            return;
                        }
                    }
                    return;
                default:
                    z65Var.i = 0;
                    z65Var.g(true);
                    c.D(z65Var.a).M();
                    return;
            }
        }
    };
    public final r65 h = new Runnable(this) {
        public final z65 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            z65 z65Var = this.b;
            switch (b) {
                case 0:
                    if (z65Var.f >= 0) {
                        z65Var.g(true);
                        int i = z65Var.f + 1;
                        z65Var.f = i;
                        if (i >= 5) {
                            z65Var.m();
                            return;
                        } else {
                            ol.e3(z65Var.g, z65.l[i]);
                            return;
                        }
                    }
                    return;
                default:
                    z65Var.i = 0;
                    z65Var.g(true);
                    c.D(z65Var.a).M();
                    return;
            }
        }
    };

    public z65(int i) {
        this.a = i;
        TL_wallet.walletStakingInfo walletstakinginfo = null;
        try {
            String string = i().getString("info", null);
            if (!TextUtils.isEmpty(string)) {
                SerializedData serializedData = new SerializedData(Utilities.v(string));
                TL_wallet.walletStakingInfo TLdeserialize = TL_wallet.walletStakingInfo.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                serializedData.cleanup();
                walletstakinginfo = TLdeserialize;
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        this.b = walletstakinginfo;
        this.j = i().getInt("no_pending_since", 0);
    }

    public static String a(int i) {
        int max = Math.max(0, i);
        int i2 = max / 3600;
        int i3 = (max / 60) % 60;
        int i4 = max % 60;
        if (i2 > 0) {
            return String.format(Locale.US, "%d:%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        }
        return String.format(Locale.US, "%d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
    }

    public static z65 c(int i) {
        z65 z65Var;
        z65[] z65VarArr = m;
        z65 z65Var2 = z65VarArr[i];
        if (z65Var2 == null) {
            synchronized (z65.class) {
                z65Var = z65VarArr[i];
                if (z65Var == null) {
                    z65Var = new z65(i);
                    z65VarArr[i] = z65Var;
                }
            }
            return z65Var;
        }
        return z65Var2;
    }

    public final TL_wallet.walletStakingInfo b() {
        if (e()) {
            return this.b;
        }
        return null;
    }

    public final boolean d(TL_wallet.walletTransaction wallettransaction) {
        TL_wallet.walletStakingInfo b;
        if (wallettransaction != null) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            if ((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerStaking) && (((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer).action instanceof TL_wallet.walletStakingActionWithdrawPending) && (b = b()) != null && b.pending_ton > 0 && wallettransaction.date >= this.j) {
                return true;
            }
        }
        return false;
    }

    public final boolean e() {
        if (zg7.s1(this.a).l4.z0.f && c.D(this.a).P()) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        if (!this.k && this.f < 0 && !c.D(this.a).J()) {
            return false;
        }
        return true;
    }

    public final void g(boolean z) {
        if (e() && this.d < 0) {
            if (z || this.b == null || SystemClock.elapsedRealtime() - this.c >= 60000) {
                this.d = ConnectionsManager.getInstance(this.a).sendRequestTyped(new TL_wallet.getStakingInfo(), new pc((byte) 0), new zw4(this, (byte) 6));
            }
        }
    }

    public final void h(TL_wallet.walletStakingInfo walletstakinginfo) {
        r65 r65Var = this.g;
        ol.r(r65Var);
        this.e = walletstakinginfo;
        this.f = 0;
        ol.e3(r65Var, l[0]);
        es7.f(this.a).k(es7.e4, new Object[0]);
    }

    public final SharedPreferences i() {
        return cq1.k(new StringBuilder("wallet_staking_"), this.a, a.b, 0);
    }

    public final void j(final TLMethod tLMethod, final boolean z, final x65 x65Var, final v65 v65Var, final w65 w65Var, final y0d y0dVar) {
        int i = this.a;
        if (z) {
            if (f()) {
                y0dVar.a("WALLET_STAKING_BUSY");
                return;
            } else {
                this.k = true;
                es7.f(i).k(es7.e4, new Object[0]);
            }
        }
        final u65 u65Var = new u65(this, y0dVar, (byte) 0);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new pc((byte) 0), new jic() {
            @Override
            public final void a(Object obj, Object obj2) {
                String str;
                TL_wallet.walletStakingPrepared walletstakingprepared = (TL_wallet.walletStakingPrepared) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                z65 z65Var = z65.this;
                x65 x65Var2 = x65Var;
                v65 v65Var2 = v65Var;
                w65 w65Var2 = w65Var;
                u65 u65Var2 = u65Var;
                if (tL_error == null) {
                    if (walletstakingprepared == null) {
                        str = "NULL_RESPONSE";
                    } else {
                        String mo8a = x65Var2.mo8a(walletstakingprepared);
                        if (mo8a != null) {
                            ve4.d("wallet staking: prepared value " + walletstakingprepared.value + " refused");
                            u65Var2.a(mo8a);
                            return;
                        }
                        c D = c.D(z65Var.a);
                        if (D.I()) {
                            u65Var2.a("WALLET_STAKING_TRANSFER_PENDING");
                            return;
                        } else if (walletstakingprepared.value + 5000000 > D.A()) {
                            u65Var2.a("WALLET_STAKING_BALANCE_LOW");
                            return;
                        } else {
                            k65 k65Var = new k65(walletstakingprepared.destination, walletstakingprepared.value, walletstakingprepared.body, null, 3);
                            TL_wallet.WalletStakingAction run = v65Var2.run();
                            long a = w65Var2.a(walletstakingprepared);
                            k65Var.k = run;
                            k65Var.l = a;
                            TL_wallet.walletStakingInfo walletstakinginfo = z65Var.b;
                            D.s0(k65Var, u65Var2, new st(z65Var, walletstakinginfo, D, (byte) 20), new ji4(z65Var, walletstakinginfo, (byte) 17));
                            return;
                        }
                    }
                } else {
                    str = tL_error.text;
                }
                if (z && "WALLET_STAKING_POOL_UNREACHABLE".equals(str)) {
                    ol.e3(new cd7(z65Var, tLMethod, x65Var2, v65Var2, w65Var2, y0dVar, (byte) 11), 1500L);
                } else {
                    u65Var2.a(str);
                }
            }
        });
    }

    public final int k() {
        int i;
        TL_wallet.walletStakingInfo b = b();
        if (b == null || (i = b.round_closes_at) <= 0) {
            return 0;
        }
        return Math.max(0, i - ConnectionsManager.getInstance(this.a).getCurrentTime());
    }

    public final void l(TL_wallet.walletStakingInfo walletstakinginfo) {
        long j;
        TL_wallet.walletStakingInfo walletstakinginfo2;
        int i;
        TL_wallet.walletStakingInfo walletstakinginfo3 = this.b;
        if (walletstakinginfo3 != null) {
            j = walletstakinginfo3.pending_ton;
        } else {
            j = 0;
        }
        this.b = walletstakinginfo;
        this.c = SystemClock.elapsedRealtime();
        int i2 = this.a;
        if (walletstakinginfo == null) {
            i().edit().remove("info").apply();
        } else {
            SerializedData serializedData = new SerializedData(walletstakinginfo.getObjectSize());
            walletstakinginfo.serializeToStream(serializedData);
            i().edit().putString("info", Utilities.f(serializedData.toByteArray())).apply();
            serializedData.cleanup();
            if (walletstakinginfo.pending_ton <= 0 && this.f < 0) {
                this.j = Math.max(this.j, ConnectionsManager.getInstance(i2).getCurrentTime() - 150);
                i().edit().putInt("no_pending_since", this.j).apply();
            }
        }
        if (walletstakinginfo != null && j > 0 && walletstakinginfo.pending_ton < j) {
            c.D(i2).M();
        }
        TL_wallet.walletStakingInfo walletstakinginfo4 = this.b;
        r65 r65Var = this.h;
        if (walletstakinginfo4 != null && walletstakinginfo4.pending_ton > 0 && (i = walletstakinginfo4.round_closes_at) > 0) {
            if (this.i != i) {
                this.i = i;
                ol.r(r65Var);
                ol.e3(r65Var, (k() * 1000) + 30000);
            }
        } else {
            ol.r(r65Var);
            this.i = 0;
        }
        if (this.f >= 0 && ((walletstakinginfo2 = this.e) == null || walletstakinginfo == null ? walletstakinginfo2 != walletstakinginfo : !(Math.abs(walletstakinginfo2.staked - walletstakinginfo.staked) < 10000000 && walletstakinginfo2.pending_ton == walletstakinginfo.pending_ton && Math.abs(walletstakinginfo2.available - walletstakinginfo.available) < 10000000))) {
            m();
        }
        es7.f(i2).k(es7.e4, new Object[0]);
    }

    public final void m() {
        ol.r(this.g);
        this.f = -1;
        this.e = null;
        es7.f(this.a).k(es7.e4, new Object[0]);
    }
}
