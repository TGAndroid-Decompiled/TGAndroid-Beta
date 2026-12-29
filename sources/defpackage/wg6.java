package defpackage;

import android.content.Context;
import android.media.AudioManager;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public abstract class wg6 implements ax7 {
    public static wg6 Q;
    public int H;
    public volatile boolean I;
    public volatile boolean J;
    public boolean L;
    public Runnable M;
    public Runnable N;
    public ArrayList O;
    public ArrayList P;
    public final TL_stories.StoryItem a;
    public final long b;
    public final int c;
    public final Context d;
    public final int e;
    public final y6c f;
    public final boolean h;
    public boolean n;
    public r3c s;
    public boolean x;
    public u3c y;
    public boolean r = false;
    public boolean w = false;
    public float K = 1.0f;

    public wg6(Context context, int i, TL_stories.StoryItem storyItem, long j, int i2, boolean z, y6c y6cVar, boolean z2) {
        this.d = context;
        this.e = i;
        this.f = y6cVar;
        this.a = storyItem;
        this.b = j;
        this.c = i2;
        this.h = z;
        this.n = z2;
        ug4.b("[LivePlayer] setup to call " + y6cVar.id);
        ex7.f(i).a(this, ex7.y2);
    }

    public static wg6 g(Context context, int i, TL_stories.StoryItem storyItem, long j, int i2, boolean z, y6c y6cVar, boolean z2, boolean z3) {
        wg6 g0aVar;
        if (z && !z2) {
            g0aVar = new wg6(context, i, storyItem, j, i2, true, y6cVar, false);
            m0a.c0.add(g0aVar);
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            audioManager.setMode(0);
            audioManager.setBluetoothScoOn(false);
        } else {
            g0aVar = new g0a(context, i, storyItem, j, i2, z, y6cVar, z2, z3);
        }
        g0aVar.n();
        return g0aVar;
    }

    public final void A() {
        this.M = null;
        if (this.w) {
            return;
        }
        z(a.o());
        iae iaeVar = new iae();
        iaeVar.call = this.f;
        int i = this.H;
        iaeVar.sources.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(this.e).sendRequest(iaeVar, new vg6(this, i, (byte) 0));
    }

    public final void B() {
        this.N = null;
        if (this.w) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.call = this.f;
        ConnectionsManager.getInstance(this.e).sendRequest(tLMethod, new tg6(this, (byte) 1));
    }

    public final void C(boolean z) {
        if (!this.w && this.r != z) {
            if (this.n && z) {
                return;
            }
            this.r = z;
            ex7.f(this.e).k(ex7.H2, Long.valueOf(j()));
        }
    }

    public final void E(boolean z) {
        int i;
        if (this.w) {
            z = false;
        }
        if (this.L != z) {
            this.L = z;
            Runnable runnable = this.M;
            if (!z) {
                if (runnable != null) {
                    nm.r(runnable);
                    this.M = null;
                }
                Runnable runnable2 = this.N;
                if (runnable2 != null) {
                    nm.r(runnable2);
                    this.N = null;
                    return;
                }
                return;
            }
            if (runnable != null) {
                nm.r(runnable);
            }
            ug6 ug6Var = new ug6(this, (byte) 1);
            this.M = ug6Var;
            nm.i3(ug6Var, 4000L);
            Runnable runnable3 = this.N;
            if (runnable3 != null) {
                nm.r(runnable3);
            }
            ug6 ug6Var2 = new ug6(this, (byte) 2);
            this.N = ug6Var2;
            if (o()) {
                i = 5000;
            } else {
                i = 20000;
            }
            nm.i3(ug6Var2, i);
        }
    }

    public final void F(float f) {
        po8 po8Var;
        float l = Utilities.l(f);
        ah6 ah6Var = ah6.H;
        if (ah6Var != null && ah6Var.b == this && (po8Var = ah6Var.a) != null && po8Var.f() && ah6Var.a.c != 0) {
            ah6 ah6Var2 = ah6.H;
            l = (ah6Var2 == null || !ah6Var2.y) ? 1.0f : 0.0f;
        }
        ug4.b("setVolume(" + l + ")");
        if (Math.abs(l - this.K) >= 0.01f) {
            this.K = l;
            if (this.w) {
                return;
            }
            a();
        }
    }

    public final void G() {
        ?? tLObject = new TLObject();
        int i = this.e;
        tLObject.peer = mk7.w1(i).C1(this.b);
        TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
        tLObject.story = tL_storyItemDeleted;
        tL_storyItemDeleted.id = this.c;
        mk7.w1(i).S1().b0(tLObject);
        h();
    }

    public abstract void a();

    public boolean b() {
        return false;
    }

    public boolean c() {
        return true;
    }

    public abstract void d();

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.y2) {
            long longValue = ((Long) objArr[0]).longValue();
            r3c r3cVar = (r3c) objArr[1];
            if (this.b == longValue) {
                hre.a(this.s, r3cVar);
                this.s = r3cVar;
                ex7.f(this.e).k(ex7.H2, Long.valueOf(r3cVar.id));
            }
        }
    }

    public final boolean e() {
        if (this.s == null || o()) {
            return false;
        }
        return !this.s.messages_enabled;
    }

    public final void h() {
        if (!this.w) {
            this.w = true;
            E(false);
            int i = this.e;
            ex7.f(i).n(this, ex7.y2);
            ug4.b("[LivePlayer] destroyed");
            if (this.x) {
                ?? tLMethod = new TLMethod();
                tLMethod.call = this.f;
                tLMethod.source = this.H;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new tg6(this, (byte) 3));
            }
            t();
            if (Q == this) {
                Q = null;
                ex7.f(i).k(ex7.H2, Long.valueOf(j()));
            }
        }
    }

    public final boolean i(y6c y6cVar) {
        y6c y6cVar2 = this.f;
        if (y6cVar2 != y6cVar && y6cVar2.id != y6cVar.id) {
            return false;
        }
        return true;
    }

    public final long j() {
        r3c r3cVar = this.s;
        if (r3cVar != null) {
            return r3cVar.id;
        }
        y6c y6cVar = this.f;
        if (y6cVar != null) {
            return y6cVar.id;
        }
        return 0L;
    }

    public final int k() {
        r3c r3cVar = this.s;
        if (r3cVar == null || (r3cVar.flags & 16) == 0) {
            return Integer.MAX_VALUE;
        }
        return r3cVar.stream_dc_id;
    }

    public final ukc l() {
        r3c r3cVar = this.s;
        if (r3cVar == null) {
            return null;
        }
        return r3cVar.default_send_as;
    }

    public final long m() {
        r3c r3cVar = this.s;
        if (r3cVar == null) {
            return 0L;
        }
        return r3cVar.send_paid_messages_stars;
    }

    public void n() {
        if (this.w) {
            return;
        }
        int nextInt = (Utilities.b.nextInt() & Integer.MAX_VALUE) | 1;
        s(nextInt, "{\"fingerprints\": [], \"ufrag\": \"\", \"pwd\": \"\", \"ssrc\": " + nextInt + ", \"ssrc-groups\": []}");
    }

    public final boolean o() {
        r3c r3cVar = this.s;
        if (r3cVar != null && r3cVar.creator) {
            return true;
        }
        long j = this.b;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.e;
        if (i >= 0) {
            if (t9f.h(i2).e() == j) {
                return true;
            }
            return false;
        }
        return qe2.w(14, mk7.w1(i2).O0(Long.valueOf(-j)));
    }

    public final boolean p() {
        if (!this.w && this.r) {
            return true;
        }
        return false;
    }

    public boolean q() {
        return false;
    }

    public boolean r() {
        return false;
    }

    public final void s(int i, String str) {
        this.H = i;
        this.I = true;
        ?? tLMethod = new TLMethod();
        boolean z = !this.n;
        tLMethod.muted = z;
        tLMethod.video_stopped = z;
        tLMethod.call = this.f;
        ?? tLObject = new TLObject();
        tLMethod.params = tLObject;
        tLObject.data = str;
        ?? tLObject2 = new TLObject();
        tLMethod.join_as = tLObject2;
        tLObject2.user_id = t9f.h(j5.a(this.e).a).e();
        ConnectionsManager.getInstance(this.e).sendRequest(tLMethod, new vg6(this, i, (byte) 1));
    }

    public abstract void t();

    public abstract void x();

    public abstract void y(d0c d0cVar, boolean z);

    public abstract void z(boolean z);

    public void H() {
    }

    public void f() {
    }

    public void u() {
    }

    public void v() {
    }

    public void D(boolean z) {
    }

    public void w(TLRPC.TL_error tL_error) {
    }
}
