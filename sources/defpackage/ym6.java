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
public abstract class ym6 implements a38 {
    public static ym6 Q;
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
    public final TLRPC.InputGroupCall f;
    public final boolean h;
    public boolean n;
    public TLRPC.GroupCall s;
    public boolean x;
    public TLRPC.GroupCallParticipant y;
    public boolean r = false;
    public boolean w = false;
    public float K = 1.0f;

    public ym6(Context context, int i, TL_stories.StoryItem storyItem, long j, int i2, boolean z, TLRPC.InputGroupCall inputGroupCall, boolean z2) {
        this.d = context;
        this.e = i;
        this.f = inputGroupCall;
        this.a = storyItem;
        this.b = j;
        this.c = i2;
        this.h = z;
        this.n = z2;
        mk4.b("[LivePlayer] setup to call " + inputGroupCall.id);
        e38.f(i).a(this, e38.y2);
    }

    public static ym6 g(Context context, int i, TL_stories.StoryItem storyItem, long j, int i2, boolean z, TLRPC.InputGroupCall inputGroupCall, boolean z2, boolean z3) {
        ym6 x7aVar;
        if (z && !z2) {
            x7aVar = new ym6(context, i, storyItem, j, i2, true, inputGroupCall, false);
            e8a.c0.add(x7aVar);
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            audioManager.setMode(0);
            audioManager.setBluetoothScoOn(false);
        } else {
            x7aVar = new x7a(context, i, storyItem, j, i2, z, inputGroupCall, z2, z3);
        }
        x7aVar.n();
        return x7aVar;
    }

    public final void A() {
        this.M = null;
        if (this.w) {
            return;
        }
        z(a.o());
        nfd nfdVar = new nfd();
        nfdVar.call = this.f;
        int i = this.H;
        nfdVar.sources.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(this.e).sendRequest(nfdVar, new xm6(this, i, (byte) 0));
    }

    public final void B() {
        this.N = null;
        if (this.w) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.call = this.f;
        ConnectionsManager.getInstance(this.e).sendRequest(tLMethod, new vm6(this, (byte) 1));
    }

    public final void C(boolean z) {
        if (!this.w && this.r != z) {
            if (this.n && z) {
                return;
            }
            this.r = z;
            e38.f(this.e).k(e38.H2, Long.valueOf(j()));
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
                    an.r(runnable);
                    this.M = null;
                }
                Runnable runnable2 = this.N;
                if (runnable2 != null) {
                    an.r(runnable2);
                    this.N = null;
                    return;
                }
                return;
            }
            if (runnable != null) {
                an.r(runnable);
            }
            wm6 wm6Var = new wm6(this, (byte) 1);
            this.M = wm6Var;
            an.i3(wm6Var, 4000L);
            Runnable runnable3 = this.N;
            if (runnable3 != null) {
                an.r(runnable3);
            }
            wm6 wm6Var2 = new wm6(this, (byte) 2);
            this.N = wm6Var2;
            if (o()) {
                i = 5000;
            } else {
                i = 20000;
            }
            an.i3(wm6Var2, i);
        }
    }

    public final void F(float f) {
        hv8 hv8Var;
        float l = Utilities.l(f);
        cn6 cn6Var = cn6.H;
        if (cn6Var != null && cn6Var.b == this && (hv8Var = cn6Var.a) != null && hv8Var.f() && cn6Var.a.c != 0) {
            cn6 cn6Var2 = cn6.H;
            l = (cn6Var2 == null || !cn6Var2.y) ? 1.0f : 0.0f;
        }
        mk4.b("setVolume(" + l + ")");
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
        tLObject.peer = kq7.w1(i).C1(this.b);
        TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
        tLObject.story = tL_storyItemDeleted;
        tL_storyItemDeleted.id = this.c;
        kq7.w1(i).S1().b0(tLObject);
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
        if (i == e38.y2) {
            long longValue = ((Long) objArr[0]).longValue();
            TLRPC.GroupCall groupCall = (TLRPC.GroupCall) objArr[1];
            if (this.b == longValue) {
                fxd.a(this.s, groupCall);
                this.s = groupCall;
                e38.f(this.e).k(e38.H2, Long.valueOf(groupCall.id));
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
            e38.f(i).n(this, e38.y2);
            mk4.b("[LivePlayer] destroyed");
            if (this.x) {
                ?? tLMethod = new TLMethod();
                tLMethod.call = this.f;
                tLMethod.source = this.H;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new vm6(this, (byte) 3));
            }
            t();
            if (Q == this) {
                Q = null;
                e38.f(i).k(e38.H2, Long.valueOf(j()));
            }
        }
    }

    public final boolean i(TLRPC.InputGroupCall inputGroupCall) {
        TLRPC.InputGroupCall inputGroupCall2 = this.f;
        if (inputGroupCall2 != inputGroupCall && inputGroupCall2.id != inputGroupCall.id) {
            return false;
        }
        return true;
    }

    public final long j() {
        TLRPC.GroupCall groupCall = this.s;
        if (groupCall != null) {
            return groupCall.id;
        }
        TLRPC.InputGroupCall inputGroupCall = this.f;
        if (inputGroupCall != null) {
            return inputGroupCall.id;
        }
        return 0L;
    }

    public final int k() {
        TLRPC.GroupCall groupCall = this.s;
        if (groupCall == null || (groupCall.flags & 16) == 0) {
            return Integer.MAX_VALUE;
        }
        return groupCall.stream_dc_id;
    }

    public final TLRPC.Peer l() {
        TLRPC.GroupCall groupCall = this.s;
        if (groupCall == null) {
            return null;
        }
        return groupCall.default_send_as;
    }

    public final long m() {
        TLRPC.GroupCall groupCall = this.s;
        if (groupCall == null) {
            return 0L;
        }
        return groupCall.send_paid_messages_stars;
    }

    public void n() {
        if (this.w) {
            return;
        }
        int nextInt = (Utilities.b.nextInt() & Integer.MAX_VALUE) | 1;
        s(nextInt, "{\"fingerprints\": [], \"ufrag\": \"\", \"pwd\": \"\", \"ssrc\": " + nextInt + ", \"ssrc-groups\": []}");
    }

    public final boolean o() {
        TLRPC.GroupCall groupCall = this.s;
        if (groupCall != null && groupCall.creator) {
            return true;
        }
        long j = this.b;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.e;
        if (i >= 0) {
            if (mfe.h(i2).e() == j) {
                return true;
            }
            return false;
        }
        return yg2.w(14, kq7.w1(i2).O0(Long.valueOf(-j)));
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
        TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
        tLMethod.join_as = tL_inputPeerUser;
        tL_inputPeerUser.user_id = mfe.h(k5.a(this.e).a).e();
        ConnectionsManager.getInstance(this.e).sendRequest(tLMethod, new xm6(this, i, (byte) 1));
    }

    public abstract void t();

    public abstract void x();

    public abstract void y(l2c l2cVar, boolean z);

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
